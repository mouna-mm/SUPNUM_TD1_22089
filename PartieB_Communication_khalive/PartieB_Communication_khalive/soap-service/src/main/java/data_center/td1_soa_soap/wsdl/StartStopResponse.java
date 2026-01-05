package data_center.td1_soa_soap.wsdl;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "StartStopResponse", propOrder = {"server"})
@XmlRootElement(name = "StartStopResponse")
public class StartStopResponse {

    private ServerType server;

    public ServerType getServer() { return server; }
    public void setServer(ServerType server) { this.server = server; }
}
