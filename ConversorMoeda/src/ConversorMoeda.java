import br.com.converter.interfaces.ConversaoFinanceira;

public class ConversorMoeda implements ConversaoFinanceira {
    @Override
    public void converterDolarParaReal(double valorDolar) {
        double cotacaoDolar = 5.15;
        double valorReal = valorDolar * cotacaoDolar;
        System.out.println("Seu valor em Dolar é R$: " + valorReal);
    }
}