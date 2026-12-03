//Author: Jared Cho
//Name:5-axis Post-Processing Script for GCode
//Note! - uses XYZ BC B = Zenith C = Azimuth
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.regex.Pattern;

import javax.print.DocFlavor.READER;
public class PostProcessing{

    //Matches and captures X100, Y0.1, E.1, etc
    public static final Pattern AXIS_PATTERN = Pattern.compile("([A-Za-z])([+-]?(?:\\d+\\.?\\d*|\\.\\d+))");
    
    //Maintains state for absolute vs. relative switches
    private double currentX = 0.0;
    private double currentY = 0.0;
    private double currentZ = 0.0;
    private double currentB = 0.0;
    private double currentC = 0.0;
    private final double NOZZLEOFFSET;
    private final File IN;
    private final File OUT;

    public PostProcessing(double nozzleOffset, File in) throws IOException{
        this.NOZZLEOFFSET = nozzleOffset;
        this.IN = in;
        this.OUT = new File("output.gcode");
        if(!OUT.createNewFile())
            System.err.println("File output.gcode already exists");
        
    }

    public static double[] nozzleUnitVector(double b, double c){
        double x = Math.sin(Math.toRadians(b)) * Math.cos(Math.toRadians(c));
        double y = Math.sin(Math.toRadians(b)) * Math.sin(Math.toRadians(c));
        double z = Math.cos(Math.toRadians(c));
        return new double[]{x,y,z};
    }

    public void process(){
        
    }
    public void adjustFile() throws IOException{ 
        try(BufferedReader reader = new BufferedReader(new FileReader(IN));
            BufferedWriter writer = new BufferedWriter(new FileWriter(OUT));){

        }
    }

    //Getters and Setters - Encapsulation
    public void setCurrentX(double x){
        currentX = x;
    }
     public void setCurrentY(double y){
        currentY = y;
    }
     public void setCurrentZ(double z){
        currentZ = z;
    }
    public double getCurrentX(){
        return currentX;
    }
    public double getCurrentY(){
        return currentY;
    }
    public double getCurrentZ(){
        return currentZ;
    }

}

