
    class array{
    public static void main(String args[]){
        int arr[][]= new int[4][3];
        arr[0][0]=1;
        arr[0][1]=5;
        arr[0][2]=9;
        arr[1][0]=2;
        arr[1][1]=6;
        arr[1][2]=10;
        arr[2][0]=4;
        arr[2][1]=8;
        arr[2][2]=12;
        arr[3][0]=13;
        arr[3][1]=14;
        arr[3][2]=15;
        int sume=0;
        int sumo=0;
        for(int i=0;i<4;i++){
            for(int j=0;j<3;j++){
              System.out.println(arr[i][j]);
            }
        
        }
        for(int i=0;i<4;i++){
            for(int j=0;j<3;j++){
             if(arr[i][j]%2==0){
              
                sume=sume+arr[i][j];
             }
             }
            }
               System.out.println("the sum of even number is:"); 
                 System.out.println(sume);
         for(int i=0;i<4;i++){
            for(int j=0;j<3;j++){
                if(arr[i][j]%2!=0){
                    sumo=sumo+arr[i][j];
                }
            }
         }
          System.out.println("the sum of odd number is:"); 
                 System.out.println(sumo);
}
    }