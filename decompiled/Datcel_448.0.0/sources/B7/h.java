package B7;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public abstract class h extends g implements kotlin.jvm.internal.g {

    /* renamed from: a, reason: collision with root package name */
    public final int f460a;

    public h(InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f460a = 2;
    }

    @Override // kotlin.jvm.internal.g
    public final int getArity() {
        return this.f460a;
    }

    @Override // B7.a
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        s.f13731a.getClass();
        String a2 = t.a(this);
        k.e(a2, "renderLambdaToString(...)");
        return a2;
    }
}
