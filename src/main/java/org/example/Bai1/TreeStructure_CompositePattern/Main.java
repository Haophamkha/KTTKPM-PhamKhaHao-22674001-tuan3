package org.example.Bai1.TreeStructure_CompositePattern;




import java.io.File;


public class Main {
    public static void main(String[] args) {
        FileSystemItem file1 = (FileSystemItem) new File("file1.txt");
        FileSystemItem file2 = (FileSystemItem) new File("file2.txt");

        Folder folder1 = new Folder("Folder1");
        Folder folder2 = new Folder("Folder2");

        folder1.add(file1);
        folder1.add(folder2);
        folder2.add(file2);

        folder1.showDetails();
    }
}



