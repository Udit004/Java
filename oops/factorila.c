#include<stdio.h>


int fact(int num){
    int factorial;
    if(num == 0 || num == 1) {
        return 1;
    } else {
        return num*fact(num-1);
    }
}



int main(){
    int factorial;
    int num;
    printf("enter you number: ");
    scanf("%d", &num);

    factorial = fact(num);

    printf("factorial of %d is %d ", num, factorial);

    return 0;
}