package com.example.todolist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigation;
import com.example.todolist.databinding.DialogChangePasswordBinding;
import com.example.todolist.databinding.FragmentProfileBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import androidx.lifecycle.ViewModelProvider;
import androidx.compose.ui.platform.ComposeView;

public class ProfileFragment extends Fragment {
    private FragmentProfileBinding binding;
    private SharedPreferencesManager preferencesManager;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        preferencesManager = new SharedPreferencesManager(requireContext());
        TaskViewModel taskViewModel = new ViewModelProvider(requireActivity()).get(TaskViewModel.class);
        
        User currentUser = preferencesManager.getCurrentUser();
        String name = currentUser != null ? currentUser.getName() : "Khach";
        String email = currentUser != null ? currentUser.getEmail() : "";

        ComposeView composeView = new ComposeView(requireContext(), null, 0);
        com.example.todolist.ui.screens.profile.ProfileScreenWrapper.setProfileContent(
            composeView,
            taskViewModel.getTasks(),
            email,
            name,
            this::showChangePasswordDialog,
            () -> logout(composeView)
        );

        return composeView;
    }

    private void showChangePasswordDialog() {
        DialogChangePasswordBinding dialogBinding = DialogChangePasswordBinding.inflate(getLayoutInflater());
        AlertDialog dialog = new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Doi mat khau")
                .setView(dialogBinding.getRoot())
                .setNegativeButton("Huy", null)
                .setPositiveButton("Luu", null)
                .create();

        dialog.setOnShowListener(dialogInterface ->
                dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
                    if (changePassword(dialogBinding)) {
                        dialog.dismiss();
                    }
                }));
        dialog.show();
    }

    private boolean changePassword(DialogChangePasswordBinding dialogBinding) {
        clearPasswordErrors(dialogBinding);

        String currentPassword = dialogBinding.tilCurrentPassword.getEditText().getText().toString();
        String newPassword = dialogBinding.tilNewPassword.getEditText().getText().toString();
        String confirmPassword = dialogBinding.tilConfirmPassword.getEditText().getText().toString();

        boolean valid = true;
        if (currentPassword.isEmpty()) {
            dialogBinding.tilCurrentPassword.setError("Vui long nhap mat khau hien tai");
            valid = false;
        } else if (!preferencesManager.isCurrentPasswordValid(currentPassword)) {
            dialogBinding.tilCurrentPassword.setError("Mat khau hien tai khong dung");
            valid = false;
        }

        if (newPassword.length() < 6 || newPassword.length() > 64) {
            dialogBinding.tilNewPassword.setError("Mat khau phai co tu 6 den 64 ky tu");
            valid = false;
        } else if (newPassword.matches(".*\\s.*")) {
            dialogBinding.tilNewPassword.setError("Mat khau khong duoc chua khoang trang");
            valid = false;
        } else if (!newPassword.matches(".*[A-Za-z].*") || !newPassword.matches(".*\\d.*")) {
            dialogBinding.tilNewPassword.setError("Mat khau phai co chu va so");
            valid = false;
        } else if (newPassword.equals(currentPassword)) {
            dialogBinding.tilNewPassword.setError("Mat khau moi phai khac mat khau hien tai");
            valid = false;
        }

        if (confirmPassword.isEmpty()) {
            dialogBinding.tilConfirmPassword.setError("Vui long xac nhan mat khau moi");
            valid = false;
        } else if (!confirmPassword.equals(newPassword)) {
            dialogBinding.tilConfirmPassword.setError("Mat khau xac nhan khong khop");
            valid = false;
        }

        if (!valid) {
            return false;
        }

        if (!preferencesManager.changeCurrentUserPassword(currentPassword, newPassword)) {
            dialogBinding.tilCurrentPassword.setError("Khong the doi mat khau");
            return false;
        }

        Toast.makeText(requireContext(), "Doi mat khau thanh cong", Toast.LENGTH_SHORT).show();
        return true;
    }

    private void clearPasswordErrors(DialogChangePasswordBinding dialogBinding) {
        dialogBinding.tilCurrentPassword.setError(null);
        dialogBinding.tilNewPassword.setError(null);
        dialogBinding.tilConfirmPassword.setError(null);
    }

    private void logout(View view) {
        preferencesManager.logout();
        NavOptions options = new NavOptions.Builder()
                .setPopUpTo(R.id.nav_graph, true)
                .build();
        Navigation.findNavController(view).navigate(R.id.loginFragment, null, options);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
