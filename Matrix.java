import java.util.Scanner;
public class Matrix {

    public int SIZE_X = 3;
    public int SIZE_Y = 2;
    public int SIZE_Z = 1;

    public void set(int value, int indexX, int indexY, int indexZ, int[] oneDArray) {
        int index = indexX * SIZE_Y * SIZE_Z + indexY * SIZE_Z + indexZ;
        oneDArray[index] = value;
    }

    public int get(int indexX, int indexY, int indexZ, int[] oneDArray) {
        int index = indexX * SIZE_Y * SIZE_Z + indexY * SIZE_Z + indexZ;
        return oneDArray[index];
    }

    public void main(String[] args) {
        int[] oneDArray = new int[SIZE_X * SIZE_Y * SIZE_Z];
        Scanner sc=new Scanner(System.in);
        for (int i=0;i<SIZE_X * SIZE_Y * SIZE_Z;i++)
        {
            System.out.print("Enter value :");
            oneDArray[i]=sc.nextInt();
        }
        for (int i=0;i<SIZE_X * SIZE_Y * SIZE_Z;i++)
        {
            System.out.print(oneDArray[i]+"\t");
        }
    }
}
