package org.fiction.chatlanfx;

import java.io.IOException;

public interface Communicator {
    public String getNome();
    public String getMessage();
    public void sendMessage(String message);

}
