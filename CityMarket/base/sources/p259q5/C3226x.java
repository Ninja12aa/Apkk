package p259q5;

import F5.h;
import p080f0.b;
import p227o5.C3125b;
import p227o5.C3128e;

/* JADX INFO: renamed from: q5.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3226x extends R0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f35191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3191f f35192g;

    public C3226x(InterfaceC3199j interfaceC3199j, C3191f c3191f, C3128e c3128e) {
        super(interfaceC3199j, c3128e);
        this.f35191f = new b();
        this.f35192g = c3191f;
        this.f35126a.c("ConnectionlessLifecycleHelper", this);
    }

    @Override // p259q5.C3197i
    public final void f() {
        if (this.f35191f.isEmpty()) {
            return;
        }
        this.f35192g.e(this);
    }

    @Override // p259q5.R0, p259q5.C3197i
    public final void h() {
        this.f34989b = true;
        if (this.f35191f.isEmpty()) {
            return;
        }
        this.f35192g.e(this);
    }

    @Override // p259q5.R0, p259q5.C3197i
    public final void i() {
        this.f34989b = false;
        C3191f c3191f = this.f35192g;
        c3191f.getClass();
        synchronized (C3191f.f35098r) {
            try {
                if (c3191f.f35110k == this) {
                    c3191f.f35110k = null;
                    c3191f.f35111l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p259q5.R0
    public final void j(C3125b c3125b, int i10) {
        this.f35192g.h(c3125b, i10);
    }

    @Override // p259q5.R0
    public final void k() {
        h hVar = this.f35192g.f35113n;
        hVar.sendMessage(hVar.obtainMessage(3));
    }
}
