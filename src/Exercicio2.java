interface MetodoPagamento {
    boolean processarPagamento(double valor);
}

class CartaoCredito implements MetodoPagamento {
    String numeroCartao, nomeTitular, validade;
    CartaoCredito(String numeroCartao, String nomeTitular, String validade) {
        this.numeroCartao = numeroCartao; this.nomeTitular = nomeTitular; this.validade = validade;
    }
    public boolean processarPagamento(double valor) {
        if (valor > 0) {
            System.out.println("Pagamento com cartão de crédito processado no valor de R$" + valor);
            return true;
        }
        return false;
    }
}

class Boleto implements MetodoPagamento {
    String codigoBarra, dataVencimento;
    Boleto(String codigoBarra, String dataVencimento) {
        this.codigoBarra = codigoBarra; this.dataVencimento = dataVencimento;
    }
    public boolean processarPagamento(double valor) {
        System.out.println("Pagamento com boleto gerado. Pague até " + dataVencimento + ". Valor: R$" + valor);
        return true;
    }
}

class Pix implements MetodoPagamento {
    String chavePix;
    Pix(String chavePix) { this.chavePix = chavePix; }
    public boolean processarPagamento(double valor) {
        System.out.println("Pagamento com Pix realizado para a chave " + chavePix + ". Valor: R$" + valor);
        return true;
    }
}

public class Exercicio2 {
    static void realizarPagamento(MetodoPagamento metodo, double valor) {
        metodo.processarPagamento(valor);
    }
    public static void main(String[] args) {
        MetodoPagamento cartao = new CartaoCredito("1234 5678 9012 3456", "João Silva", "12/27");
        MetodoPagamento boleto = new Boleto("00123456789012345678901234567890123456789012", "10/11/2025");
        MetodoPagamento pix = new Pix("[joao@pix.com](mailto:joao@pix.com)");
        realizarPagamento(cartao, 250.0);
        realizarPagamento(boleto, 300.0);
        realizarPagamento(pix, 150.0);
    }
}
