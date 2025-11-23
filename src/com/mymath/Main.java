/**
 * Java program to demonstrate cbrt() method.
 */

package com.mymath;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating variable integer type
        byte byte_value = 8;

        // Getting cubic rute from byte value and printing result to console
        System.out.println(Math.cbrt(byte_value)); // Output: 2.0

        // Creating variable short type
        short short_value = 125;

        // Getting cubic rute from short value and printing result to console
        System.out.println(Math.cbrt(short_value)); // Output: 5.0

        // Creating variable integer type
        int int_value = 27;

        // Getting cubic rute from integer value and printing result to console
        System.out.println(Math.cbrt(int_value)); // Output: 3.0

        // Creating variable double type
        double double_value = 64;

        // Getting cubic rute from double value and printing result to console
        System.out.println(Math.cbrt(double_value)); // Output: 4.0

        // Creating variable short type
        long long_value = 64L;

        // Getting cubic rute from long value and printing result to console
        System.out.println(Math.cbrt(long_value)); // Output: 4.0

        // Creating variable short type
        float float_value = 64F;

        // Getting cubic rute from float value and printing result to console
        System.out.println(Math.cbrt(float_value)); // Output: 4.0

    }
}