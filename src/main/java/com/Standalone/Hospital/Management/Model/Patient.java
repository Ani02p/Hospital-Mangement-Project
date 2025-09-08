package com.Standalone.Hospital.Management.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data            // Getter, Setter, toString, equals, hashCode
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String gender;
    private int age;
    private String contact;
}

