package com.demo.first.app.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String note;

    private Integer id;
    private String isDone;

    public void setNote(String note) {
        this.note = note;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setIsDone(String isDone) {
        this.isDone = isDone;
    }

    public String getNote() {
        return note;
    }

    public String getIsDone() {
        return isDone;
    }

    public int getId() {
        return id;
    }


}
