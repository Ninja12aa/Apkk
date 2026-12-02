package a2;

import android.os.SystemClock;
import com.google.android.gms.common.util.Clock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g implements Clock {

    /* renamed from: a, reason: collision with root package name */
    private static final g f55a = new g();

    private g() {
    }

    public static Clock c() {
        return f55a;
    }

    @Override // com.google.android.gms.common.util.Clock
    public final long a() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.Clock
    public final long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.common.util.Clock
    public final long nanoTime() {
        return System.nanoTime();
    }
}
