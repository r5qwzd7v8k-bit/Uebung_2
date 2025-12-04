package h3;


public class h3_main {
public static void main(String[] args) {

int i = 210; 
int k = -10; 


boolean ausdruck1 = (i > k);
boolean ausdruck2 = (i > 200);
boolean ausdruck3 = (k > 100);




if (ausdruck1 && !ausdruck2 && !ausdruck3) {
k = 1;
}

else if (ausdruck1 && ausdruck2 && !ausdruck3) {
k = 2;
}
 
else if (ausdruck1 && ausdruck2 && ausdruck3) {
k = 3;
}

else if (!ausdruck1 && !ausdruck2 && !ausdruck3) {
k = 4;
}

else {

k = -10;
}

System.out.println("i: " + i + ", j: " + k);
System.out.println("Ausdruck 1 (i > j): " + ausdruck1);
System.out.println("Ausdruck 2 (i > 200): " + ausdruck2);
System.out.println("Ausdruck 3 (j > 100): " + ausdruck3);
System.out.println("Der Wert von k nach dem Programm ist: " + k);
}
}