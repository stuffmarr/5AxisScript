import java.io.*;
public class Run{
    public static void main(String[] args) throws IOException{
        if(args.length != 2){
            System.err.println("Please provide two Arguments: nozzle offset and the input g-code file");
        }
        PostProcessing run = new PostProcessing(Double.parseDouble(args[0]), new File(args[1]));
        run.adjustFile();
        System.out.println("Output Written to output.gcode");
    }
}
