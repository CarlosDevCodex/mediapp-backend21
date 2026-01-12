package com.mitocode.mediapp_backend21.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="user_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    private Integer idUser;

    @Column(nullable = false, unique = false,length = 50)
    private String userName;

    @Column(nullable = false, length = 60)
    private String password;

    @Column(nullable = false)  
    private boolean  enabled;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name="user_role", 
    joinColumns=@JoinColumn(name="id_user", referencedColumnName = "idUser"),
    inverseJoinColumns = @JoinColumn(name="id_role", referencedColumnName= "idRole")
    )
    private   List<Role>  roles;
}
