package rmiArrayTask.interfaces;

import java.io.Serializable;

public class Result implements Serializable {
    private static final long serialVersionUID = 1L;
    public double min;
    public double max;
    public double average;

    public Result(double min, double max, double average) {
        this.min = min;
        this.max = max;
        this.average = average;
    }

    @Override
    public String toString() {
        return "Min: " + min + ", Max: " + max + ", Avg: " + average;
    }
}