package com.datacenter.middle.wsdl;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RenameServerRequest", propOrder = {"id", "newName"})
@XmlRootElement(name = "RenameServerRequest")
public class RenameServerRequest {

    private Long id;
    private String newName;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNewName() { return newName; }
    public void setNewName(String newName) { this.newName = newName; }
}
