package data_center.td1_soa_soap.wsdl;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CreateServerResponse", propOrder = {"server"})
@XmlRootElement(name = "CreateServerResponse")
public class CreateServerResponse {

    private ServerType server;

    public ServerType getServer() { return server; }
    public void setServer(ServerType server) { this.server = server; }
}
