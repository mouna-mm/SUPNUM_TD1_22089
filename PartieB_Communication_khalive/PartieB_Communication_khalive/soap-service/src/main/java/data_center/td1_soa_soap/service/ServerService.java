package data_center.td1_soa_soap.service;

import data_center.td1_soa_soap.model.Server;
import java.util.List;
// On a besoin d’une interface pour définir les règles du jeu sans préciser comment chaque joueur va les exécuter.
public interface ServerService {

    Server createServer(Server server);

    List<Server> listeteServer();

    boolean getServerStatut(Long id);

    Server renameServer(Long id, String newName);

    Server startServer(Long id);

    Server stopServer(Long id);

    void deleteServer(Long id);
}
