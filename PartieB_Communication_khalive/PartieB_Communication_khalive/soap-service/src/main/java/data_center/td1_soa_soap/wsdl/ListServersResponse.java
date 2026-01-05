package data_center.td1_soa_soap.wsdl;

import jakarta.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ListServersResponse", propOrder = {"servers"})
@XmlRootElement(name = "ListServersResponse")
public class ListServersResponse {

    @XmlElement(name = "server")
    private List<ServerType> servers;

    public List<ServerType> getServers() {
        if (servers == null) {
            servers = new ArrayList<>();
        }
        return servers;
    }
}
