package konveniencia.infra.business;


public class CampoObrigatorioException extends BusinessException {
    public CampoObrigatorioException(String legenda) {
        super(BusinessMessage.E101,legenda);
    }

}
