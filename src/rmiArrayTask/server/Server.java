package rmiArrayTask.server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            ArrayProcessorImpl obj = new ArrayProcessorImpl();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("ArrayService", obj);
            System.out.println("RMI Array Server is ready.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}