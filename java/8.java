int[] freq = new int[10];

        for(int i = 0; i < input2; i++){
            int n = Math.abs(input1[i]);
            String s = String.valueOf(n);
            for(char c : s.toCharArray()){
                freq[c - '0']++;
            }
        }

        int maxFreq = 0;
        int result = 0;

        for(int d = 0; d <= 9; d++){
            if(freq[d] > maxFreq){
                maxFreq = freq[d];
                result = d;
            }
            else if(freq[d] == maxFreq){
                if(d > result) result = d;
            }
        }

        return result;