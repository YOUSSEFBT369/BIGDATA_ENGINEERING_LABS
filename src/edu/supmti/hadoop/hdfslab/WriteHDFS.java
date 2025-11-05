package edu.supmti.hadoop.hdfslab;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class WriteHDFS {
    public static void main(String[] args) throws IOException {
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        
        String filePath = args.length > 0 ? args[0] : "/user/root/input/bonjour.txt";
        Path path = new Path(filePath);
        
        if (!fs.exists(path)) {
            FSDataOutputStream outStream = fs.create(path);
            outStream.writeBytes("Bonjour tout le monde !\n");
            if (args.length > 1) {
                outStream.writeBytes("Message: " + args[1] + "\n");
            }
            outStream.close();
            System.out.println("File created: " + path);
        } else {
            System.out.println("File already exists: " + path);
        }
        
        fs.close();
    }
}
