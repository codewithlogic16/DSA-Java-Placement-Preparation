public class StudentMarks{
      public static void main(String[] args) {
          int[] marks ={100,98,85,20,56,78,54,30,22};
          for(int i=0;i<marks.length;i++){
            if(marks[i]<35)
            System.out.println(i+" ");

          }
      }
}