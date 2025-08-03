package MethodReferences;

public class SimpleInterest {
    int p,r,t;

    SimpleInterest(int p,int r,int t){
        this.p=p;
        this.r=r;
        this.t=t;
    }

    public int siCalc(){
        return (this.p*this.r*this.t)/100;
    }


}
