class Solution {
    public int largestInteger(int num) {
        PriorityQueue<Integer> even = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> odd = new PriorityQueue<>(Collections.reverseOrder());

        String s = Integer.toString(num);
        //"1234"
        for(char c : s.toCharArray()){
           // c = '1'
           // val = '1' - '0' = 1
            int val = c - '0';
            if(val % 2 == 0){
                even.add(val);
            } else {
                odd.add(val);
            }
        }
        //<2,4> <1,3>
        //"1234"
        //<3,4,1,2>

        StringBuilder sb = new StringBuilder();

        for(char c : s.toCharArray()){
           // c = '1'
           // val = '1' - '0' = 1
            int val = c - '0';
            if(val % 2 == 0){
                sb.append(even.poll());
            } else {
                sb.append(odd.poll());
            }
        }
        return Integer.parseInt(sb.toString());

    }
}