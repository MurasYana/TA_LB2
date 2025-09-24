package lb2;

import java.util.Arrays;

public class Handler {

	public static void main(String[] args) {
		int[] array = {5,-1, 12, 9, 6, 1, -4, 8, 2};   
		int find = 8;                           //починаєсо рахувати з індекса 0
		//лінійний пошук
		for(int i = 0; i < array.length; i++) {
			if(array[i] == 8) {
				System.out.println("Значення " + find + " знайдено за індексом " + i);
			}
		}
		
		//бінарний пошук
		Arrays.sort(array);
		System.out.println("Посортований масив у порядку зростання: " + Arrays.toString(array));
		
		int left = 0;
        int right = array.length - 1;
        while (left <= right) {
            int average = (left + right) / 2;
            if (array[average] == find) {
                 System.out.println("Елемент " + find + " знайдено на позиції (індекс): " + average);
                break;
            } else {
            	if (array[average] < find) {
            		left = average + 1; // шукати справа
                } else {
                    right = average - 1; // шукати зліва
                }
            }	
        }  
        
        //Сортування бульбашкою у порядку спадання
        int[] array2 = {-1, -4, 6, 5, 2, 8, 14, 3, -2};
        for (int i = 0; i < array2.length - 1; i++) {        
            for (int j = 0; j < array2.length - 1; j++) {
                if (array2[j] < array2[j + 1]) {                 // міняємо місцями для спадання
                    int tmp = array2[j];
                    array2[j] = array2[j + 1];
                    array2[j + 1] = tmp;
                }
            }
        }
        System.out.println("Сортування бульбашкою: " + Arrays.toString(array2));
        
        //Сортування вибором
        int[] array3 = {-1, -4, 6, 5, 2, 8, 14, 3, -2};
        for (int i = 0; i < array3.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < array3.length; j++) {
                if (array3[j] > array3[maxIndex]) {
                    maxIndex = j;
                }
            }
            int temp = array3[i];
            array3[i] = array3[maxIndex];
            array3[maxIndex] = temp;
        }
        System.out.println("Сортування вибором: " + Arrays.toString(array3));
        
        
        
    }

		
	

}
