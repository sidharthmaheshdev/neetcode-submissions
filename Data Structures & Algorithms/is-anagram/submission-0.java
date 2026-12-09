class Solution {
    public boolean isAnagram(String s, String t) {

        char[] sarray = s.toCharArray();
        char[] tarray = t.toCharArray();

        Arrays.sort(sarray);
        Arrays.sort(tarray);

        if(Arrays.equals(sarray, tarray)){
            return true;
        }else{
            return false;
        }

    }
}
