package com.example.todolist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.compose.ui.platform.ComposeView;

public class CompletedTasksFragment extends Fragment {
    private ComposeView composeView;
    private TaskViewModel taskViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        composeView = new ComposeView(requireContext(), null, 0);
        taskViewModel = new ViewModelProvider(requireActivity()).get(TaskViewModel.class);
        
        CompletedTasksScreenWrapper.setCompletedTasksContent(
            composeView,
            taskViewModel.getTasks(),
            task -> {
                Bundle bundle = new Bundle();
                bundle.putSerializable("task", task);
                Navigation.findNavController(composeView)
                        .navigate(R.id.action_completedTasksFragment_to_taskDetailFragment, bundle);
            }
        );
        
        return composeView;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        composeView = null;
    }
}