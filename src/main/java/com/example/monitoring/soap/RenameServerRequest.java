package com.example.monitoring.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "id",
    "newName"
})
@XmlRootElement(name = "renameServerRequest", namespace = "http://example.com/monitoring")
public class RenameServerRequest {

    private Long id;
    private String newName;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNewName() { return newName; }
    public void setNewName(String newName) { this.newName = newName; }
}
