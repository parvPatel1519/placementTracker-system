package com.parv.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String name;

	@Column(unique = true)
	private String email;

	private String phone;

	private double cgpa;
	
	private String semester;
	
	@Column(length = 500)
	private String skills;

	@Column(name = "resume_path")
	private String resumePath;

	private String password;

	private String branch;
}
