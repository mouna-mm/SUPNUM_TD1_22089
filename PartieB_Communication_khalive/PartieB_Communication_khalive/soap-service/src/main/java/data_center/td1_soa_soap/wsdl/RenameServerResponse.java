package data_center.td1_soa_soap.wsdl;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RenameServerResponse", propOrder = {"server"})
@XmlRootElement(name = "RenameServerResponse")
public class RenameServerResponse {

    private ServerType server;

    public ServerType getServer() { return server; }
    public void setServer(ServerType server) { this.server = server; }
}
