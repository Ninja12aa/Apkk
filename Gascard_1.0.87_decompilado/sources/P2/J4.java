package P2;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class J4 implements Closeable {

    /* renamed from: Y, reason: collision with root package name */
    public static final HashMap f3423Y = new HashMap();

    /* renamed from: H, reason: collision with root package name */
    public int f3424H;

    /* renamed from: L, reason: collision with root package name */
    public long f3425L;

    /* renamed from: M, reason: collision with root package name */
    public long f3426M;

    /* renamed from: Q, reason: collision with root package name */
    public long f3427Q = 2147483647L;

    /* renamed from: X, reason: collision with root package name */
    public long f3428X = -2147483648L;

    public J4(String str) {
    }

    public void a() {
        this.f3425L = SystemClock.elapsedRealtimeNanos() / 1000;
    }

    public void b(long j) {
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j6 = this.f3426M;
        if (j6 != 0 && elapsedRealtimeNanos - j6 >= 1000000) {
            this.f3424H = 0;
            this.f3425L = 0L;
            this.f3427Q = 2147483647L;
            this.f3428X = -2147483648L;
        }
        this.f3426M = elapsedRealtimeNanos;
        this.f3424H++;
        this.f3427Q = Math.min(this.f3427Q, j);
        this.f3428X = Math.max(this.f3428X, j);
        if (this.f3424H % 50 == 0) {
            Locale locale = Locale.US;
            R4.b();
        }
        if (this.f3424H % 500 == 0) {
            this.f3424H = 0;
            this.f3425L = 0L;
            this.f3427Q = 2147483647L;
            this.f3428X = -2147483648L;
        }
    }

    public void c(long j) {
        b((SystemClock.elapsedRealtimeNanos() / 1000) - j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.f3425L;
        if (j != 0) {
            c(j);
            return;
        }
        throw new IllegalStateException("Did you forget to call start()?");
    }
}
