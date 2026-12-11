class Pattern {
    public static void main(String[] args) {
        for(int i=1;i<6;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        

        
        for(int a=5;a>0;a--){
            for(int b=a;b>0;b--){
                System.out.print(b);
            }
            System.out.println();
        }


        for(int p=1;p<=5;p++){
            for(int q=1;q<=5-p;q++){
                System.out.print(" ");
            }
            for(int r=1;r<=2*p-1;r++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int x=1;x<=5;x++){
            for(int y=1;y<=5-x;y++){
                System.out.print(" ");
            }
            for(int z=1;z<=2*x-1;z++){
                System.out.print("*");
            }
            System.out.println();
        }
        
        for(int e=4;e>0;e--){
            for(int h=1;h<=5-e;h++){
                System.out.print(" ");
            }
            for(int u=1;u<=2*e-1;u++){
                System.out.print("*");
            }
            System.out.println();
        }


        for(int i=1;i<=4;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*(4-i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        

        for(int i=3;i>0;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*(4-i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
              
}
}

