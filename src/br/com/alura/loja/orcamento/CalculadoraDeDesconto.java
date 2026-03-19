package br.com.alura.loja.orcamento;

import java.math.BigDecimal;

public class CalculadoraDeDesconto {



    public BigDecimal calcular(Orcamento orcamento) {




        Desconto cadeiaDeDescontos;
        cadeiaDeDescontos = new DescontoParaOrcamentocomMaisDecincoItens(
                new DescontoParaOrcamentocomMaisDeQuinhentos( new SemDesconto()));

        // chain of responsabilit



        return cadeiaDeDescontos.calcular(orcamento);



        }

}













