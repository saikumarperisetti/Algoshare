package com.algoshare.model;

//JPA java persistence API -> helps map Java objects to database tables
import jakarta.persistence.*;

//Lombok @Data automatically generates getters, setters, constructors, toString etc.
import lombok.Data;

@Entity //Marks this class as a database table
@Data  //Lombok -> auto generates common methods (getters/setters)
@Table(name = "users") //Tells Spring boot to create a "users" table in DB


public class User {
    @Id //Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Auto-incrementing column
    private Long id;

    @Column(nullable = false, unique = true)
    //Email is required  + must be unique (no duplicate emails allowed)
    private String email;

    @Column(nullable = false)
    //We will store only encrypted passwords, never plain text
    private String password;

    @Column(nullable = false)
    private String name;
}
