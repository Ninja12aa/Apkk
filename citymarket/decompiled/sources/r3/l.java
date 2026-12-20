package r3;

import e3.g0;
import g3.q;
import g3.v;

/* loaded from: classes.dex */
public class l extends a {

    /* renamed from: b, reason: collision with root package name */
    private final q.a f33410b;

    public l(g0 g0Var) {
        this.f33410b = v.a(g0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // r3.a
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void x(t3.a aVar, String str, short s10) {
        aVar.F0(str);
    }

    @Override // r3.a
    public q.a s() {
        return this.f33410b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // r3.a
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public String o(t3.a aVar, int i10, short s10) {
        return aVar.getString(i10);
    }

    public l(q.a aVar) {
        this.f33410b = aVar;
    }
}
