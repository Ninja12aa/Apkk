package O2;

import android.os.SystemClock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0234i {

    /* renamed from: a, reason: collision with root package name */
    public static final C0224h f2946a;

    static {
        C0224h c0224h;
        try {
            SystemClock.elapsedRealtimeNanos();
            c0224h = new C0224h(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            c0224h = new C0224h(1);
        }
        f2946a = c0224h;
    }
}
