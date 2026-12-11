package W2;

import X2.J4;
import X2.L4;
import X2.M4;
import Y2.M7;
import Y2.O7;
import Y2.T7;
import android.content.Context;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;
import j2.C1467c;
import java.util.ArrayList;
import k2.C1487a;

/* loaded from: classes.dex */
public final class s extends K3.e {

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ int f3608T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(int i5) {
        super(0);
        this.f3608T = i5;
    }

    @Override // K3.e
    public final Object r(Object obj) {
        switch (this.f3608T) {
            case 0:
                K3.h c6 = K3.h.c();
                Context b2 = K3.h.c().b();
                ArrayList arrayList = new ArrayList();
                ((o) obj).getClass();
                I3.a aVar = new I3.a(13);
                C1487a c1487a = C1487a.f10481e;
                m2.q.b(b2);
                m2.o c7 = m2.q.a().c(c1487a);
                if (C1487a.f10480d.contains(new C1467c("json"))) {
                    new Lazy((Provider) new r(c7, 0));
                }
                new Lazy((Provider) new r(c7, 1));
                arrayList.add(aVar);
                return new q(c6.b(), (K3.k) c6.a(K3.k.class));
            case 1:
                K3.h c8 = K3.h.c();
                return new M4(c8.b(), (K3.k) c8.a(K3.k.class), new L4(K3.h.c().b(), (J4) obj));
            default:
                M7 m7 = (M7) obj;
                K3.h c9 = K3.h.c();
                return new T7(c9.b(), (K3.k) c9.a(K3.k.class), new O7(K3.h.c().b(), m7), m7.f4546a);
        }
    }
}
