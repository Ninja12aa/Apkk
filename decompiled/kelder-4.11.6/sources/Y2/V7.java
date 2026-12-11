package Y2;

import android.content.Context;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;
import j2.C1465a;
import j2.C1467c;
import j2.EnumC1468d;
import j2.InterfaceC1470f;
import k2.C1487a;

/* loaded from: classes.dex */
public final class V7 implements N7 {

    /* renamed from: a, reason: collision with root package name */
    public final Lazy f4611a;

    /* renamed from: b, reason: collision with root package name */
    public final M7 f4612b;

    public V7(Context context, M7 m7) {
        this.f4612b = m7;
        C1487a c1487a = C1487a.f10481e;
        m2.q.b(context);
        m2.o c6 = m2.q.a().c(c1487a);
        if (C1487a.f10480d.contains(new C1467c("json"))) {
            new Lazy((Provider) new W2.r(c6, 4));
        }
        this.f4611a = new Lazy((Provider) new W2.r(c6, 5));
    }

    @Override // Y2.N7
    public final void a(B4.a aVar) {
        this.f4612b.getClass();
        ((m2.p) ((InterfaceC1470f) this.f4611a.get())).a(aVar.f388b != 0 ? new C1465a(aVar.n(), EnumC1468d.f10266S, null) : new C1465a(aVar.n(), EnumC1468d.f10267T, null), new com.google.firebase.c(14));
    }
}
