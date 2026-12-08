// Illustrate the Operator precedence.
// a. 10 + 20 * 30 
// b. 100 / 10 * 100 
// c. 5 * 4 / 4 % 3 
// d. 100 + 200 / 10 – 3 * 10

class A31{
    public static void main(String arg[]){
        int a=10+20*30;
        System.out.println(+a);

        int b=100/10*100;
        System.out.println(+b);

        int c=5*4/4%3;
        System.out.println(+c);

       int d=100+200/10-3*10;
       System.out.println(+d);

    }
}