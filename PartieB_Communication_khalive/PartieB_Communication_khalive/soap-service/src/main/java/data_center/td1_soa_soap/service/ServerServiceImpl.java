package data_center.td1_soa_soap.service;

import data_center.td1_soa_soap.model.Server;
import data_center.td1_soa_soap.repository.ServerRepository;
import data_center.td1_soa_soap.exception.SoapFaultException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
// @Transactional est utilisé pour garantir que toutes les actions sur la base se font ensemble ou aucune,
@Transactional
public class ServerServiceImpl implements ServerService {

    private final ServerRepository serverRepository;

    public ServerServiceImpl(ServerRepository serverRepository) {
        this.serverRepository = serverRepository;
    }
//  indiquer qu'on implémente/surcharge une méthode d'une interface ou classe parente. (verifie la conformite des methodes)
    @Override
    // public Server = type de retour  :objet de type Server 
    public Server createServer(Server server) {
        return serverRepository.save(server);
    }

    @Override
    public List<Server> listeteServer() {
        return serverRepository.findAll();
    }

    @Override
    public boolean getServerStatut(Long id) {
        return serverRepository.findById(id)
                .orElseThrow(() -> new SoapFaultException("Server not found with id: " + id))
                .isStatus();
    }

    @Override
    public Server renameServer(Long id, String newName) {
        Server s = serverRepository.findById(id)
                .orElseThrow(() -> new SoapFaultException("Server not found with id: " + id));
        s.setName(newName);
        return serverRepository.save(s);
    }

    @Override
    public Server startServer(Long id) {
        Server s = serverRepository.findById(id)
                .orElseThrow(() -> new SoapFaultException("Server not found with id: " + id));
        s.setStatus(true);
        return serverRepository.save(s);
    }

    @Override
    public Server stopServer(Long id) {
        Server s = serverRepository.findById(id)
                .orElseThrow(() -> new SoapFaultException("Server not found with id: " + id));
        s.setStatus(false);
        return serverRepository.save(s);
    }

    @Override
    public void deleteServer(Long id) {
        // verifie qu'elle est existe avant la supression;
        if (!serverRepository.existsById(id)) {
            throw new SoapFaultException("Server not found with id: " + id);
        }
        serverRepository.deleteById(id);
    }
}
