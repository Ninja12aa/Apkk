package E2;

import android.os.Trace;
import s0.AbstractC1731f;

/* loaded from: classes.dex */
public final /* synthetic */ class y implements Runnable {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ y f1407T = new y(0);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1408S;

    public /* synthetic */ y(int i5) {
        this.f1408S = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1408S) {
            case 0:
                return;
            case 1:
                try {
                    int i5 = AbstractC1731f.f11714a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (H0.i.f1776k != null) {
                        H0.i.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i6 = AbstractC1731f.f11714a;
                    Trace.endSection();
                    throw th;
                }
            case 2:
            default:
                return;
        }
    }

    private final /* synthetic */ void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
