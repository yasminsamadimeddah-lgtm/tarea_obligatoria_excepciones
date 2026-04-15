package eje1;

import java.util.ArrayList;
import java.util.Scanner;



public class leerlineaOK {
    public static void main ( String argv[]) {
    	Scanner sc = new Scanner(System.in);
    	ArrayList<String> insultos=new ArrayList<>();
    	insultos.add("caca");
    	insultos.add("culo");
    	insultos.add("pedo");
    	insultos.add("pis");
    	
    	int contador=0;
    	System.out.println("----Bienvenido----");
    	while(contador<3) {
    		boolean contiene =false;
        	String frase=sc.nextLine();

    		try {
    		for(String n:insultos) {
    		if(frase.contains(n)) {
    			contiene=false;
    			contador++;
    			throw new BurradasNOException(n); 
    		}else if(frase.equals(".")) {
    			System.out.println("chaooooo");
    			break;
    		
    	}else {
    		contiene =true;
    	}
    	}
    	}catch(BurradasNOException e) {
    		System.out.println("Error no se permite lenguaje obsceno  ");
    	}if(contiene) {
    		System.out.println("okis");
    	}
    	}
    	if(contador>=3) {
    		System.out.println("Se acabaron las oportunidades...");
    	}
    	
    	
    }

}
