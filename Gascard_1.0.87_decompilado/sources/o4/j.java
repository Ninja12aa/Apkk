package o4;

import android.os.Trace;
import j0.AbstractC1358f;
import w0.C1863i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12212H;

    public /* synthetic */ j(int i6) {
        this.f12212H = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        switch (this.f12212H) {
            case 0:
                return;
            default:
                try {
                    int i6 = AbstractC1358f.f11354a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (C1863i.f13881k != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        C1863i.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i7 = AbstractC1358f.f11354a;
                    Trace.endSection();
                    throw th;
                }
        }
    }

    private final void a() {
    }
}
