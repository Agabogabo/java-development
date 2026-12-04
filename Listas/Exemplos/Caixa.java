package Listas.Exemplos;

import java.util.List;

public class Caixa {
    public void fecharLote(List<Pagamento> pagamentos) {
        for (Pagamento p : pagamentos) {
            p.executar();
        }
    }

}
