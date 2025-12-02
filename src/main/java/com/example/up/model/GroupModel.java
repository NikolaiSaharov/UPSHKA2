package com.example.up.model;

/**
 * Дополнительная сущность для примера — группа студентов.
 * Используется для демонстрации нескольких сущностей в приложении.
 */
public class GroupModel {
    private int id;
    private String name;
    private String curator;
    private boolean deleted;

    public GroupModel(int id, String name, String curator) {
        this.id = id;
        this.name = name;
        this.curator = curator;
        this.deleted = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCurator() {
        return curator;
    }

    public void setCurator(String curator) {
        this.curator = curator;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}


