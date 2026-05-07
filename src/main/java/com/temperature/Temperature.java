package com.temperature;

class Temperature {
	    public double celsiusToFahrenheit(double celsius) {
	        return (celsius * 9/5) + 32;
	    }
	    public double fahrenheitToCelsius(double fahrenheit) {
	        return (fahrenheit - 32) * 5/9;
	    }
	    public static void main(String[] args) {
	        Temperature t = new Temperature();
	        System.out.println("25 C to F = " +
	                t.celsiusToFahrenheit(25));
	        System.out.println("77 F to C = " +
	                t.fahrenheitToCelsius(77));
	    }
	
}
