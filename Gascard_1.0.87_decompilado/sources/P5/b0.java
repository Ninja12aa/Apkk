package P5;

import O2.J7;
import P2.AbstractC0468h;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import x5.AbstractC1901a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b0 extends h0 {

    /* renamed from: Q, reason: collision with root package name */
    public final v5.e f3783Q;

    /* JADX WARN: Multi-variable type inference failed */
    public b0(v5.j jVar, Function2 function2) {
        super(jVar, false);
        this.f3783Q = ((AbstractC1901a) function2).e(this, this);
    }

    @Override // P5.a0
    public final void N() {
        try {
            U5.b.h(C1686n.f12852a, AbstractC0468h.a(this.f3783Q));
        } catch (Throwable th) {
            th = th;
            if (th instanceof B) {
                th = ((B) th).f3748H;
            }
            resumeWith(J7.a(th));
            throw th;
        }
    }
}
