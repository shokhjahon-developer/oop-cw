package com.hoodieshop;

public class ScreenNotifier implements Observer {

    @Override
    public void update(String message) {
        System.out.println();
        System.out.println("[Notification] " + message);
    }
}
