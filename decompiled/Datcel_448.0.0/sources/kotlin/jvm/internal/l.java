package kotlin.jvm.internal;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class l implements g, Serializable {
    private final int arity;

    public l(int i9) {
        this.arity = i9;
    }

    @Override // kotlin.jvm.internal.g
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        s.f13731a.getClass();
        String a2 = t.a(this);
        k.e(a2, "renderLambdaToString(...)");
        return a2;
    }
}
