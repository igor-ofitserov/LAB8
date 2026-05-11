package rmiArrayTask.server;

import rmiArrayTask.interfaces.ArrayProcessor;
import rmiArrayTask.interfaces.Result;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ArrayProcessorImpl extends UnicastRemoteObject implements ArrayProcessor {
    protected ArrayProcessorImpl() throws RemoteException {
        super();
    }

    @Override
    public Result processArray(double[] data) throws RemoteException {
        if (data == null || data.length == 0) return new Result(0, 0, 0);

        double min = data[0];
        double max = data[0];
        double sum = 0;

        for (double d : data) {
            if (d < min) min = d;
            if (d > max) max = d;
            sum += d;
        }

        return new Result(min, max, sum / data.length);
    }
}