package com.example;

import com.example.models.GestorFiscal;
import com.example.models.NotaFiscal;
import com.example.models.NotaFiscalProduto;
import com.example.models.NotaFiscalServico;

public class Main {
    public static void main(String[] args) {
        NotaFiscal nfProduct = new NotaFiscalProduto("bola", 56.90, 23.90);
        NotaFiscal nfServico = new NotaFiscalServico("bola", 8680.90, true);
        GestorFiscal gf = new GestorFiscal();

        gf.emitirNotasFiscais(nfProduct, nfServico);

        
        //System.out.println(nfProduct.calcularImpostos());
        //System.out.println(nfServico.calcularImpostos());
    }
}