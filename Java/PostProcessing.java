//Author: Jared Cho
//Name:5-axis Post-Processing Script for GCode
//Note! - uses XYZ BC B = Zenith C = Azimuth
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PostProcessing{

    //Matches and captures X100, Y0.1, E.1, etc
    public static final Pattern AXIS_PATTERN = Pattern.compile("([A-Za-z])([+-]?(?:\\d+\\.?\\d*|\\.\\d+))");
    //Matches and Caputures G1, G2
    public static final Pattern G_PATTERN = Pattern.compile("(?i)^(?:G0?[123]|G0?0)(\\s+.*)?$");
    //Maintains state for absolute vs. relative switches
    private double currentB = 45.0;
    private double currentC = 45.0;
    private double currentX = 0.0;
    private double currentY = 0.0;
    private double currentZ = 0.0;
    private boolean isAbsolute = false;
    //Specific Inputs
    private final double NOZZLEOFFSET;
    private final File IN;
    private final File OUT;

    //Constructor
    public PostProcessing(double nozzleOffset, File in) throws IOException{
        this.NOZZLEOFFSET = nozzleOffset;
        this.IN = in;
        this.OUT = new File("output.gcode");
        if(!OUT.createNewFile())
            System.err.println("File output.gcode already exists");
        
    }
    // Nozzle Vector Calculations
    public static double[] nozzleUnitVector(double b, double c){
        double x = Math.sin(Math.toRadians(b)) * Math.cos(Math.toRadians(c));
        double y = Math.sin(Math.toRadians(b)) * Math.sin(Math.toRadians(c));
        double z = Math.cos(Math.toRadians(b));
        return new double[]{x,y,z};
    }

    //Main Logic
    public String process(String in){
        if(in == null || in.isBlank())
                return in;
        int semicolonLoc = in.indexOf(";"); // For comments
        if(semicolonLoc == 0) return in;
        String data = semicolonLoc >= 0 ? in.substring(0,semicolonLoc) : in;
        String comment = semicolonLoc >= 0 ? in.substring(semicolonLoc) : "";
        data = data.trim();
        Matcher gMatcher = G_PATTERN.matcher(in);
        if(!gMatcher.matches()) return in;
        //Relative vs. Absolute checking
        if(in.contains("G90")){
            isAbsolute = false;
            return in;
        }
        else if(in.contains("G91")){
            isAbsolute = true;
            return in;
        }

        Double X = null;
        Double Y = null;
        Double Z = null;
        Double B = null;
        Double C = null;
        Double E = null;
        Double F = null;
        StringBuilder nonAxis = new StringBuilder();
        Matcher aMatcher = AXIS_PATTERN.matcher(in);
        int lastEnd = 0;
        while(aMatcher.find()){
            String part = data.substring(lastEnd, aMatcher.start());
            if(!data.isBlank()){
                nonAxis.append(part.trim()).append(" ");
            }
            lastEnd = aMatcher.end();
            char axis = Character.toUpperCase(aMatcher.group(1).charAt(0));
            double val = Double.parseDouble(aMatcher.group(2));
            switch(axis){
                case 'X' -> X = val;
                case 'Y' -> Y = val;
                case 'Z' -> Z = val;
                case 'B' -> B = val;
                case 'C' -> C = val;
                case 'E' -> E = val;
                case 'F' -> F = val;
                default -> nonAxis.append(axis).append(aMatcher.group(2)).append(" ");
            }
        }
        B = currentB;
        C = currentC;
    if(lastEnd < data.length()){
        String tail = data.substring(lastEnd);
        if(!tail.isBlank()){
            nonAxis.append(tail.trim()).append(" ");
        }
    }    
    double[] tranform = nozzleUnitVector(currentB, currentC);
    StringBuilder out = new StringBuilder();
    out.append(!nonAxis.toString().isEmpty() ? nonAxis.toString().trim() : "G1").append(" ");
    if(X != null){
        X = X + NOZZLEOFFSET * tranform[0];
        currentX += isAbsolute ? X : currentX + X;
        out.append("X").append(String.format("%.6f", X)).append(" ");
    }
    if(Y != null){
        Y = Y + NOZZLEOFFSET * tranform[1];
        currentY += isAbsolute ? Y : currentY + Y;
        out.append("Y").append(String.format("%.6f", Y)).append(" ");
    }
    if(Z != null){ 
        Z = Z + NOZZLEOFFSET * tranform[2];
        currentZ += isAbsolute ? Z : currentZ + Z;
        out.append("Z").append(String.format("%.6f", Z)).append(" ");
    }
    if(B != null){ 
        //currentB += isAbsolute ? B : currentB + B;
        out.append("B").append(String.format("%.6f", B)).append(" ");
    }
    if(C != null){
        //currentC = isAbsolute ? C : currentC + C;
        out.append("C").append(String.format("%.6f", C)).append(" ");
    }
    if(E != null){ 
        out.append("E").append(String.format("%.6f", E)).append(" ");
    }
    if(F != null){
        out.append("F").append(String.format("%.6f", F)).append(" ");
    }
    try {
        SecurityChecks.inPrintArea(this);
    } catch (Exception e) {
        System.err.println("Out of Bounds:" + e.getMessage());
    }
    out.append(comment.trim());
   
    return out.toString();
    
    }
    //File Management - move to new class later
    public void adjustFile() throws IOException{ 
        try(BufferedReader reader = new BufferedReader(new FileReader(IN));
            BufferedWriter writer = new BufferedWriter(new FileWriter(OUT));){
                String line;
                while((line = reader.readLine()) != null){
                    writer.write(process(line));
                    writer.newLine();
                }
        }
    }

    //Getters
    public double getCurrentX(){
        return currentX;
    }
    public double getCurrentY(){
        return currentY;
    }
    public double getCurrentZ(){
        return currentZ;
    }
     public double getCurrentB(){
        return currentB;
    }
     public double getCurrentC(){
        return currentC;
    }
}

