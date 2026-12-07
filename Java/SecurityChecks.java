
public class SecurityChecks {
    private static final double MIN_X = 0;
    private static final double MAX_X = 250;
    private static final double MIN_Y = 0;
    private static final double MAX_Y = 250;
    private static final double MIN_Z = 0;
    private static final double MAX_Z = 250;
    private static final double MIN_B = 0;
    private static final double MAX_B = 180;
    private static final double MIN_C = 0;
    private static final double MAX_C = 180;
    private static final double ANGULAR_CLEARANCE = 20;
    private static final double Z_CLEARANCE = 20;
    public static void inPrintArea(PostProcessing object) throws Exception{
        if(!inRange(MIN_X, MAX_X, object.getCurrentX())){
            throw new Exception("X");
        }
        if(!inRange(MIN_Y, MAX_Y, object.getCurrentY())){
            throw new Exception("Y");
        }
        if(!inRange(MIN_Z, MAX_Z, object.getCurrentZ())){
            throw new Exception("Z");
        }
        if(!inRange(MIN_B, MAX_B, object.getCurrentB())){
            throw new Exception("B");
        }
        if(!inRange(MIN_C, MAX_C, object.getCurrentC())){
            throw new Exception("C");
        }
    }
    public static boolean collisionChecks(PostProcessing object){
        double clearanceR = Z_CLEARANCE * Math.tan(Math.toRadians(ANGULAR_CLEARANCE));
        double clearanceZ = Z_CLEARANCE;
        return true;
    }
    public static boolean inRange(double min, double max, double num){
        return min <= num && min <= max;
    }
}
