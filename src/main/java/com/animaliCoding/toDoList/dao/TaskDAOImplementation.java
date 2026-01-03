package com.animaliCoding.toDoList.dao;

import com.animaliCoding.toDoList.entity.Task;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class TaskDAOImplementation implements TaskDAO
{
    private EntityManager entityManager;

    @Autowired
    public TaskDAOImplementation(EntityManager entityManager)
    {
        this.entityManager=entityManager;
    }



    @Transactional
    @Override
    public void addTask(Task task)
    {
        //this saves users to db using Entity manager merge method
        entityManager.merge(task);

    }

    @Override
    public Task findTaskById(long id) {

        //this returns task by id using Entity manager find method which takes
        return entityManager.find(Task.class,id);
    }

    @Transactional
    @Override
    public void deleteTaskById(long id)
    {
        Task task = findTaskById(id);
        entityManager.remove(task);

    }

    @Override
    public List<Task> getAllTasks() {
        TypedQuery<Task> query =entityManager.createQuery("FROM Task",Task.class);
        return query.getResultList();
    }

    @Transactional
    @Override
    public void updateTask(Task task)
    {
        entityManager.merge(task);

    }
}
