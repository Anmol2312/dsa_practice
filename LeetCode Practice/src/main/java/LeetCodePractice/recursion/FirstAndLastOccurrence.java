package LeetCodePractice.recursion;

public class FirstAndLastOccurrence {

    // Making these static variables so that they are not newly created with each recursive call in stack
    public static int first = -1;
    public static int last = -1;
    public static void firstAndLast(String input, char c, int idx) {
        if(idx == input.length()-1) {
            System.out.println("first: " + first);
            System.out.println("last: "+ last);
            return;
        }

        char ele = input.charAt(idx);
        if(ele == c) {
            if(first == -1) {
                first = idx;
            } else {
                last = idx;
            }
        }
        firstAndLast(input, c, idx+1);
    }

    public static void main(String[] args) {
        String s = "qaahai";
//        firstAndLast(s, 'a');
        firstAndLast(s, 'a', 0);

    }
}


//    public static void firstAndLast(String input, char c) {
//        int first = -1;
//        int last = -1;
//        boolean firstFound = false;
//        for(int i=0; i<input.length(); i++) {
//            if(input.charAt(i) == c) {
//                if(!firstFound) {
//                first = i;
//                firstFound = true;
//                } else {
//                    last = Math.max(last, i);
//                }
//            }
//        }
//        System.out.println("first: "+ first+ " second: "+ last);
//    }

//    public static void firstAndLast(String input, char c) {
//        int first = -1;
//        int last = -1;
//        for(int i=0; i<input.length(); i++) {
//            if(input.charAt(i) == c) {
//                if(first == -1) {
//                first = i;
//                } else {
//                    last = i;
//                }
//            }
//        }
//        System.out.println("first: "+ first+ " last: "+ last);
//    }