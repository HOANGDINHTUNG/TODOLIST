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
import com.example.todolist.ui.screens.auth.LoginScreenWrapper;

public class LoginFragment extends Fragment {
    private ComposeView composeView;
    private SharedPreferencesManager preferencesManager;
    private MutableLiveData<String> emailError = new MutableLiveData<>(null);
    private MutableLiveData<String> passwordError = new MutableLiveData<>(null);

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        composeView = new ComposeView(requireContext(), null, 0);
        preferencesManager = new SharedPreferencesManager(requireContext());

        if (preferencesManager.isLoggedIn()) {
            composeView.post(() -> {
                if (composeView != null) {
                    Navigation.findNavController(composeView)
                            .navigate(R.id.action_loginFragment_to_dashboardFragment);
                }
            });
        }

        LoginScreenWrapper.setLoginContent(
            composeView,
            this::login,
            () -> Navigation.findNavController(composeView).navigate(R.id.action_loginFragment_to_registerFragment),
            emailError,
            passwordError
        );

        return composeView;
    }

    private void login(String email, String password) {
        emailError.setValue(null);
        passwordError.setValue(null);
        
        email = email.trim();

        boolean valid = true;
        if (email.isEmpty()) {
            emailError.setValue("Vui lòng nhập email");
            valid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailError.setValue("Email không hợp lệ");
            valid = false;
        }
        if (password.isEmpty()) {
            passwordError.setValue("Vui lòng nhập mật khẩu");
            valid = false;
        }
        if (!valid) {
            return;
        }

        if (preferencesManager.login(email, password)) {
            Navigation.findNavController(composeView)
                    .navigate(R.id.action_loginFragment_to_dashboardFragment);
        } else {
            Toast.makeText(requireContext(), "Email hoặc mật khẩu không đúng", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        composeView = null;
    }
}
