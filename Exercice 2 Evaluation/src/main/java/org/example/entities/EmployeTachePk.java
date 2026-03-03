package org.example.entities;

import javax.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public class EmployeTachePk implements Serializable {
    private Integer employe;
    private Integer tache;

    public EmployeTachePk() {
    }

    public EmployeTachePk(Integer employe, Integer tache) {
        this.employe = employe;
        this.tache = tache;
    }

    public Integer getEmploye() {
        return employe;
    }

    public void setEmploye(Integer employe) {
        this.employe = employe;
    }

    public Integer getTache() {
        return tache;
    }

    public void setTache(Integer tache) {
        this.tache = tache;
    }
}