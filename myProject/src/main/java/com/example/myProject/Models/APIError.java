package com.example.myProject.Models;

/**
 * APIError represents a simple error payload returned by the API.
 * It carries an HTTP-like status code and a human-readable message.
 */
public class APIError {
    private int status;
    private String message;

    public APIError() {}


    public APIError(int status, String message){
        this.status = status;
        this.message = message;
    }


    public int getStatus(){
        return status;
    }


    public void setStatus(int status){
        this.status = status;
    }


    public String getMessage(){
        return message;
    }

    public void setMessage(String message){
        this.message = message;
    }

}
