package service;

import entity.TodoList;

public interface TodoListService {

    // menampilkan data
    void showTodoList();

    // add todolist
    void addTodoList(String todo);

    // remove todolist
    void removeTodoList(Integer number);
}
