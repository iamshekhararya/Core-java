package shekhar;

public class ps_6 {
    public static void main(String[] args) {
        //Q->1
      /*  float [] marks ={34.5f,32.5f,65.7f,67.6f};
                float sum =0;
        for (float e:marks){
            sum=sum+e;
        }
        System.out.println(sum);

        //Q->2
        float[]marks={34.0f,56.4f,35.5f,64.6f,64.7f};
        float num = 34.0f;
        boolean isInArray= false;
        for (float e:marks) {
            if (num == e) {
                isInArray = true;
                break;
            }
        }
            if (isInArray){
                System.out.println("the value is present is the array");
            }
            else{
                System.out.println("the value is not present is the array");
            }

        //Q->3
        float [] marks ={34.5f,32.5f,65.7f,67.6f};
        float sum =0;
        for (float e:marks){
            sum=sum+e;
        }
        System.out.println("The value of average marks\n"+sum/marks.length);

        //Q->4
        int [][] mat1={{1,3,4},
                {2,4,5}};
        int[][] mat2={{4,5,3},
                {4,8,9}};
        int [][] result={{0,0,0},
                {0,0,0}};
        for (int i = 0;i<mat1.length;i++){
            for (int j=0;j<mat1[i].length;j++){
                System.out.format("Setting the value for i=%d and j=%d\n",i,j);
                result[i][j] =mat1[i][j] +mat2[i][j];
            }
        }
        for (int i = 0;i<mat1[i].length;i++){
            for (int j=0;j<mat2[i].length;j++){
                System.out.print(result[i][j]+" ");
                result[i][j]=mat1[i][j]+mat2[i][j];
            }
            System.out.println(" ");
        }
        //Q->5
        int[]arr={1,2,3,4,5,6};
        int l=arr.length;
        int n = Math.floorDiv(l,2);
        int temp;
        for (int i=0;i<n;i++){
            temp=arr[i];
            arr[i]=arr[l-i-1];
            arr[l-i-1]=temp;
        }
        for (int e:arr){
            System.out.println(e+" ");
        }
        int []arr={1,2,34,56,78,88};
        int max=0;
        for (int e:arr){
            if (e>max){
                max=e;
            }
        }
        System.out.println("The Maximum element in this arr is:"+max);

        //Q->7
        int[]arr={24,56,78,2,6,1,0};
        int max = Integer.MAX_VALUE;
        for (int e:arr){
            if (e<max){
                max=e;
            }
        }
        System.out.print("The value of the minimum element in this arr is :"+max);
        */
        boolean isSorted =true;
        int[]arr={1,2100,3,455,5,34,67};
        for (int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                isSorted=false;
                break;
            }
        }
        if (isSorted){
            System.out.println("The Array is shorted:");
        }
        else {
            System.out.println("The Array is not shorted:");
        }

    }
}
