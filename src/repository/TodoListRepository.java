package repository;

import entity.TodoList;

public interface TodoListRepository { // resource dari kumpulan todolist
    // define func and method

    // get all todolist
    TodoList[] getAll();

    // menambah
    void add(TodoList todoList);

    // menghapus
    boolean remove(Integer number);
}
