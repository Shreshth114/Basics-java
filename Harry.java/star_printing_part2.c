//Print
    //      *
    //     ***
    //    *****
    //   *******
    //  *********

#include<stdio.h>
int main(){

int n;
printf("Enter till which line u want to print\n");
scanf("%d",&n);

for(int i=1;i<=n;i++){

    for(int x=i;x<=(2*n)-1;x++){    //remember to initialise x=i and not x=1 
                                   //so that value of x changes as the loop runs!
    printf(" ");         //for spaces
    }

    for(int y =1; y<=(2*i)-1; y++){
        printf("*"); 
    }
    printf("\n");
}
    return 0;
}
