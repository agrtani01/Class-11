import java.util.*; 


public class RemovePrime{
    public static void solution (ArrayList<Integer> al){
        for(int i = al.size() - 1; i >= 0; i--){
            if(isPrime(al.get(i)) == true){
                al.remove(i);
            }
        }
    }

    public static boolean isPrime(int n){
        if (n <= 1){
            return false;
        }

        for (int c = 2; c < n; c++){
            if (n % c == 0){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);

        System.out.println("Enter the size of the arraylist: ");

        int n = scn.nextInt();

        ArrayList<Integer> al = new ArrayList<>();

        System.out.println("Enter the" + n + "integers: ");

        for (int i = 0; i < n; i++){
            al.add(scn.nextInt());
        }

        solution(al);

        System.out.println("The arraylist after removing prime numbers is: " + al);


    }


}