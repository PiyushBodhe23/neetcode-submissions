class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for (String s : strs)
            sb.append(s.length()).append("#").append(s);

        return sb.toString();
    }

    public List<String> decode(String s) {
        List<String> ans = new ArrayList<>();

        for (int i = 0; i < s.length();) {
            int j = s.indexOf("#", i);
            int len = Integer.parseInt(s.substring(i, j));

            ans.add(s.substring(j + 1, j + 1 + len));
            i = j + 1 + len;
        }

        return ans;
    }
}