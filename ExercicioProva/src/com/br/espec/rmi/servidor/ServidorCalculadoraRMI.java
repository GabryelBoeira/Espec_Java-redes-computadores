package com.br.espec.rmi.servidor;

import com.br.espec.rmi.Calculadora;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class ServidorCalculadoraRMI implements Calculadora {

    public ServidorCalculadoraRMI() {}

    public static void main(String[] args) {
        try {
            System.out.println("Servidor Iniciou");

            ServidorCalculadoraRMI rmi = new ServidorCalculadoraRMI();
            Calculadora skeleton = (Calculadora) UnicastRemoteObject.exportObject(rmi, 0);
            Registry servidorRegistry = LocateRegistry.createRegistry(1099);
            servidorRegistry.rebind("calculadora", skeleton);

            System.out.println("Servidor aguardando conexao....");
        } catch (RemoteException e) {
            System.out.println("Erro no servidor -> ");
            e.printStackTrace();
        }
    }

    @Override
    public long add(long a, long b) throws RemoteException { return a + b; }

    @Override
    public long sub(long a, long b) throws RemoteException { return a - b;}

    @Override
    public long mul(long a, long b) throws RemoteException {return a * b;}

    @Override
    public long div(long a, long b) throws RemoteException { return b == 0 ? 0L : a / b;}
}
