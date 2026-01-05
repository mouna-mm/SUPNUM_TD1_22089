package data_center.td1_soa_soap.wsdl;
 

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CreateServerRequest", propOrder = {"name", "ipAddress"})
@XmlRootElement(name = "CreateServerRequest")
public class CreateServerRequest {

    private String name;
    private String ipAddress;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
}
