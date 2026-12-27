import br.com.converter.interfaces.ConversaoFinanceira;

public class Convertendo {
    public static void main(String[] args) {
        ConversorMoeda conversor = new ConversorMoeda();
        conversor.converterDolarParaReal(5);
    }
}
