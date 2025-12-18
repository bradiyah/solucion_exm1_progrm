public class Main {
    public static void main(String[] args) {
        System.out.println("Buena suerte!");
    }


    public static double getPrice(int num, int age){
        int base = num*60;
        if(age >= 50){
            return base*0.60;
        }else if(age >= 35){
            return base*0.80;
        }
        return base;
    }

    public static int getTotalMul(int[] array){
        int mul = 1;
        for (int i = 0; i < array.length; i++) {
            mul *= array[i];
        }
        return mul;
    }

    public static int[] getEvenArray(int[] array){
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if(array[i] % 2 == 0){
                count++;
            }
        }
        int[] evenArray = new int[count];
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            if(array[i] % 2 == 0){
                evenArray[index] = array[i];
                index++;
            }
        }
        return evenArray;
    }

    public static int[] mergeArrays(int[] array1, int[] array2){
        int[] merged = new int[array1.length + array2.length];
        for (int i = 0; i < array1.length; i++) {
            merged[i] = array1[i];
        }
        for (int i = 0; i < array2.length; i++) {
            merged[array1.length + i] = array2[i];
        }
        return merged;
    }

    public static boolean isPrimeMatrix(int[][] matrix){
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                for (int k = 2; k < matrix[i][j]; k++) {
                    if(matrix[i][j] % k == 0){
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static int getMaxInvertedDiagonal(int[][] matrix){
        int maxNum =  matrix[0][matrix.length - 1];
        for (int i = 0; i < matrix.length; i++) {
            if(matrix[i][matrix.length - 1 - i] > maxNum){
                maxNum = matrix[i][matrix.length - 1 - i];
            }
        }
        return maxNum;
    }

}