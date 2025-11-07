package com.example.task_manager;

public class Item {
    private String text;

    Item (String text){
        this.text = text;
    }
    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
