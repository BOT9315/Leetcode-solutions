class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        //count students whoo prefer 0 and 1
        int count0=0;
        int count1=0;

        for(int student : students){
            if(student == 0 ){
                count0++;
            }else{
                count1++;
            }
        }
        //now cheack sandwich one by one
        for(int sandwich : sandwiches){

            if(sandwich==0){
                //nobody wants sanwhich 0
                if(count0==0){
                    return count1;
                }
            count0--; //one students take sandwich 0

        }else{

            if(count1 == 0){
                return count0;
            }

            count1--;//one student takes sandwich 1
        }
    }
        //all stdennts got thier sanwhich
        return 0;
    }
}


