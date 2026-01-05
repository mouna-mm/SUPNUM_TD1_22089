# Partie B: Communication - SOA to REST Migration

Ce projet implémente une architecture hybride SOA/REST.
- **SOAP Service** (Legacy) : Gère les serveurs.
- **Middle Service** (Adapter) : Expose une API REST et communique avec le SOAP via XML.
- **Consumer Service** (Client) : Consomme l'API REST.

## 🚀 Démarrage Rapide

Il faut lancer les 3 services dans des terminaux séparés.

### 1. Démarrer SOAP Service (Port 8081)
```bash
cd soap-service
mvn spring-boot:run
```
Vérifier WSDL : `http://localhost:8081/ws/servers.wsdl`

### 2. Démarrer Middle Service (Port 8082)
```bash
cd middle-service
mvn spring-boot:run
```

### 3. Démarrer Consumer Service (Port 8083)
```bash
cd consumer-service
mvn spring-boot:run
```


---

## 📜 Contrats de Communication

Cette section définit formellement les interfaces pour chaque service.

### 1. Service SOAP (Source)
*   **Protocole** : SOAP 1.1 sur HTTP
*   **WSDL** : `http://localhost:8081/ws/servers.wsdl`
*   **Namespace** : `http://data_center/td1_soa_soap`
*   **Opérations** :
    *   `createServer` (Input: `name`, `ipAddress` | Output: `ServerType`)
    *   `listServers` (Output: `List<ServerType>`)
    *   `getServerById` (Input: `id` | Output: `ServerType`)
    *   `deleteServer` (Input: `id` | Output: `boolean`)

### 2. Middle Service (Médiateur REST)
*   **Base URL** : `http://localhost:8082/api/servers`
*   **Format** : JSON
*   **Endpoints** :

| Méthode | URI | Description | Input (JSON) | Output (JSON) |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/api/servers` | Liste tous les serveurs | - | `[{"id":1, ...}, ...]` |
| `POST` | `/api/servers` | Crée un serveur | `{"name":"...", "ipAddress":"..."}` | `{"id":1, ...}` |
| `GET` | `/api/servers/{id}` | Récupère un serveur | - | `{"id":1, ...}` |
| `GET` | `/api/servers/{id}/status` | Récupère le statut (actif/inactif) | - | `true` ou `false` |
| `PUT` | `/api/servers/{id}/rename?newName=...` | Renomme un serveur | - | `{"id":1, "name":"NewName", ...}` |
| `POST` | `/api/servers/{id}/start` | Démarre un serveur | - | `{"id":1, "status":true, ...}` |
| `POST` | `/api/servers/{id}/stop` | Arrête un serveur | - | `{"id":1, "status":false, ...}` |
| `DELETE` | `/api/servers/{id}` | Supprime un serveur | - | `true` ou `false` |

### 3. Consumer Service (Client REST)
Ce service consomme le Middle Service. Il expose une API similaire pour démonstration.
*   **Base URL** : `http://localhost:8083/client/servers`
*   **Format** : JSON
*   **Endpoints** : Identiques au Middle Service, préfixés par `/client`.

---

## 📚 Documentation Interactive (Contrats)

Accédez aux interfaces interactives pour explorer et tester les API (Inputs/Outputs) :

| Service | Type | Lien du Contrat / Interface | Description |
| :--- | :--- | :--- | :--- |
| **SOAP Service** | SOAP | [We dsdl](http://localhost:8081/ws/servers.wsdl) | Le fichier WSDL décrivant les opérations SOAP. |
| **Middle Service** | REST | [Swagger UI](http://localhost:8082/swagger-ui/index.html) | Interface Swagger pour explorer l'API REST du Middle Service. |
| **Consumer Service** | REST | [Swagger UI](http://localhost:8083/swagger-ui/index.html) | Interface Swagger pour explorer l'API REST du Consumer Service. |

### Note sur Swagger
Les interfaces Swagger vous permettent de voir :
*   Les **Endpoints** disponibles.
*   Le format exact des **Requêtes** (Input models).
*   Le format exact des **Réponses** (Output models).
*   Vous pouvez également **tester** les requêtes directement depuis le navigateur ("Try it out").

---

## 🧪 Tests Manuels (Curl)

### Vérifier la chaîne complète

1. **Créer un serveur (Via Consumer -> Middle -> SOAP)**
   ```bash
   curl -v -X POST -H "Content-Type: application/json" -d "{\"name\":\"Serv-01\",\"ipAddress\":\"192.168.1.10\"}" http://localhost:8083/client/servers
   ```

2. **Lister les serveurs (Via Consumer -> Middle -> SOAP)**
   ```bash
   curl -v http://localhost:8083/client/servers
   ```

3. **Vérifier direct au Middle**
   ```bash
   curl -v http://localhost:8082/api/servers
   ```

---

## 🛠️ Détails Techniques

### Format des Échanges
*   **Client -> Middle** : JSON.
*   **Middle -> SOAP** : XML (SOAP Envelope).

### Exemple de Flux (Création)
1.  **Client** envoie `POST /api/servers` avec JSON `{"name":"A", "ipAddress":"..."}`.
2.  **MiddleController** reçoit le JSON et appelle `SoapClient.createServer()`.
3.  **SoapClient** crée un objet `CreateServerRequest` (JAXB).
4.  **Spring WS** convertit cet objet en XML :
    ```xml
    <soapenv:Envelope ...>
       <soapenv:Body>
          <ns2:CreateServerRequest>
             <ns2:name>A</ns2:name>
             <ns2:ipAddress>...</ns2:ipAddress>
          </ns2:CreateServerRequest>
       </soapenv:Body>
    </soapenv:Envelope>
    ```
5.  **SOAP Service** traite la demande et retourne une réponse XML.
6.  **Middle Service** convertit la réponse XML en objet Java puis en JSON pour le client.
