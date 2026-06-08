package com.example.todolist;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;

public class TaskViewModel extends ViewModel {
    private final MutableLiveData<List<Task>> tasks = new MutableLiveData<>(MockDataGenerator.generateMockTasks());

    public LiveData<List<Task>> getTasks() {
        return tasks;
    }

    public void addTask(Task task) {
        List<Task> currentTasks = tasks.getValue();
        if (currentTasks != null) {
            List<Task> updatedTasks = new ArrayList<>(currentTasks);
            updatedTasks.add(0, task);
            tasks.setValue(updatedTasks);
        }
    }

    public void updateTask(Task updatedTask) {
        List<Task> currentTasks = tasks.getValue();
        if (currentTasks != null) {
            List<Task> updatedList = new ArrayList<>();
            for (Task task : currentTasks) {
                updatedList.add(task.getId().equals(updatedTask.getId()) ? updatedTask : task);
            }
            tasks.setValue(updatedList);
        }
    }
}
