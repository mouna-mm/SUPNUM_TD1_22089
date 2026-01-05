package com.datacenter.middle.client;

import com.datacenter.middle.wsdl.*;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;

import java.util.List;

public class SoapClient extends WebServiceGatewaySupport {

    
    public List<ServerType> getAllServers() {
        ListServersRequest request = new ListServersRequest();
        ListServersResponse response = (ListServersResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request);
        return response.getServers();
    }
    
    public ServerType getServerById(String id) {
        long longId = Long.parseLong(id);
        List<ServerType> allServers = getAllServers();
        return allServers.stream()
                .filter(s -> s.getId() != null && s.getId() == longId)
                .findFirst()
                .orElse(null);
    }
    
    public ServerType createServer(String name, String ip) {
        CreateServerRequest request = new CreateServerRequest();
        request.setName(name);
        request.setIpAddress(ip);
        
        CreateServerResponse response = (CreateServerResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request);
        return response.getServer();
    }
    
    public boolean deleteServer(String id) {
         DeleteServerRequest request = new DeleteServerRequest();
         request.setId(Long.valueOf(id));
         DeleteServerResponse response = (DeleteServerResponse) getWebServiceTemplate()
                 .marshalSendAndReceive(request);
         return response.isDeleted();
    }

    public ServerType renameServer(String id, String newName) {
        RenameServerRequest request = new RenameServerRequest();
        request.setId(Long.valueOf(id));
        request.setNewName(newName);
        RenameServerResponse response = (RenameServerResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request);
        return response.getServer();
    }

    public ServerType startServer(String id) {
        StartServerRequest request = new StartServerRequest();
        request.setId(Long.valueOf(id));
        StartStopResponse response = (StartStopResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request);
        return response.getServer();
    }
    
    public ServerType stopServer(String id) {
        StopServerRequest request = new StopServerRequest();
        request.setId(Long.valueOf(id));
        StartStopResponse response = (StartStopResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request);
        return response.getServer();
    }

    public boolean getServerStatus(String id) {
        GetStatusRequest request = new GetStatusRequest();
        request.setId(Long.valueOf(id));
        GetStatusResponse response = (GetStatusResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request);
        return response.isStatus();
    }
}
