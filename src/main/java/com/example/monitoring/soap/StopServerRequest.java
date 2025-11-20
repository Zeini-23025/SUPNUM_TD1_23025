package com.example.monitoring.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "id"
})
@XmlRootElement(name = "stopServerRequest", namespace = "http://example.com/monitoring")
public class StopServerRequest {

    private Long id;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}
