package data_center.td1_soa_soap.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@EnableWs
@Configuration
public class WebServiceConfig {

    // Register the MessageDispatcherServlet at /ws/*
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext ctx) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(ctx);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    // WSDL definition name = "servers" -> /ws/servers.wsdl
    @Bean(name = "servers")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema serversSchema) {
        DefaultWsdl11Definition wsdl = new DefaultWsdl11Definition();
        wsdl.setPortTypeName("ServersPort");
        wsdl.setLocationUri("/ws");
        wsdl.setTargetNamespace("http://data_center/td1_soa_soap");
        wsdl.setSchema(serversSchema);
        return wsdl;
    }

    @Bean
    public XsdSchema serversSchema() {
        return new SimpleXsdSchema(new org.springframework.core.io.ClassPathResource("xsd/servers.xsd"));
    }

    // JAXB marshaller scanning package with generated JAXB classes
    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller m = new Jaxb2Marshaller();
        m.setContextPath("data_center.td1_soa_soap.wsdl"); // package of JAXB classes
        return m;
    }
    // Explicitly register DefaultMethodEndpointAdapter to ensure JAXB is used
    @Bean
    public org.springframework.ws.server.endpoint.adapter.DefaultMethodEndpointAdapter defaultMethodEndpointAdapter() {
        org.springframework.ws.server.endpoint.adapter.DefaultMethodEndpointAdapter adapter = 
            new org.springframework.ws.server.endpoint.adapter.DefaultMethodEndpointAdapter();
        
        org.springframework.ws.server.endpoint.adapter.method.MarshallingPayloadMethodProcessor processor = 
            new org.springframework.ws.server.endpoint.adapter.method.MarshallingPayloadMethodProcessor(marshaller());
        
        java.util.List<org.springframework.ws.server.endpoint.adapter.method.MethodArgumentResolver> resolvers = new java.util.ArrayList<>();
        resolvers.add(processor);
        adapter.setMethodArgumentResolvers(resolvers);
        
        java.util.List<org.springframework.ws.server.endpoint.adapter.method.MethodReturnValueHandler> handlers = new java.util.ArrayList<>();
        handlers.add(processor);
        adapter.setMethodReturnValueHandlers(handlers);
        
        return adapter;
    }
}
