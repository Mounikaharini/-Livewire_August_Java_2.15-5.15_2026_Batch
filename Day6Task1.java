package javaclasstheory;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class fh {
	
	public static void createfile(File f) {
		//file path with file name
		try {
			if(f.createNewFile()) {
				System.out.println("File created");
			}
			else {
				System.out.println("File Already Created");
			}
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	
	public static void createfolder() {
		// folder path with folder name
		String filepath = "C:\\Users\\Livewire\\Desktop\\java\\tasks";
		File f = new File(filepath);
		if(f.mkdir()) {
			System.out.println("folder created");
		}
		else {
			System.out.println("folder already created");
		}
	}
	
	
	public static void write(String filepath) {
		FileWriter f;
		try {
			f = new FileWriter(filepath);
			f.write("mmm mmm mmm mmm");
			System.out.println("Data Written");
			f.flush();
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	
	public static void append(String filepath) {
		FileWriter f;
		try {
			f = new FileWriter(filepath,true);
			f.write("\nnnnnnnnnnnnnnnnnnn nnnnnnnnnnnnnnnnn");
			System.out.println("Data Written");
			f.flush();
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void read(File f) {
		try {
			Scanner s = new Scanner(f);
			while (s.hasNextLine()) {
				System.out.println(s.nextLine());
			}
			s.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void deleteFile(File filepath) {
		if(filepath.delete()) {
			System.out.println("File Is Deleted");
		}
		else {
			System.out.println("File Not Found");
		}
	}

	public static void main(String[] args) {
		
//		String filepath = "C:\\Users\\Livewire\\Desktop\\java\\mmmm.txt";
//		File f = new File(filepath);
//		System.out.println(f.exists());
//		System.out.println(f.isFile());
//		System.out.println(f.isDirectory());
//		System.out.println(f.canRead());
//		System.out.println(f.canWrite());
//		System.out.println(f.getName());
//		System.out.println(f.getParent());
		
		String filepath = "C:\\Users\\Livewire\\Desktop\\java\\mmmm.txt";
		File f = new File(filepath);
//		createfile(f);
//		createfolder();
//		write(filepath);
//		append(filepath);
//		read(f);
//		deleteFile(f);

	}
	

}
