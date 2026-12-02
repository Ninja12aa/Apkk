package x5;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class o0 extends r {
    public abstract o0 v0();

    /* JADX INFO: Access modifiers changed from: protected */
    public final String w0() {
        o0 o0Var;
        o0 c7 = b0.c();
        if (this == c7) {
            return "Dispatchers.Main";
        }
        try {
            o0Var = c7.v0();
        } catch (UnsupportedOperationException unused) {
            o0Var = null;
        }
        if (this != o0Var) {
            return null;
        }
        return "Dispatchers.Main.immediate";
    }
}
