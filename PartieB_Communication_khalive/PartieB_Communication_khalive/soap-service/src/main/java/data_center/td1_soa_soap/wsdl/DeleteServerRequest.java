package data_center.td1_soa_soap.wsdl;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DeleteServerRequest", propOrder = {"id"})
@XmlRootElement(name = "DeleteServerRequest")
public class DeleteServerRequest {

    private Long id;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}
