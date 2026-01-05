package com.datacenter.middle.wsdl;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ListServersRequest")
@XmlRootElement(name = "ListServersRequest")
public class ListServersRequest {
    // Aucun paramètre pour lister tous les serveurs
}
