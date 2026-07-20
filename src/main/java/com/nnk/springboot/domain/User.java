package com.nnk.springboot.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "Users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer userId;

    @NotBlank(message = "Username is mandatory")
    @Size(max = 125, message = "Username must contain no more than 125 characters")
    @Column(name = "username", length = 125)
    private String username;

    @NotBlank(message = "Password is mandatory")
    @Size(max = 125, message = "Password must contain no more than 125 characters")
    @Column(name = "password", length = 125)
    private String password;

    @NotBlank(message = "Full name is mandatory")
    @Size(max = 125, message = "Full name must contain no more than 125 characters")
    @Column(name = "fullname", length = 125)
    private String fullname;

    @NotBlank(message = "Role is mandatory")
    @Size(max = 125, message = "Role must contain no more than 125 characters")
    @Column(name = "role", length = 125)
    private String role;
}