package com.example.todolist;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TimeUtils {
    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy, HH:mm", Locale.getDefault());

    public static boolean isOverdue(String timeString) {
        if (timeString == null || timeString.isEmpty()) return false;
        try {
            Date taskDate = sdf.parse(timeString);
            return taskDate != null && taskDate.before(new Date());
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }
}