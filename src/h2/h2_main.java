package h2;


public class h2_main {
public static void main(String[] args) {

int i = 42;
int j = 17;
int k = 99;
int min;
int max;


min = i;
if (j < min) {
min = j;
}
if (k < min) {
min = k;
}


max = i;
if (j > max) {
max = j;
}
if (k > max) {
max = k;
}




System.out.println("i: " + i + ", j: " + j + ", k: " + k);
System.out.println("Minimum (min): " + min);
System.out.println("Maximum (max): " + max);
}
}