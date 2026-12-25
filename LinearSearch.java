public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {2, 8, 7, 6, 9, 14, 20};
        int x = 8;
        boolean flag = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                flag = true;
                break;
            }
        }

        if (flag==false) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found");
        }
    }
}
