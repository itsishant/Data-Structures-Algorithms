public class validparenthesis {
    public static void main(String[] args ){
        int cnt = 0;
        StringBuilder ans = new StringBuilder();
        String s = "(())())";
        for ( int i =0; i<s.length(); i++) {
            if ( s.charAt(i) == '(') {
                if (cnt > 0) {
                    ans.append(s.charAt(i));
                }
                cnt++;
            } else {
                cnt --;

                if (cnt > 0) {
                    ans.append(s.charAt(i));
                }
            }
        }
        return ans.toString();
    }
}