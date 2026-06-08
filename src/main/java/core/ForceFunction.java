package core;

public interface ForceFunction {
    double calculate(double distance);

    public static ForceFunction InverseSquare = distance -> 1/(distance*distance);
    public static ForceFunction InverseLinear = distance -> 1/distance;
    public static ForceFunction InverseNLogN = distance -> 1/distance/Math.log10(distance);


}
