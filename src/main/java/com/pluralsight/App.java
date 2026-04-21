package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {

        FileReader fileReader = new FileReader("goldilocks.txt");
        BufferedReader bufferedReader = new BufferedReader(fileReader);

        String story = bufferedReader.readLine();
        while (story != null) {
            System.out.println(story);
            story = bufferedReader.readLine();
        }


    }
}
