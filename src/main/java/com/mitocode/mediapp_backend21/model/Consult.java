package com.mitocode.mediapp_backend21.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@AllArgsConstructor
public class Consult {

    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer  idConsult;

    @ManyToOne//varias consultar le puede pertenecer aun pasciente
    @JoinColumn(name="id_patient", 
    nullable = false ,foreignKey = @ForeignKey(name="FK_CONSULT_PATIENT") )
    private Patient patient;


    @ManyToOne // varias consultar le puede pertenecer aun pasciente
    @JoinColumn(name = "id_medic"
    ,nullable = false, foreignKey = @ForeignKey(name = "FK_CONSULT_MEDIC"))
    private Medic  medic;


    @ManyToOne // varias consultar le puede pertenecer aun pasciente
    @JoinColumn(name = "id_specialty"
    , nullable = false, foreignKey = @ForeignKey(name = "FK_CONSULT_SPECIALTY"))
    private Specialty specialty;


    @Column(length = 3 , nullable = false)
    private  String numConsult;


    @Column(nullable = false)
    private LocalDateTime consultDate;
    //spring  boot 1.5 -> pom jsr310

    //una consulta puede tener varios detalles
    @OneToMany(mappedBy = "consult" , cascade = {CascadeType.ALL}, orphanRemoval = true,fetch = FetchType.LAZY)
    private List<ConsultDetail> details;


}
