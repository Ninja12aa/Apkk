package O2;

import android.content.Context;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E8 implements InterfaceC0382w8 {

    /* renamed from: a, reason: collision with root package name */
    public final w3.m f2378a;

    /* renamed from: b, reason: collision with root package name */
    public final w3.m f2379b;

    /* renamed from: c, reason: collision with root package name */
    public final C0372v8 f2380c;

    public E8(Context context, C0372v8 c0372v8) {
        this.f2380c = c0372v8;
        Z1.a aVar = Z1.a.f5322e;
        b2.q.b(context);
        b2.o c6 = b2.q.a().c(aVar);
        if (Z1.a.f5321d.contains(new Y1.c("json"))) {
            this.f2378a = new w3.m(new D8(c6, 0));
        }
        this.f2379b = new w3.m(new D8(c6, 1));
    }

    @Override // O2.InterfaceC0382w8
    public final void a(M4.j jVar) {
        Y1.a aVar;
        Y1.a aVar2;
        C0372v8 c0372v8 = this.f2380c;
        int i6 = c0372v8.f3103b;
        int i7 = c0372v8.f3103b;
        if (i6 == 0) {
            w3.m mVar = this.f2378a;
            if (mVar != null) {
                b2.p pVar = (b2.p) mVar.get();
                if (jVar.f2151a != 0) {
                    aVar2 = new Y1.a(jVar.i(i7), Y1.d.DEFAULT, null);
                } else {
                    aVar2 = new Y1.a(jVar.i(i7), Y1.d.VERY_LOW, null);
                }
                pVar.a(aVar2);
                return;
            }
            return;
        }
        b2.p pVar2 = (b2.p) this.f2379b.get();
        if (jVar.f2151a != 0) {
            aVar = new Y1.a(jVar.i(i7), Y1.d.DEFAULT, null);
        } else {
            aVar = new Y1.a(jVar.i(i7), Y1.d.VERY_LOW, null);
        }
        pVar2.a(aVar);
    }
}
