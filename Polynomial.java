package Polynomial;
import java.lang.Math;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Polynomial {
	double[] non_zero;
	int[] exponent;
	
	public Polynomial() {
		non_zero = new double[1];
		exponent = new int[1];
	}
	
	public Polynomial(double[] arr, int[] exp) {
		non_zero = new double[arr.length];
		exponent = new int[exp.length];
		non_zero = arr;
		exponent = exp;
	}
	public Polynomial(File f) {
		try {
			Scanner scanner = new Scanner(f);
			if(scanner.hasNextLine() == false){
			    non_zero = new double[0];
			    exponent = new int[0];
			    return;
			}
			String line = scanner.nextLine();
			String[] units = line.split("-+");
			non_zero = new double[units.length];
			exponent = new int[units.length];
			non_zero[0] = Double.parseDouble(units[0]);
			exponent[0] = 0;
			for(int i = 1; i < units.length; i++){
				String[] unit = units[i].split("x");
				int idxOfMinus = line.indexOf(units[i]) - 1;
				if(line.charAt(idxOfMinus) == '-') {
					non_zero[i] = (Double.parseDouble(unit[0])) * (-1);
				}else {
					non_zero[i] = Double.parseDouble(unit[0]);
				}
				exponent[i] = Integer.parseInt(unit[1]);
			}
		} catch (FileNotFoundException e) {
			System.out.print("error file not found");
			non_zero = new double[0];
	        exponent = new int[0];
		}
	}
	
	public void saveToFile(String name){
		String poly = "";
		poly = poly + non_zero[0];
		for(int i = 1; i < non_zero.length; i++){
			if(non_zero[i] > 0) {
				poly += "+" + non_zero[i] + "x" + exponent[i];
			}else {
				poly += non_zero[i] + "x" + exponent[i];
			}
		}
		try {
			FileWriter writer = new FileWriter(name);
			writer.write(poly);
		}catch(IOException e) {
			System.out.print("no file");
		}
	}

	public Polynomial add(Polynomial argue) {
		Polynomial answer;
//		if(argue.non_zero.length > this.non_zero.length) {
//			answer = new Polynomial(argue.non_zero, argue.exponent);
//		}else {
//			answer = new Polynomial(this.non_zero, this.exponent);
//		}
//		ArrayList<Double> temp_NonZero = new ArrayList<Double>();
//		ArrayList<Integer> temp_Exp = new ArrayList<Integer>();
		ArrayList<Double> combined_nonZero = new ArrayList<Double>();
		ArrayList<Integer> combined_exp = new ArrayList<Integer>();
		for(int i = 0; i < this.exponent.length; i++) {
			combined_exp.add(this.exponent[i]);
		}
		for(int i = 0; i < argue.exponent.length; i++) {
			combined_exp.add(argue.exponent[i]);
		}
		for(int i = 0; i < this.non_zero.length; i++) {
			combined_nonZero.add(this.non_zero[i]);
		}
		for(int i = 0; i < argue.non_zero.length; i++) {
			combined_nonZero.add(argue.non_zero[i]);
		}
		for(int i = 0; i < combined_nonZero.size(); i++){
			for(int j = i+1; j < combined_exp.size(); j++){
				if(combined_exp.get(i) == combined_exp.get(j)){
					double added = combined_nonZero.get(i) + combined_nonZero.get(j);
					combined_nonZero.set(i, added);
					combined_nonZero.remove(j);
					combined_exp.remove(j);
				}
			}
		}
//		while(i < Math.min(this.non_zero.length, argue.non_zero.length)) {
//			if(this.exponent[i] == argue.exponent[j]) {
//				temp_NonZero.add(this.non_zero[i] + argue.non_zero[j]);
//				temp_Exp.add(this.exponent[i]);
//				i++;
//				j++;
//			}else {
//				temp_NonZero.add(this.non_zero[i]);
//				temp_Exp.add(this.exponent[i]);
//				i++;
//			}
//		}
//			if(this.exponent[i] == argue.exponent[i]) {
//				answer.non_zero[i] += this.non_zero[i];
//			}else {
//				answer.non_zero;
//			}
//		}
//		if(argue.non_zero.length - j > 0) {
//			for(int k = i; k <  argue.non_zero.length-1; k++) {
//				temp_NonZero.add(argue.non_zero[i]);
//				temp_Exp.add(argue.exponent[i]);
//			}
//		}else if(this.non_zero.length - i > 0){
//			for(int j = i; j <  this.non_zero.length-1; j++) {
//				temp_NonZero.add(this.non_zero[i]);
//				temp_Exp.add(this.exponent[i]);
//			}
//		}
		int[] exp = new int[combined_exp.size()];
		double[] non = new double[combined_nonZero.size()];
		for(int j = 0; j < combined_exp.size(); j++) {
			exp[j] = combined_exp.get(j);
			non[j] = combined_nonZero.get(j);
		}		
		answer = new Polynomial(non, exp);
		return answer;
	}
	
	public double evaluate(double x){
		double answer = 0;
		int i = 0;
		System.out.println("x = " + x);
		System.out.print("non_zero = ");
		for(i = 0; i < non_zero.length; i++) {
			System.out.print(" " + non_zero[i] + ",");
		}
		System.out.println(" ");
		System.out.print("exponent = ");
		for(i = 0; i < exponent.length; i++) {
			System.out.print(" " + exponent[i] + ",");
		}
		System.out.println(" ");
		for(i = 0; i < non_zero.length; i++) {
			answer += non_zero[i] * Math.pow(x,exponent[i]);
		}
		return answer;
	}
	public Polynomial multiply(Polynomial para){
		//need to do a double loop
		Polynomial answer;
		ArrayList<Double> temp_NonZero = new ArrayList<Double>();
		ArrayList<Integer> temp_Exp = new ArrayList<Integer>();
		int h = 0;
		for(int i = 0; i < para.non_zero.length; i++){
			for(int j = 0; j < this.non_zero.length; j++){
				temp_NonZero.add(para.non_zero[i] * this.non_zero[j]);
				temp_Exp.add(para.exponent[i] + this.exponent[j]);
				h++;
			}
		}
		//now should just loop through and if any match add them.
		for(int i = 0; i < temp_NonZero.size(); i++){
			for(int j = i+1; j < temp_Exp.size(); j++){
				if(temp_Exp.get(i) == temp_Exp.get(j)){
					double added = temp_NonZero.get(i) + temp_NonZero.get(j);
					temp_NonZero.set(i, added);
					temp_NonZero.remove(j);
					temp_Exp.remove(j);
				}
			}
		}
		int[] exp = new int[temp_Exp.size()];
		double[] non = new double[temp_NonZero.size()];
		for(int j = 0; j < temp_Exp.size(); j++) {
			exp[j] = temp_Exp.get(j);
			non[j] = temp_NonZero.get(j);
		}		
		answer = new Polynomial(non, exp);
		return answer;
	}
	public boolean hasRoot(double root) {
		if(evaluate(root) == 0) {
			return true;
		}			
		return false;
	}
}
