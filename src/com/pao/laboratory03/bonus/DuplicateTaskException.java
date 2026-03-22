package com.pao.laboratory03.bonus;

public class DuplicateTaskException extends RuntimeException {

    public DuplicateTaskException(String taskId) {
        super("Task-ul cu id-ul '" + taskId + "' există deja");
    }
}