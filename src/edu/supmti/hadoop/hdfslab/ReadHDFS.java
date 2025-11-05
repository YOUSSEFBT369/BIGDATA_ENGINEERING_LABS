package edu.supmti.hadoop.hdfslab;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class ReadHDFS {
    public static void main(String[] args) throws IOException {
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        
        String filePath = args.length > 0 ? args[0] : "/user/root/input/achats.txt";
        Path path = new Path(filePath);
        
        FSDataInputStream inStream = fs.open(path);
        BufferedReader br = new BufferedReader(new InputStreamReader(inStream));
        
        String line = null;
        while((line = br.readLine()) != null) {
            System.out.println(line);
        }
        
        br.close();
        inStream.close();
        fs.close();
    }
}
