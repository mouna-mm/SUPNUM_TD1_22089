package data_center.td1_soa_soap.config;

import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


import data_center.td1_soa_soap.endpoint.ServerEndpoint;
import jakarta.xml.ws.Endpoint;

@Configuration
public class SoapConfig {

    private final Bus bus;
    private final ServerEndpoint serverEndpoint;

    public SoapConfig(Bus bus, ServerEndpoint serverEndpoint) {
        this.bus = bus;
        this.serverEndpoint = serverEndpoint;
    }

    // Publie l'endpoint SOAP à /services/servers
    @Bean
    public Endpoint endpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, serverEndpoint);
        endpoint.publish("/servers"); // URL SOAP : http://localhost:8081/services/servers?wsdl
        return endpoint;
    }
}
