package j5;

import android.content.Context;
import u3.g0;

/* loaded from: classes.dex */
class b implements g {

    /* renamed from: a, reason: collision with root package name */
    private final w f29556a;

    /* renamed from: b, reason: collision with root package name */
    private Class f29557b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f29558c;

    public b(w wVar) {
        this.f29556a = wVar;
    }

    private void b() {
        try {
            this.f29557b = Class.forName(this.f29556a.f29706c);
        } catch (ClassNotFoundException e10) {
            u3.q qVar = g0.f34465j;
            w wVar = this.f29556a;
            qVar.a(String.format("Java class '%s' (for user control '%s') could not be loaded via reflection.", wVar.f29706c, wVar.f29705b), e10);
        }
    }

    @Override // j5.g
    public h a(Context context, d5.c cVar, k3.w wVar) {
        if (!this.f29558c) {
            b();
            this.f29558c = true;
        }
        Class cls = this.f29557b;
        if (cls != null) {
            return (h) v.d(cls, context, cVar, wVar);
        }
        return null;
    }
}
