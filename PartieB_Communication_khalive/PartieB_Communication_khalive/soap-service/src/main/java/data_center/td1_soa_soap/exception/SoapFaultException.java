package data_center.td1_soa_soap.exception;

// RuntimeException = classe pour les erreurs d'exécution (problèmes qui arrivent à la runtime, pas à la compilation).
public class SoapFaultException extends RuntimeException {
    public SoapFaultException(String message) {
        super(message);
    }
}

// difference entre Compile-time et Runtime
// Compile-time = vérifier les règles avant le match
// Runtime = erreur qui arrive PENDANT le match (ex: un joueur se blesse)