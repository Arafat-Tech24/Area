
package itspecialist.computing;

import java.util.Scanner;

public class Computing {

    public static void main(String[] args){
        System.out.println("The area of a rectanagle ");
        System.out.println("Enter the length : ");
        Scanner input = new Scanner(System.in);
        int length  = input.nextInt();
        
        System.out.println("Enter the length : ");
        int width  = input.nextInt();
        
        int area = length * width ;
        
        System.out.println("the area is " + area +" cm " + "that is the answers ");
    }
}
