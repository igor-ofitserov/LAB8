package rmiArrayTask.client;

import rmiArrayTask.interfaces.ArrayProcessor;
import rmiArrayTask.interfaces.Result;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Client {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            ArrayProcessor stub = (ArrayProcessor) registry.lookup("ArrayService");

            double[] data = {12.5, 4.2, 55.0, 9.1, -3.4, 22.8};
            System.out.println("Sending array to server...");

            Result res = stub.processArray(data);
            System.out.println("Analysis results received from server:");
            System.out.println(res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}