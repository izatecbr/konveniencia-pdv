package konveniencia.infra.business;

import static konveniencia.infra.business.BusinessMessage.E204;

public class ConsultaSemRegistrosException extends BusinessException {
    public ConsultaSemRegistrosException() {
        super(E204);
    }
}
