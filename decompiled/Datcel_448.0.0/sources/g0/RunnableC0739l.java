package g0;

import android.os.Trace;

/* renamed from: g0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0739l implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i9 = Q.f.f5375a;
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (C0736i.f12053k != null) {
                C0736i.a().c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            int i10 = Q.f.f5375a;
            Trace.endSection();
            throw th;
        }
    }
}
