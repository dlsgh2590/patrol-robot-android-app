package com.cookandroid.patrolrobotapp.model;
/**
 * 로봇 제어 명령(cmd) 문자열을 FastAPI에 JSON 본문으로 전송하기 위한 모델
 */
public class CommandRequest {
    private String command;

    public CommandRequest(String command) {
        this.command = command;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }
}