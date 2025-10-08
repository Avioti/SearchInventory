package com.pluralsight;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
public class Store {
    public static void main(String[] args) {

        boolean storeActive = true;
        while(storeActive){

            Scanner scanner = new Scanner(System.in);
            System.out.println("What do you want to do?");
            System.out.println("1- List all products");
            System.out.println("2- Lookup a product by its id");
            System.out.println("3- Find all products within a price range");
            System.out.println("4- Add a new product");
            System.out.println("5- Quit the application");
            System.out.print("Enter Command: ");
            int optionChoice = scanner.nextInt();
            scanner.nextLine();

            switch (optionChoice){
                case 1:
                    allProducts();
                    break;

                case 2:
                    System.out.println("What is the id #");
                    System.out.print("Enter: ");
                    lookup(scanner.nextInt());


                    break;


                case 3:
                    System.out.println("Enter the Prices");
                    System.out.print("Lowest:  ");
                    double lowest = scanner.nextDouble();
                    System.out.print("Highest: ");
                    double highest = scanner.nextDouble();
                    priceRange(lowest,highest);

                    break;


                case 4:
                    System.out.println("Enter in the new Product details in order");
                    System.out.print("Id: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Price: ");

                    float price = scanner.nextFloat() ;


                    addProduct(id,name,price);

                    break;

                case 5:
                    storeActive = false;

                    break;


            }

        }


    }
    public static ArrayList<Product> getInventory() {
        ArrayList<Product> inventory = new ArrayList<Product>();
        try{
            FileReader fileReader = new FileReader("src/main/resources/inventory.csv");
            BufferedReader buffReader = new BufferedReader(fileReader);
            String input;

            while ((input = buffReader.readLine()) !=null){
               String[] words = input.split("\\|");

               int id = Integer.parseInt(words[0]);
               String product = words[1];
               float price = Float.parseFloat(words[2]);


               inventory.add(new Product(id,product,price));

            }

        }catch(Exception e){
            e.printStackTrace();

        }


        return inventory;
    }

    public static void allProducts(){
        ArrayList<Product> inventory = getInventory();
        System.out.println("We carry the following inventory: ");
        Collections.sort(inventory, Comparator.comparing(Product::getName));
        for (int i = 0; i < inventory.size(); i++) {
            Product p = inventory.get(i);

            System.out.printf("id: %d %s - Price: $%.2f\n",
                    p.getId(), p.getName(), p.getPrice());
        }
    }


    public static void lookup(int id){
        ArrayList<Product> inventory = getInventory();
        Collections.sort(inventory, Comparator.comparing(Product::getName));
        for (int i = 0; i < inventory.size(); i++) {
            Product p = inventory.get(i);

            if(p.getId() == id){
                System.out.printf("id: %d %s - Price: $%.2f\n",
                        p.getId(), p.getName(), p.getPrice());
            }

        }
    }

    public static void priceRange(double lowestPrice, double highestPrice){
        ArrayList<Product> inventory = getInventory();
        Collections.sort(inventory, Comparator.comparing(Product::getName));
        for (int i = 0; i < inventory.size(); i++) {
            Product p = inventory.get(i);

            if(p.getPrice() <= highestPrice && p.getPrice() >= lowestPrice){
                System.out.printf("id: %d %s - Price: $%.2f\n",
                        p.getId(), p.getName(), p.getPrice());
            }

        }
    }

    public static void addProduct(int id, String name, float price){
        ArrayList<Product> inventory = getInventory();
        try{

            FileWriter fileWriter = new FileWriter("src/main/resources/inventory.csv" , true);

            BufferedWriter bufWriter = new BufferedWriter(fileWriter);
            bufWriter.newLine();
            String format = String.format("%d|%s|%.2f", id, name, price);
            bufWriter.write(format);
            bufWriter.close();

        }catch(Exception e){
            e.printStackTrace();

        }

    }


}
