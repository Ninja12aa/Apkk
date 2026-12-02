package L;

import E1.x;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final i f1732a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1733b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public boolean f1734c;

    public i(i iVar) {
        this.f1732a = iVar;
    }

    public final void a() {
        synchronized (this.f1733b) {
            try {
                if (this.f1734c) {
                    i iVar = this.f1732a;
                    if (iVar != null) {
                        iVar.a();
                    } else {
                        x.c("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    x.m("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.f1734c = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f1733b) {
        }
    }
}
