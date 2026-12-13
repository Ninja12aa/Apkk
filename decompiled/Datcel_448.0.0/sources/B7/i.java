package B7;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public abstract class i extends c implements kotlin.jvm.internal.g {
    private final int arity;

    public i(int i9, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.arity = i9;
    }

    @Override // kotlin.jvm.internal.g
    public int getArity() {
        return this.arity;
    }

    @Override // B7.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        s.f13731a.getClass();
        String a2 = t.a(this);
        k.e(a2, "renderLambdaToString(...)");
        return a2;
    }
}
