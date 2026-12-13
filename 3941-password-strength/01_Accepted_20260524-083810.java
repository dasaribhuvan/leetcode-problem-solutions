class Solution {
    public int passwordStrength(String password) {
        int sum=0;
        Set<Character> seen=new HashSet<>();
        for (char pass:password.toCharArray()) {
            if (seen.contains(pass)) {
                continue;
            }
            seen.add(pass);
        
            if (Character.isUpperCase(pass)) {
                sum+=2;
            }
            else if (Character.isLowerCase(pass)){
                sum+=1;
            }
            else if (Character.isDigit(pass)) {
                sum+=3;
            }
            else if(pass == '!' || pass == '@' || pass == '#' || pass == '$') {
                sum+=5;
            }
        }
        return sum;
    }
}