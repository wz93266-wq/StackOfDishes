package org.example;



public class DishStack {
    private Dish[] dishes;
    private int top_int;
    private int capacity;
    private int size;
    public DishStack() {
        this.capacity = 10;
        this.dishes = new Dish[capacity];
        this.top_int = -1;
        this.size = 0;
    }

    public DishStack(int capacity) {
        this.capacity = capacity;
        this.dishes = new Dish[capacity];
        this.top_int = -1;
        this.size = 0;
    }

    public void push(Dish push_dish) {
        if (top_int < capacity - 1) {
            dishes[++top_int] = push_dish;
            this.size++;
        }else {
            return;
        }
    }

    public Dish peek() {
        if (top_int == -1) {
            System.out.println("Error: Stack is empty.");
            return null;
        }

        return dishes[top_int];
    }

    public Dish pop() {
        if (top_int >= 0) {
            Dish dish_to_remove = dishes[top_int];
            dishes[top_int] = null;
            top_int--;
            this.size--;
            return dish_to_remove;
        }
        return null;
    }

    public int getSize() {
        return this.size;
    }
}
