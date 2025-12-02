package com.example.up.entity;

import com.example.up.model.GroupModel;

/**
 * Entity-слой для GroupModel.
 * Сейчас хранится только в памяти, но в дальнейшем может использоваться
 * как сущность БД.
 */
public class GroupEntity extends GroupModel {

    public GroupEntity(int id, String name, String curator) {
        super(id, name, curator);
    }
}


