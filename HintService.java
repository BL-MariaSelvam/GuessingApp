class HintService{
    public static String generateHint(int target,int hintCount){
        if(hintCount==1){
            return (target%2==0)?"HINT: Number is EVEN" :"Number is ODD";
        }else if(hintCount==2){
            return (target>50)?"HINT: Number is greater than 50" :"Number is 50 or less";
        }
    return "No more Hints available";
    }
}
  