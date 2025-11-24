input1 = Math.abs(input1);
        String s = String.valueOf(input1);
        int[] freq = new int[10];
        
        for(char c : s.toCharArray()){
            freq[c - '0']++;
        }
        
        int count = 0;
        for(int i = 0; i < 10; i++){
            if(freq[i] == 1)
                count++;
        }
        
        return count;