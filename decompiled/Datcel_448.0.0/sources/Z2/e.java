package Z2;

import a1.C0355g;
import a3.InterfaceC0361b;
import android.content.Context;
import f3.j;

/* loaded from: classes.dex */
public final class e implements InterfaceC0361b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8117a;

    /* renamed from: b, reason: collision with root package name */
    public final H0.c f8118b;

    public /* synthetic */ e(H0.c cVar, int i9) {
        this.f8117a = i9;
        this.f8118b = cVar;
    }

    @Override // w7.a
    public final Object get() {
        switch (this.f8117a) {
            case 0:
                return new d((Context) this.f8118b.f2484a, new Y7.b(18), new C0355g(17));
            default:
                return new j(Integer.valueOf(j.f11964d).intValue(), (Context) this.f8118b.f2484a, "com.google.android.datatransport.events");
        }
    }
}
