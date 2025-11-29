class Solution {
  //New Approach#1
  //T(C(N)) nd S(C(N))==O(N) as it requires dynamic space alloc iteratively
    public String interpret(String command) {//interpret Method declare
        StringBuilder Output = new StringBuilder();//Output delcare
        int i = 0;//initialize indx 
        while (i < command.length()) {//iterating through command's Length
            if (command.charAt(i) == 'G') {//Checking Command's Gth Char
                Output.append('G');//Appending Output 
                i++;//Incr indx
            } else if (command.startsWith("()", i)) {//command's indx  checking 
                Output.append('o');//Appending output to oth Char
                i += 2;//incr ith 2nd Indx
            } else if (command.startsWith("(al)", i)) {//command's indx  checking 
                Output.append("al");//Appending Output to al th char
                i += 4;//incr ith 4th Indx
            }
        }
        return Output.toString();//Printing Output
    }
}
//Old Approach
    //     Set<String,String> out=new HashSet<>();        
    //     out={'G':'G','()':'o','(al)':'al'};
    //     for(int i=0;i<command.length;i++){
    //         if(out[i].isExists('G')){out[i].replace('G');}
    //         else if(out[i].isExists('()')){out[i].replace('o');}
    //         else {out[i].replace('al');}
    //     } return out; 

    // }
// }
        //     for(int j=i+1;j<command.length-1;i++){
            
        // }
 
  
