package com.example.todolist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.util.Patterns;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.navigation.Navigation;
import androidx.compose.ui.platform.ComposeView;
import com.example.todolist.ui.screens.auth.RegisterScreenWrapper;

public class RegisterFragment extends Fragment {
    private ComposeView composeView;
    private SharedPreferencesManager preferencesManager;
    private MutableLiveData<String> nameError = new MutableLiveData<>(null);
    private MutableLiveData<String> emailError = new MutableLiveData<>(null);
    private MutableLiveData<String> passwordError = new MutableLiveData<>(null);
    private MutableLiveData<String> confirmPasswordError = new MutableLiveData<>(null);

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        composeView = new ComposeView(requireContext(), null, 0);
        preferencesManager = new SharedPreferencesManager(requireContext());

        RegisterScreenWrapper.setRegisterContent(
            composeView,
            this::register,
            () -> Navigation.findNavController(composeView).popBackStack(),
            nameError,
            emailError,
            passwordError,
            confirmPasswordError
        );

        return composeView;
    }

    private void register(String name, String email, String password, String confirmPassword) {
        clearErrors();

        name = name.trim();
        email = email.trim();

        boolean valid = true;
        if (name.length() < 2 || name.length() > 50) {
            nameError.setValue("Họ tên phải có từ 2 đến 50 ký tự");
            valid = false;
        } else if (!name.matches("[\\p{L} .'-]+") || !name.matches(".*\\p{L}.*\\p{L}.*")) {
            nameError.setValue("Họ tên không hợp lệ");
            valid = false;
        }
        if (email.isEmpty()) {
            emailError.setValue("Vui lòng nhập email");
            valid = false;
        } else if (email.length() > 254) {
            emailError.setValue("Email quá dài");
            valid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailError.setValue("Email không hợp lệ");
            valid = false;
        } else if (preferencesManager.userExists(email)) {
            emailError.setValue("Email này đã được đăng ký");
            valid = false;
        }
        if (password.length() < 6 || password.length() > 64) {
            passwordError.setValue("Mật khẩu phải có từ 6 đến 64 ký tự");
            valid = false;
        } else if (password.matches(".*\\s.*")) {
            passwordError.setValue("Mật khẩu không được chứa khoảng trắng");
            valid = false;
        } else if (!password.matches(".*[A-Za-z].*") || !password.matches(".*\\d.*")) {
            passwordError.setValue("Mật khẩu phải có chữ và số");
            valid = false;
        }
        if (confirmPassword.isEmpty()) {
            confirmPasswordError.setValue("Vui lòng xác nhận mật khẩu");
            valid = false;
        } else if (!confirmPassword.equals(password)) {
            confirmPasswordError.setValue("Mật khẩu xác nhận không khớp");
            valid = false;
        }

        if (!valid) {
            return;
        }

        if (preferencesManager.registerUser(name, email, password)) {
            Toast.makeText(requireContext(), "Đăng ký thành công", Toast.LENGTH_SHORT).show();
            Navigation.findNavController(composeView)
                    .navigate(R.id.action_registerFragment_to_dashboardFragment);
        }
    }

    private void clearErrors() {
        nameError.setValue(null);
        emailError.setValue(null);
        passwordError.setValue(null);
        confirmPasswordError.setValue(null);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        composeView = null;
    }
}
