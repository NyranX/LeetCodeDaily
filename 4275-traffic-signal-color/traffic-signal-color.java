class Solution {
    private String zero(int time){
        if(time==0){
            return "Green";
        }
        return "Invalid";
    }
     private String thirdy(int time){
        if(time==30){
            return "Orange";
        }
        return "Invalid";
    }
     private String ninty(int time){
        if(time>30 && time<=90){
            return "Red";
        }
        return "Invalid";
    }

    public String trafficSignal(int timer) {
        String res= zero(timer);
        if(!res.equals("Invalid")) return res;

        res=thirdy(timer);
        if(!res.equals("Invalid")) return res;

        return ninty(timer);
    }
}