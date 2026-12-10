package com.example.mdbspringboot.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class GroceryItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) //POSTGRES AUTOMATICALLY SETS THE ID
	private Long id;
	private String name;
	private int quantity;
	private String category;
}
