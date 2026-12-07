class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st = new Stack<>();
        int length = temperatures.length;
        int[] result = new int[length];
        for(int i=length-1; i>=0; i--){
            int value = temperatures[i];
            while(!st.isEmpty() && temperatures[st.peek()] <= value){
                st.pop();
            }
            if(st.isEmpty()){
                result[i] = 0;
                st.push(i);
            } else{
                result[i] = st.peek() - i;
                st.push(i);
            }
        }
        return result;        
    }
}
