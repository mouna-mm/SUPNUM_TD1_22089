package data_center.td1_soa_soap.wsdl;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "StopServerRequest", propOrder = {"id"})
@XmlRootElement(name = "StopServerRequest")
public class StopServerRequest {

    private Long id;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}
