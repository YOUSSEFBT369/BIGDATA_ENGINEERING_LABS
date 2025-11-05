package edu.supmti.hadoop.hdfslab;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
    public static void main(String[] args) {
        Configuration conf = new Configuration();
        FileSystem fs;
        try {
            fs = FileSystem.get(conf);
            
            // Utiliser les arguments ou valeurs par défaut
            String basePath = args.length > 0 ? args[0] : "/user/root/input";
            String fileName = args.length > 1 ? args[1] : "purchases.txt";
            String newFileName = args.length > 2 ? args[2] : "achats.txt";

            Path filepath = new Path(basePath, fileName);
            
            if(!fs.exists(filepath)){
                System.out.println("File does not exists: " + filepath);
                System.exit(1);
            }
            
            FileStatus infos = fs.getFileStatus(filepath);
            
            System.out.println("=== File Information ===");
            System.out.println("File Name: " + filepath.getName());
            System.out.println("File Size: " + infos.getLen() + " bytes");
            System.out.println("File owner: " + infos.getOwner());
            System.out.println("File permission: " + infos.getPermission());
            System.out.println("File Replication: " + infos.getReplication());
            System.out.println("File Block Size: " + infos.getBlockSize());
            
            // Renommer le fichier
            Path newPath = new Path(basePath, newFileName);
            boolean renamed = fs.rename(filepath, newPath);
            if (renamed) {
                System.out.println("File successfully renamed to: " + newPath);
            } else {
                System.out.println("Failed to rename file");
            }
            
            fs.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
