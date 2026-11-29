package com.airtribe.meditrack.entity;

import java.io.Serializable;

public abstract class MedicalEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String id;

    public MedicalEntity(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public abstract String getDetails();
}
