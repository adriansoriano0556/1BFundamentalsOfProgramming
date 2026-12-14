import java.util.Arrays;// inimport natin ang array

public class ArraySeats {//class name ito
    public static void main(String[] args){//ito naman ang main method
        String [][]seats = {//nag initialize ako ng 2d with 2 rows and 3 column
            {"Alice","Bob","Charlie"},//unang row
            {"David","Emma","Frank"},//pangalawang row
        };
        System.out.println("Person in second row third column:" + seats[1][2]);//prinint natin si Frank gamit ito
        seats[0][1] = "Vacant";//pinalitan natin si Bob ng Vacant
        System.out.println("Updated seating arrangement:" + Arrays.deepToString(seats) );//prinint natin ang updated na seating arrangement
    }
}