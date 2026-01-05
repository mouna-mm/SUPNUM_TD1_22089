package data_center.td1_soa_soap.wsdl;
 

import jakarta.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory {

    public ObjectFactory() {
    }

    public ServerType createServerType() {
        return new ServerType();
    }

    public CreateServerRequest createCreateServerRequest() {
        return new CreateServerRequest();
    }

    public CreateServerResponse createCreateServerResponse() {
        return new CreateServerResponse();
    }

    public ListServersRequest createListServersRequest() {
        return new ListServersRequest();
    }

    public ListServersResponse createListServersResponse() {
        return new ListServersResponse();
    }

    public RenameServerRequest createRenameServerRequest() {
        return new RenameServerRequest();
    }

    public RenameServerResponse createRenameServerResponse() {
        return new RenameServerResponse();
    }

    public GetStatusRequest createGetStatusRequest() {
        return new GetStatusRequest();
    }

    public GetStatusResponse createGetStatusResponse() {
        return new GetStatusResponse();
    }

    public StartServerRequest createStartServerRequest() {
        return new StartServerRequest();
    }

    public StopServerRequest createStopServerRequest() {
        return new StopServerRequest();
    }

    public StartStopResponse createStartStopResponse() {
        return new StartStopResponse();
    }

    public DeleteServerRequest createDeleteServerRequest() {
        return new DeleteServerRequest();
    }

    public DeleteServerResponse createDeleteServerResponse() {
        return new DeleteServerResponse();
    }
}
