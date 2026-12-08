import java.io.*;

class sorting{
public static void main(String[] args){

int []num={50,10,30,40,20};


for(int i=0;i<num.length;i++){

for(int j=i+1;j<num.length;j++){

  if (num[i]>num[j]){

   int temp=num[i];
   num[i]=num[j];
   num[j]=temp;

}
}
}
  System.out.println("asending order:");

  for(int i=0; i<num.length; i++){
  
  System.out.println(num[i]);
}
}
}