package data_center.td1_soa_soap.wsdl;
 

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ServerType", propOrder = {"id", "name", "ipAddress", "status"})
public class ServerType {

    private Long id;
    private String name;
    private String ipAddress;
    private boolean status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
}
