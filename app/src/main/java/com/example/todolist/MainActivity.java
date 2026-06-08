package com.example.todolist;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.todolist.databinding.ActivityMainBinding;
import com.example.todolist.databinding.DialogAddTaskBinding;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;
    private TaskViewModel taskViewModel;
    private String selectedDate = "";
    private String selectedTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        taskViewModel = new ViewModelProvider(this).get(TaskViewModel.class);

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);

        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();
            appBarConfiguration = new AppBarConfiguration.Builder(
                    R.id.dashboardFragment, R.id.taskListFragment, 
                    R.id.calendarFragment, R.id.profileFragment)
                    .build();
            NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
            NavigationUI.setupWithNavController(binding.bottomNav, navController);

            navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
                if (destination.getId() == R.id.loginFragment || 
                    destination.getId() == R.id.registerFragment || 
                    destination.getId() == R.id.taskDetailFragment) {
                    binding.bottomNav.setVisibility(View.GONE);
                    binding.fabAddTask.setVisibility(View.GONE);
                    binding.appBar.setVisibility(View.GONE);
                } else {
                    binding.bottomNav.setVisibility(View.VISIBLE);
                    binding.fabAddTask.setVisibility(View.VISIBLE);
                    binding.appBar.setVisibility(View.VISIBLE);
                }
            });
        }

        binding.fabAddTask.setOnClickListener(v -> showAddTaskDialog());
    }

    private void showAddTaskDialog() {
        BottomSheetDialog dialog = new BottomSheetDialog(this);
        DialogAddTaskBinding dialogBinding = DialogAddTaskBinding.inflate(getLayoutInflater());
        dialog.setContentView(dialogBinding.getRoot());

        selectedDate = "";
        selectedTime = "";

        dialogBinding.tilTaskTime.getEditText().setFocusable(false);
        dialogBinding.tilTaskTime.getEditText().setOnClickListener(v -> {
            MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                    .setTitleText("Chọn ngày kết thúc")
                    .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                    .build();

            datePicker.addOnPositiveButtonClickListener(selection -> {
                Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
                calendar.setTimeInMillis(selection);
                SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                selectedDate = format.format(calendar.getTime());
                
                MaterialTimePicker timePicker = new MaterialTimePicker.Builder()
                        .setTimeFormat(TimeFormat.CLOCK_24H)
                        .setHour(Calendar.getInstance().get(Calendar.HOUR_OF_DAY))
                        .setMinute(Calendar.getInstance().get(Calendar.MINUTE))
                        .setTitleText("Chọn giờ")
                        .build();
                
                timePicker.addOnPositiveButtonClickListener(v2 -> {
                    selectedTime = String.format(Locale.getDefault(), "%02d:%02d", timePicker.getHour(), timePicker.getMinute());
                    dialogBinding.tilTaskTime.getEditText().setText(selectedDate + ", " + selectedTime);
                });
                timePicker.show(getSupportFragmentManager(), "TIME_PICKER");
            });
            datePicker.show(getSupportFragmentManager(), "DATE_PICKER");
        });

        dialogBinding.btnSaveTask.setOnClickListener(v -> {
            String title = dialogBinding.tilTaskTitle.getEditText().getText().toString();
            String timeStr = dialogBinding.tilTaskTime.getEditText().getText().toString();
            
            String priority = "Fix Bug";
            int color = Color.parseColor("#FFB74D");
            
            if (dialogBinding.chipDesign.isChecked()) {
                priority = "Design";
                color = Color.parseColor("#E57373");
            } else if (dialogBinding.chipUxUi.isChecked()) {
                priority = "UX/UI";
                color = Color.parseColor("#81C784");
            }

            if (!title.isEmpty() && !timeStr.isEmpty()) {
                taskViewModel.addTask(new Task(title, timeStr, priority, color));
                dialog.dismiss();
            }
        });

        dialog.show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);
        NavController navController = navHostFragment.getNavController();
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }
}