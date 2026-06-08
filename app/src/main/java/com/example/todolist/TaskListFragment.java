package com.example.todolist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.example.todolist.ui.screens.tasks.TaskListScreenWrapper;

public class TaskListFragment extends Fragment {
    private TaskViewModel taskViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        taskViewModel = new ViewModelProvider(requireActivity()).get(TaskViewModel.class);
        
        ComposeView composeView = new ComposeView(requireContext(), null, 0);
        TaskListScreenWrapper.setTaskListContent(
            composeView,
            taskViewModel.getTasks(),
            task -> {
                Bundle bundle = new Bundle();
                bundle.putSerializable("task", task);
                Navigation.findNavController(composeView)
                        .navigate(R.id.action_taskListFragment_to_taskDetailFragment, bundle);
            }
        );
        
        return composeView;
    }
}