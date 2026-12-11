package I;

import F4.p;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final j f2093a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2094b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public boolean f2095c;

    /* renamed from: d, reason: collision with root package name */
    public i f2096d;

    public j(j jVar) {
        this.f2093a = jVar;
    }

    public final void a(long j, i screenFlashListener) {
        p pVar;
        kotlin.jvm.internal.l.f(screenFlashListener, "screenFlashListener");
        synchronized (this.f2094b) {
            this.f2095c = true;
            this.f2096d = screenFlashListener;
        }
        j jVar = this.f2093a;
        if (jVar != null) {
            jVar.a(j, new i(0, this));
            pVar = p.f1660a;
        } else {
            pVar = null;
        }
        if (pVar == null) {
            B5.a.c("ScreenFlashWrapper", "apply: screenFlash is null!");
            c();
        }
    }

    public final void b() {
        p pVar;
        synchronized (this.f2094b) {
            try {
                if (this.f2095c) {
                    j jVar = this.f2093a;
                    if (jVar != null) {
                        jVar.b();
                        pVar = p.f1660a;
                    } else {
                        pVar = null;
                    }
                    if (pVar == null) {
                        B5.a.c("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    B5.a.h("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.f2095c = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.f2094b) {
            try {
                i iVar = this.f2096d;
                if (iVar != null) {
                    iVar.a();
                }
                this.f2096d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
