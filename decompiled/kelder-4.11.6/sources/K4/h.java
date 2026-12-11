package K4;

import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.w;

/* loaded from: classes.dex */
public abstract class h extends c implements kotlin.jvm.internal.h {
    private final int arity;

    public h(int i5, I4.f fVar) {
        super(fVar);
        this.arity = i5;
    }

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    @Override // K4.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        v.f10559a.getClass();
        String a3 = w.a(this);
        l.e(a3, "renderLambdaToString(...)");
        return a3;
    }
}
