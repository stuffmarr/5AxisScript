import java.io.*;
public class Run{
    public static void main(String[] args) throws IOException{
        if(args.length != 2){
            System.err.println("Please provide one Argument: nozzle offset and the input g-code file");
        }
        PostProcessing run = new PostProcessing(Integer.parseInt(args[0]), new File(args[1]));
        run.process();
        System.out.println("Output Written to output.gcode");
        
    }
}