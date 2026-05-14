package com.camila.dev;

import java.util.ArrayList;

public class TaskManager {

        private ArrayList<Task> taskList;

        public TaskManager() {
            this.taskList = new ArrayList<>();
        }

        public void addTask(Task newTask) {
            taskList.add(newTask);
        }

        public ArrayList<Task> getListaDeTareas() {
            return new ArrayList<>(taskList);
        }

        public boolean deleteTask(int taskId) {
            return taskList.removeIf(t -> t.getId() == taskId);
        }

        public boolean markTaskAsCompleted(int taskId) {
            for (Task t : taskList) {
                if (t.getId() == taskId) {
                    t.setCompleted(true);
                    return true;
                }
            }
            return false;
        }
    }

