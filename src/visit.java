import java.util.*;
import java.io.*;

public class visit {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("visit: usage:\n  visit [path] [arguments]\n  visit -l for license and visit -v for version information.");
            System.exit(0);
        } else {
            String path = args[0];
            if (args.length > 1) {
                // process arguments
                // todo
                if (args[1].equals("-c")) {
                    // executes a command
                    try {
                        ProcessBuilder c = new ProcessBuilder(args[2], path);
                        Process process = c.start();
                        c.redirectErrorStream(true);
                    } catch (Exception e) {
                        // todo
                        e.printStackTrace();
                    }
                } else if (args[1].equals("-d")) {
                    // handle directories
                    // todo
                }
            } else if (path.equals("-l")) {
                System.out.println("visit is licensed under the GNU General Public License v3\nNO WARRANTY OF ANY KIND IS PROVIDED!");
            } else if (path.equals("-v")) {
                System.out.println("visit v1.0 by Bruce Li\nrunning on "+ System.getProperty("os.name")+" with "+System.getProperty("java.vendor")+" java " + System.getProperty("java.version")+".");
            }else {
               printFile(path); 
            }
        }
    }
    public static void printFile(String path) {
        File f = new File(path);
        try (Scanner s = new Scanner(f)) {
            while (s.hasNextLine()) {
                System.out.println(s.nextLine());
            }
        } catch (Exception e) {
            System.out.println("visit: an error occurred.");
        }
    }
}
