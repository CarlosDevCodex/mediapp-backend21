package com.mitocode.mediapp_backend21.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@Setter
public class Exam {

   @EqualsAndHashCode.Include
   @Id
   @GeneratedValue(strategy=GenerationType.IDENTITY) 
   private Integer idExman;

   @Column(nullable=false, length = 50)
   private String name;

   @Column (nullable = false, length = 150)
   private String descripcion;

}
