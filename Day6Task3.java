package javaclasstheory;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class buffer {

	public static void main(String[] args) throws IOException {
		
		String path = "C:\\Users\\Livewire\\Desktop\\java\\javatext.txt";
		
		BufferedWriter bw = new BufferedWriter(new FileWriter(path,true));
		bw.write("8");
		bw.newLine();
		bw.flush();
		bw.close();
		System.out.println("Data is Written");
		
		BufferedReader br = new BufferedReader(new FileReader(path));
		String line ;
		while((line = br.readLine())!=null) {
			System.out.println(line);
		}
		
	}

}
