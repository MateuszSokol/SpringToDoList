package com.animaliCoding.toDoList.dao;

import com.animaliCoding.toDoList.entity.Task;

import java.util.List;

public interface TaskDAO
{
    void addTask(Task task);
    Task findTaskById(long id);
    void deleteTaskById(long id);
    List<Task> getAllTasks();
    void updateTask(Task task);
}
