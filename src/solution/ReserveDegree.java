package solution;

public class ReserveDegree {

    public int reserveDegree(String s) {
        // find sum of char
        // find char value = index * reserve position
        // find reserve position 27 - position ( a = 1 => po = 27 - 1)
        // java we have char - 'a' return its position with base 0 + 1

        int sum = 0;
        char[] charArr = s.toCharArray();

        for(int i = 0; i < charArr.length; i++) {
            int position = charArr[i] - 'a' + 1;
            System.out.println(position);
            int reserveP = 27 - position;
            sum += (i * reserveP);
        }

        return sum;
    }

}
