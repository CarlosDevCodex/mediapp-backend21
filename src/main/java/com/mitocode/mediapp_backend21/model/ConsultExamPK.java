package com.mitocode.mediapp_backend21.model;


import java.io.Serializable;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode
@Embeddable
public class ConsultExamPK   implements  Serializable{

    @EqualsAndHashCode.Include
    @ManyToOne
    @JoinColumn(name="id_consult")
    private   Consult  consult;

    @EqualsAndHashCode.Include
    @ManyToOne
    @JoinColumn(name = "id_exam")
    private   Exam  exam;


}
