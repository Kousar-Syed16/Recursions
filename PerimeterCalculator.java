package com.codegnan.recursion;

public class PerimeterCalculator {
	public static void rectanglePerimeter(double length, double width) {
		double perimeter = 2 * (length + width);
		System.out.println("Perimeter of Rectangle: "+perimeter);
	}
	public double squarePerimeter(double side) {
		double result = 4 * side;
		return result;
	}
	public static void circlePerimeter() {
		double radius = 4;
		double result = 2 * 3.146 * radius;
		System.out.println("Perimeter of Circle: "+result);
	}
	public double trianglePerimeter(double a, double b, double c) {
		double result = a + b + c;
		return result;
	}
	public static double parallelogramPerimeter() {
		double base = 2;
		double side = 4;
		double result = 2 * (base + side);
		return result;
	}
	public static void main(String[] args) {
		rectanglePerimeter(4, 2);
		PerimeterCalculator pc = new PerimeterCalculator();
		System.out.println("Perimeter of Square: "+pc.squarePerimeter(3));
		pc.circlePerimeter();
		System.out.println("Perimeter of Triangle: "+pc.trianglePerimeter(4, 5, 7));
		System.out.println("Perimeter of Parallelogram: "+pc.parallelogramPerimeter());
	}

}
