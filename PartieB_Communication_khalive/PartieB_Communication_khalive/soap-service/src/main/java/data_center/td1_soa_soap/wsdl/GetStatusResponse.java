package data_center.td1_soa_soap.wsdl;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetStatusResponse", propOrder = {"status"})
@XmlRootElement(name = "GetStatusResponse")
public class GetStatusResponse {

    private boolean status;

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
}
