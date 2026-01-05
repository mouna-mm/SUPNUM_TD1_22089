package data_center.td1_soa_soap.endpoint;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import data_center.td1_soa_soap.service.ServerService;
import data_center.td1_soa_soap.wsdl.*;
import data_center.td1_soa_soap.model.Server;

import java.util.List;
import java.util.stream.Collectors;

@Endpoint
public class ServerEndpoint {

    private static final String NAMESPACE_URI = "http://data_center/td1_soa_soap";

    private final ServerService serverService;

    public ServerEndpoint(ServerService serverService) {
        this.serverService = serverService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreateServerRequest")
    @ResponsePayload
    public CreateServerResponse createServer(@RequestPayload CreateServerRequest req) {
        Server toCreate = Server.builder()
                .name(req.getName())
                .ippAdress(req.getIpAddress())
                .status(false)
                .build();
        Server created = serverService.createServer(toCreate);

        CreateServerResponse resp = new CreateServerResponse();
        resp.setServer(toServerType(created));
        return resp;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ListServersRequest")
    @ResponsePayload
    public ListServersResponse listServers(@RequestPayload ListServersRequest req) {
        List<Server> list = serverService.listeteServer();
        ListServersResponse resp = new ListServersResponse();
        List<ServerType> types = list.stream().map(this::toServerType).collect(Collectors.toList());
        resp.getServers().addAll(types);
        return resp;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetStatusRequest")
    @ResponsePayload
    public GetStatusResponse getStatus(@RequestPayload GetStatusRequest req) {
        boolean status = serverService.getServerStatut(req.getId());
        GetStatusResponse resp = new GetStatusResponse();
        resp.setStatus(status);
        return resp;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "RenameServerRequest")
    @ResponsePayload
    public RenameServerResponse rename(@RequestPayload RenameServerRequest req) {
        Server renamed = serverService.renameServer(req.getId(), req.getNewName());
        RenameServerResponse resp = new RenameServerResponse();
        resp.setServer(toServerType(renamed));
        return resp;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "StartServerRequest")
    @ResponsePayload
    public StartStopResponse startServer(@RequestPayload StartServerRequest req) {
        Server started = serverService.startServer(req.getId());
        StartStopResponse resp = new StartStopResponse();
        resp.setServer(toServerType(started));
        return resp;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "StopServerRequest")
    @ResponsePayload
    public StartStopResponse stopServer(@RequestPayload StopServerRequest req) {
        Server stopped = serverService.stopServer(req.getId());
        StartStopResponse resp = new StartStopResponse();
        resp.setServer(toServerType(stopped));
        return resp;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DeleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse deleteServer(@RequestPayload DeleteServerRequest req) {
        serverService.deleteServer(req.getId());
        DeleteServerResponse resp = new DeleteServerResponse();
        resp.setDeleted(true);
        return resp;
    }

    private ServerType toServerType(Server s) {
        ServerType t = new ServerType();
        t.setId(s.getId());
        t.setName(s.getName());
        t.setIpAddress(s.getIppAdress());
        t.setStatus(s.isStatus());
        return t;
    }
}


