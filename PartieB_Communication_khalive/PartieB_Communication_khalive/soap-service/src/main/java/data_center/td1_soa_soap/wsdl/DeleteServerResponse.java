package data_center.td1_soa_soap.wsdl;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DeleteServerResponse", propOrder = {"deleted"})
@XmlRootElement(name = "DeleteServerResponse")
public class DeleteServerResponse {

    private boolean deleted;

    public boolean isDeleted() { return deleted; }
    public void setDeleted(boolean deleted) { this.deleted = deleted; }
}
