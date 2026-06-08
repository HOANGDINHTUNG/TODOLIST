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

public class TaskDetailFragment extends Fragment {
    private TaskViewModel taskViewModel;
    private Task currentTask;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        taskViewModel = new ViewModelProvider(requireActivity()).get(TaskViewModel.class);

        if (getArguments() != null) {
            currentTask = (Task) getArguments().getSerializable("task");
        }

        ComposeView composeView = new ComposeView(requireContext(), null, 0);
        if (currentTask != null) {
            TaskDetailScreenWrapper.setTaskDetailContent(
                    composeView,
                    currentTask,
                    updatedTask -> {
                        taskViewModel.updateTask(updatedTask);
                        AlarmScheduler.scheduleAlarm(requireContext(), updatedTask);
                        Navigation.findNavController(composeView).popBackStack();
                    },
                    () -> Navigation.findNavController(composeView).popBackStack()
            );
        }

        return composeView;
    }
}