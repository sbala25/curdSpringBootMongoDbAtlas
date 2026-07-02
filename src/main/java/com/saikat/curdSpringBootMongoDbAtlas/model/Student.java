package com.saikat.curdSpringBootMongoDbAtlas.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document
@Data
public class Student {

    @Id
    @Field(name="registrationNumber")
    private String registrationNumber;

    private String name;
    @Indexed(unique=true)
    private String email;
}
