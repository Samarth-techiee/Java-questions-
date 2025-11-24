int seqCount = 0;
        int maxLen = 0;

        int i = 0;
        while(i < input2 - 1){
            if(input1[i] > input1[i+1]){
                seqCount++;
                int len = 1;

                while(i < input2 - 1 && input1[i] > input1[i+1]){
                    len++;
                    i++;
                }

                if(len > maxLen)
                    maxLen = len;
            } else {
                i++;
            }
        }

        return new Result(seqCount, maxLen);