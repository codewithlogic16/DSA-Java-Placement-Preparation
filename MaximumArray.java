public class MaximumArray{
      public static void main(String[] args) {
          int[]array = {2,4,7,8,9,10};
          int max=0;
          for(int i=0;i<array.length;i++){
           if(array[i]>max){
            max=array[i];
           }
          }
          System.out.println(max);
      }
}