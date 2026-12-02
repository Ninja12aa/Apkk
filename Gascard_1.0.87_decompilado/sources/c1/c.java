package c1;

import M1.C0137i;
import M1.EnumC0136h;
import M1.InterfaceC0135g;
import U1.E;
import android.content.Intent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final E f6413a;

    /* renamed from: b, reason: collision with root package name */
    public final d f6414b;

    public c() {
        final E a6 = E.a();
        this.f6413a = a6;
        C0137i c0137i = new C0137i();
        final d dVar = new d(c0137i);
        this.f6414b = dVar;
        int a7 = EnumC0136h.Login.a();
        InterfaceC0135g interfaceC0135g = new InterfaceC0135g() { // from class: U1.A
            @Override // M1.InterfaceC0135g
            public final void a(Intent intent, int i6) {
                E.this.c(i6, intent, dVar);
            }
        };
        c0137i.f2076a.put(Integer.valueOf(a7), interfaceC0135g);
    }
}
