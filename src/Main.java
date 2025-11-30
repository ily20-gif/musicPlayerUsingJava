import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main (String[] arg){

        //how to play audio with java (.wav , .au , .aiff)

        String filePath = "src\\oblieMoi.wav";
        File file = new File(filePath);
        //try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)) if we do that we don't need the bloc finally for audioStream.close()
        try (Scanner scanner = new Scanner(System.in);
             AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)
        ){


            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            String response = "";
            while (!response.equals("Q")){

                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.print("Enter ur choice: ");
                response = scanner.nextLine().toUpperCase();

                switch (response){
                    case "P"->clip.start();
                    case "S"->clip.stop();
                    case "R"->clip.setMicrosecondPosition(0);
                    case "Q"->clip.close();
                    default->System.out.println("invalid choice");

                }
            }




        }
        catch (FileNotFoundException e){
            System.out.println("couldn't locate file");
        }
        catch (UnsupportedAudioFileException e){
            System.out.println("Audio file is not supported");
        }
        catch (LineUnavailableException e){
            System.out.println("Unable to access audio ressource");
        }
        catch (IOException e){
            System.out.println("Somthing went wrong");
        }

    }
}
