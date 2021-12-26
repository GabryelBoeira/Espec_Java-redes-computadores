package com.br.espec.gabryel.cliente;

import com.br.espec.gabryel.model.Candidato;
import com.br.espec.gabryel.model.Voto;
import com.br.espec.gabryel.service.ContarVotosService;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.ArrayList;
import java.util.List;

public class ClienteRMI {

    public static void main(String[] args) {

        try {
            Registry servidorRegistry = LocateRegistry.getRegistry("127.0.0.1", 1099);
            ContarVotosService stub = (ContarVotosService) servidorRegistry.lookup("votos");

            List<Voto> votosUrna = new ArrayList<>();
            votosUrna.add(new Voto(26, new Candidato("José", 5)));
            votosUrna.add(new Voto(35, new Candidato("Zé", 43)));
            votosUrna.add(new Voto(60, new Candidato("João", 22)));
            votosUrna.add(new Voto(12, new Candidato("Maria", 14)));
            votosUrna.add(new Voto(20, new Candidato("Marcia", 26)));
            votosUrna.add(new Voto(36, new Candidato("Bianca", 36)));
            votosUrna.add(new Voto(62, new Candidato("Mario", 45)));
            votosUrna.add(new Voto(78, new Candidato("Manuela", 52)));

            stub.adicionarVotos(votosUrna);
            System.out.println("Votos Enviados");
        } catch (RemoteException e) {

            e.printStackTrace();
        } catch (NotBoundException e) {

            System.out.println("Nao encontrou a interface do pelo nome no servidor");
            e.printStackTrace();
        }
    }
}
