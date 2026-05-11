package rmiArrayTask.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ArrayProcessor extends Remote {
    Result processArray(double[] data) throws RemoteException;
}