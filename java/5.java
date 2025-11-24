boolean negative = input1 < 0;
        input1 = Math.abs(input1);
        
        while (input1 > 9) {
            int sum = 0;
            while (input1 > 0) {
                sum += input1 % 10;
                input1 /= 10;
            }
            input1 = sum;
        }
        
        return negative ? -input1 : input1;