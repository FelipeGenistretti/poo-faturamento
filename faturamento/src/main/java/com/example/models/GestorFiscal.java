package com.example.models;

import java.util.Arrays;

public class GestorFiscal {

    public void emitirNotasFiscais(NotaFiscal... notasFiscais){
       Arrays.stream(notasFiscais).forEach(nf -> nf.emitir());      
    }

}
