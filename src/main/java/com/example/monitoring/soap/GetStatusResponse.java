package com.example.monitoring.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "running"
})
@XmlRootElement(name = "getStatusResponse", namespace = "http://example.com/monitoring")
public class GetStatusResponse {

    private boolean running;

    public boolean isRunning() { return running; }
    public void setRunning(boolean running) { this.running = running; }
}
