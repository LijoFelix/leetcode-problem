class Solution {
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);
    }
}

        /*Don't you understant the above optimization solution? then check the below brute force solution
        ( the logic behind the sqrt(n))*/
        
        //Brute force solution

        /*
        class Solution {
            public int bulbSwitch(int n) {
                int cnt = 0;
                for(int i = 1; i <= n; i++) {
                    cnt += div(i);
                }
                return cnt;
            }
            public static int div(int n) {
                int count = 0;

                for(int i = 1; i * i <= n; i++) {
                    if(n % i == 0) {
                        if(i == n / i) {
                            count++; // perfect square case
                        } else {
                            count += 2; // pair (i, n/i)
                        }
                    }
                }

                
                if((count & 1) == 1) return 1;
                else return 0;
            
            }
        }*/

        