package MethodReferences;

public class Marks {
    int p,c,m;

    public Marks(int p, int c, int m) {
        this.p = p;
        this.c = c;
        this.m = m;
    }

    public int totalMarks(){
        return this.p+this.c+this.m;
    }
}
