package kotlin.jvm.internal;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class m implements h, Serializable {
    private final int arity;

    public m(int i5) {
        this.arity = i5;
    }

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        v.f10559a.getClass();
        String a3 = w.a(this);
        l.e(a3, "renderLambdaToString(...)");
        return a3;
    }
}
