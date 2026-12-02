package N2;

import B0.AbstractC0050m;
import O2.C0372v8;
import O2.C0392x8;
import O2.C8;
import P2.K4;
import P2.M4;
import P2.N4;
import android.content.Context;
import java.util.ArrayList;
import p4.C1546a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r extends AbstractC0050m {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2241b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i6) {
        super(5);
        this.f2241b = i6;
    }

    @Override // B0.AbstractC0050m
    public final Object a(Object obj) {
        switch (this.f2241b) {
            case 0:
                o4.f c6 = o4.f.c();
                Context b6 = o4.f.c().b();
                ArrayList arrayList = new ArrayList();
                ((o) obj).getClass();
                C1546a c1546a = new C1546a(6);
                Z1.a aVar = Z1.a.f5322e;
                b2.q.b(b6);
                b2.q.a().c(aVar);
                Z1.a.f5321d.contains(new Y1.c("json"));
                arrayList.add(c1546a);
                return new q(c6.b(), (o4.i) c6.a(o4.i.class));
            case 1:
                C0372v8 c0372v8 = (C0372v8) obj;
                o4.f c7 = o4.f.c();
                return new C8(c7.b(), (o4.i) c7.a(o4.i.class), new C0392x8(o4.f.c().b(), c0372v8), c0372v8.f3102a);
            default:
                o4.f c8 = o4.f.c();
                return new N4(c8.b(), (o4.i) c8.a(o4.i.class), new M4(o4.f.c().b(), (K4) obj));
        }
    }
}
