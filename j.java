// leet code 1910 small problem of while loop
class j {

    public static void main(String args[]) {
        String s = "yjyjqnaxlbqnaxlbfss";
        String part = "yjqnaxlb";
        // String sp = removeOccurrences(s,part);
        String main;
        StringBuilder sb = new StringBuilder();
        
        int z = 0;
        sb.append(s);
        
        while(z<=sb.length()-1){
            int k = 0;
            int i = 0;
            int a = 0;
            
            while(i<part.length()){
                
                if(sb.charAt(k) == part.charAt(i)){
                    a = k;
                    k++;
                    i++;
                    
                }
                else{
                    k = a;
                    k++;
                    i=0;
                }
            }
        sb.delete(k-part.length(), k);
        z++;
        System.out.println(sb);
        }
            }
            
            // static String removeOccurrences(String s, String part) {
    //     String main;
    //     StringBuilder sb = new StringBuilder();
        
    //     int z = 0;
    //     sb.append(s);
        
    //     while(z<sb.length()){
    //         int k = 0;
    //         int i = 0;
    //         int a = 0;
            
    //         while(i<part.length()){
                
    //             if(sb.charAt(k) == part.charAt(i)){
    //                 a = k;
    //                 k++;
    //                 i++;
                    
    //             }
    //             else{
    //                 k = a;
    //                 k++;
    //                 i=0;
    //             }
    //         }
    //     sb.delete(k-part.length(), k);
    //     z++;
        
    //     }
    //     main = sb.toString();
    //     return main;
    // }
}
