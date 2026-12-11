package X2;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public class I4 implements Closeable {

    /* renamed from: X, reason: collision with root package name */
    public static final HashMap f3667X = new HashMap();

    /* renamed from: S, reason: collision with root package name */
    public int f3668S;

    /* renamed from: T, reason: collision with root package name */
    public long f3669T;

    /* renamed from: U, reason: collision with root package name */
    public long f3670U;

    /* renamed from: V, reason: collision with root package name */
    public long f3671V = 2147483647L;

    /* renamed from: W, reason: collision with root package name */
    public long f3672W = -2147483648L;

    public I4(String str) {
    }

    public void a() {
        this.f3669T = SystemClock.elapsedRealtimeNanos() / 1000;
    }

    public void c(long j) {
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j6 = this.f3670U;
        if (j6 != 0 && elapsedRealtimeNanos - j6 >= 1000000) {
            this.f3668S = 0;
            this.f3669T = 0L;
            this.f3671V = 2147483647L;
            this.f3672W = -2147483648L;
        }
        this.f3670U = elapsedRealtimeNanos;
        this.f3668S++;
        this.f3671V = Math.min(this.f3671V, j);
        this.f3672W = Math.max(this.f3672W, j);
        if (this.f3668S % 50 == 0) {
            Locale locale = Locale.US;
            P4.a();
        }
        if (this.f3668S % 500 == 0) {
            this.f3668S = 0;
            this.f3669T = 0L;
            this.f3671V = 2147483647L;
            this.f3672W = -2147483648L;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.f3669T;
        if (j == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        d(j);
    }

    public void d(long j) {
        c((SystemClock.elapsedRealtimeNanos() / 1000) - j);
    }
}
