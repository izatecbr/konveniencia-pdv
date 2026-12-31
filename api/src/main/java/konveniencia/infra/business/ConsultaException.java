package konveniencia.infra.business;


import static konveniencia.infra.business.BusinessMessage.E199;

public class ConsultaException extends BusinessException{
    public ConsultaException(String sufixo){
        super(E199,sufixo);
    }
}
