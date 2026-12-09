class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        for(int i = 0; i < operations.length;i++){
            String op = operations[i];
            if(op.equals("C")){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }
            else if(op.equals("D")){
                if(!stack.isEmpty()){
                    stack.push(stack.peek() * 2);
                }
            }
            else if(op.equals("+")){
                if(stack.size() >= 2){
                    int num1 = stack.pop();
                    int num2 = stack.pop();
                    stack.push(num2);
                    stack.push(num1);
                    stack.push(num1 + num2);
                }
            }
            else{
                int num = Integer.parseInt(op);
                stack.push(num);
            }
        }
        int sum = 0;
        while(!stack.isEmpty()){
            sum += stack.pop();
        }
        return sum;
    }
}