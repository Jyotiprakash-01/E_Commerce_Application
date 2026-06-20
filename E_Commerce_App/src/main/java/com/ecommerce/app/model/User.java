package com.ecommerce.app.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="users",uniqueConstraints={
        @UniqueConstraint(columnNames = "user_email")
})

public class User {
    @Id
    @SequenceGenerator(
        name = "id_gen",
        sequenceName="id_gen",
        allocationSize=50
    )
    @GeneratedValue(
            strategy=GenerationType.SEQUENCE,
            generator="id_gen"
    )
    private Long userId;
    private String firstName;
    private String lastName;
    @Column(name="user_email")
    private String email;
    private String password;




}
