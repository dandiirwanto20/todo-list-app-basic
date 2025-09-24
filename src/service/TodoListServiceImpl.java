package service;

import entity.TodoList;
import repository.TodoListRepository;

public class TodoListServiceImpl implements TodoListService {

    private TodoListRepository todoListRepository;

    public TodoListServiceImpl(TodoListRepository todoListRepository) {
        this.todoListRepository = todoListRepository;
    }

    @Override
    public void showTodoList() {
        TodoList[] model = todoListRepository.getAll(); // mengambil semua data todolist pada entity


        System.out.println("TODOLIST");
        for (var i = 0; i < model.length; i++) {
            var todoList =  model[i];
            var no = i+1;

            if (todoList != null) {
                System.out.println(no + ". " + todoList.getTodo());
            }
        }
    }

    @Override
    public void addTodoList(String todo) {
        TodoList todoList = new TodoList(todo);
        todoListRepository.add(todoList);
        System.out.println("Succes Menambahkan Todo : " + todoList.getTodo());
    }

    @Override
    public void removeTodoList(Integer number) {
        boolean success = todoListRepository.remove(number);

        if (success) {
            System.out.println("Success Menghapus Todo : " + number);
        } else {
            System.out.println("Failure Menghapus Todo : " + number);
        }
    }
}
