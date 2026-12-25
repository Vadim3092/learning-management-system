package com.lms.learning_management_system.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "groups")
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @ManyToMany(mappedBy = "groups")
    private Set<Student> students = new HashSet<>();
    @OneToMany(mappedBy = "group")
    private Set<Schedule> schedules = new HashSet<>();


    public Group(String name) {
        this.name = name;
    }
}
