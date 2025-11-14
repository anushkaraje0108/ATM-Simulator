import java.util.*;

public class practice {
  public static int Min(int[]arr){
      int ans=arr[0];
      for(int i=1;i<arr.length;i++){
        if(arr[i]<ans){
          ans=arr[i];
        }
      }
      return ans;
  }
  public static void main(String[]args){
      int[]arr={18,12,7,3,14,2};
      System.out.println(Min(arr));
  }
}