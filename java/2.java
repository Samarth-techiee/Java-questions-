int count = 0, num = 1, i;
        
        while (count < input1) {
            num++;
            boolean isPrime = true;
            
            for (i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            
            if (isPrime)
                count++;
        }
        
        return num;