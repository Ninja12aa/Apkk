package g3;

import android.os.SystemClock;
import java.util.Objects;

/* loaded from: classes.dex */
public final class L1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f9205a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9206b;

    public L1(N1 n12, String str) {
        Objects.requireNonNull(n12);
        this.f9205a = str;
        ((L2.c) n12.o()).getClass();
        this.f9206b = SystemClock.elapsedRealtime();
    }
}
