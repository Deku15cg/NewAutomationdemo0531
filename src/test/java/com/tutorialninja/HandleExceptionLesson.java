package com.tutorialninja;

public class HandleExceptionLesson {

    public static void main(String[] args) {
int num[]={120,80,24,10};
int deno[]={12,4,0,5};
for(int i=0;i<num.length;i++){
    System.out.println(divide(num[i], deno[i]));
}

}


public static int divide(int a,int b){
        try{return a/b;

}catch (ArithmeticException e){
            System.out.println(e);
            return -1;
        }
    }
}
