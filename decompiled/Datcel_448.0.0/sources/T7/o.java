package T7;

import c0.C0468N;
import c0.C0478Y;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class o implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6593a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6594b;

    public /* synthetic */ o(Object obj, int i9) {
        this.f6593a = i9;
        this.f6594b = obj;
    }

    @Override // T7.e
    public final Object a(Object obj, InterfaceC1572f interfaceC1572f) {
        Object e9;
        switch (this.f6593a) {
            case 0:
                ((kotlin.jvm.internal.r) this.f6594b).f13730a = obj;
                throw new U7.a(this);
            case 1:
                ((O6.r) this.f6594b).accept(obj);
                return C1502k.f17666a;
            default:
                C0468N c0468n = (C0468N) this.f6594b;
                boolean z8 = c0468n.f9551u.t() instanceof C0478Y;
                C1502k c1502k = C1502k.f17666a;
                return (z8 || (e9 = C0468N.e(c0468n, true, interfaceC1572f)) != A7.a.f168a) ? c1502k : e9;
        }
    }
}
