package org.pbo.pethealthrecord.app.utils;

public class FileStorageUtils {
    
    public static String getFileExtension(String fileName) {
        if (fileName == null || fileName.lastIndexOf(".") == -1) {
            return ""; // Tidak ada ekstensi
        }
        return fileName.substring(fileName.lastIndexOf("."));
    }
}