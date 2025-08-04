package com.codegnan.recursion;

public class AreaCalculator {
	//static without return with parameter.
	public static void rectangleArea(double length, double width) {
		double area = length * width;
		System.out.println("Area of Rectangle: "+area);
	}
	public double circleArea() {
		double radius = 10;
		double area = 3.146 * radius * radius;
		return area;
	}
	public static void squareArea(double side) {
		double area = side * side;
		System.out.println("Area of Square is: "+area);
	}
	public static double triangleArea(double height, double base) {
		double area = 0.5 * base * height;
		return area;
	}
	public static void main(String[] args) {
		rectangleArea(5,10);
		AreaCalculator ac = new AreaCalculator();
		System.out.println("Area of Circle: "+ac.circleArea());
		ac.squareArea(4);
		System.out.println("Area of Triangle: "+AreaCalculator.triangleArea(10, 5));
	}

}
