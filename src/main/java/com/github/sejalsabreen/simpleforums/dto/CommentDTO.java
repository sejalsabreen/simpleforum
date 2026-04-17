package com.github.sejalsabreen.simpleforums.dto;

public class CommentDTO {
    private String content;
    public CommentDTO(String content) {
        this.content = content;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
}
