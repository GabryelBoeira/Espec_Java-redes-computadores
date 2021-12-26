package com.br.espec.gabryel.servidor;

import com.br.espec.gabryel.model.Voto;
import com.br.espec.gabryel.service.ContarVotosService;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ServidorRMI implements ContarVotosService {

    private static final List<Voto> TOTAL_VOTOS = new ArrayList<>();
    private static final ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(0);

    public static void main(String[] args) {
        try {
            scheduledExecutorService.scheduleWithFixedDelay(new Runnable() {
                @Override
                public void run() {
                    exibirParciais();
                }
            }, 5L, 5L, TimeUnit.SECONDS);

            System.out.println("Iniciando servidor");
            ServidorRMI servidorRMI = new ServidorRMI();
            ContarVotosService stub = (ContarVotosService) UnicastRemoteObject.exportObject(servidorRMI, 0);
            Registry registro = LocateRegistry.createRegistry(1099);
            registro.bind("votos", stub);

            System.out.println("Servidor RMI está pronto!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void adicionarVotos(final List<Voto> votoList) throws RemoteException {
        Voto votoUpdate;

        for (Voto votoAdd : votoList) {
            votoUpdate = TOTAL_VOTOS.stream().filter(voto -> votoAdd.getCandidato().getNumCantidado() == voto.getCandidato().getNumCantidado()).findFirst().orElse(null);

            if (votoUpdate == null || votoUpdate.getCandidato().getNumCantidado() == votoAdd.getCandidato().getNumCantidado()) {
                votoUpdate = new Voto(votoAdd.getTotalVotos(), votoAdd.getCandidato());
                TOTAL_VOTOS.add(votoUpdate);
            } else {

                TOTAL_VOTOS.remove(votoUpdate);
                votoUpdate = new Voto((votoAdd.getTotalVotos() + votoUpdate.getTotalVotos()), votoAdd.getCandidato());
                TOTAL_VOTOS.add(votoUpdate);
            }
        }
    }

    public static void exibirParciais() {
        System.out.println("Parcias dos cantitados até o momento:");
        for (Voto voto : TOTAL_VOTOS) {
            System.out.println(" ");
            System.out.println("Voto: " + voto.toString());
        }
    }
}