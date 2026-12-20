package ia;

/* loaded from: classes3.dex */
public abstract class t1 extends d0 {
    public abstract t1 v();

    protected final String w() {
        t1 t1Var;
        t1 c10 = t0.c();
        if (this == c10) {
            return "Dispatchers.Main";
        }
        try {
            t1Var = c10.v();
        } catch (UnsupportedOperationException unused) {
            t1Var = null;
        }
        if (this == t1Var) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
