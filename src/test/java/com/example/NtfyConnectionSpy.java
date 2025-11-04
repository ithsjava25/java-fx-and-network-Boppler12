package com.example;

import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;

class NtfyConnectionSpy implements NtfyConnection {
    public String message;

    @Override
    public boolean send(String message) {
        this.message = message;
        return false;
    }

    @Override
    public void receive(Consumer<NtfyMessageDto> messageHandler) {

    }
}