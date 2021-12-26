package com.br.espec.rmi.cliente;

import com.br.espec.rmi.Calculadora;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClienteCalculadoraRMI {

    public static void main(String[] args) {
        try {
            Registry registro = LocateRegistry.getRegistry(1099);
            Calculadora stub = (Calculadora) registro.lookup("calculadora");

            System.out.println("A soma de 10 + 10 = " + stub.add(10L, 10L));
            System.out.println("O subitracao de 50 - 45 = " + stub.sub(50L, 45L));
            System.out.println("A multiplicacao de 10 * 10 = " + stub.mul(10L, 10L));
            System.out.println("A divisao de 10/2 = " + stub.div(10L, 2L));
        } catch(Exception e) {
            System.out.println("Erro no cliente -> " + e.getStackTrace());
        }
    }
}
