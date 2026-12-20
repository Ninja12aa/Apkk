package J5;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: J5.a5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class C0689a5 implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f3518f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3523e;

    private C0689a5(String str) {
        this.f3522d = 2147483647L;
        this.f3523e = -2147483648L;
    }

    public static C0689a5 e() {
        z5.a();
        int i10 = y5.f3796a;
        z5.a();
        if (!Boolean.parseBoolean("")) {
            return Y4.f3512g;
        }
        HashMap map = f3518f;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new C0689a5("detectorTaskWithResource#run"));
        }
        return (C0689a5) map.get("detectorTaskWithResource#run");
    }

    public void a() {
        this.f3520b = SystemClock.elapsedRealtimeNanos() / 1000;
    }

    public void b(long j10) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j11 = this.f3521c;
        if (j11 != 0 && jElapsedRealtimeNanos - j11 >= 1000000) {
            this.f3519a = 0;
            this.f3520b = 0L;
            this.f3522d = 2147483647L;
            this.f3523e = -2147483648L;
        }
        this.f3521c = jElapsedRealtimeNanos;
        this.f3519a++;
        this.f3522d = Math.min(this.f3522d, j10);
        this.f3523e = Math.max(this.f3523e, j10);
        if (this.f3519a % 50 == 0) {
            Locale locale = Locale.US;
            z5.a();
        }
        if (this.f3519a % 500 == 0) {
            this.f3519a = 0;
            this.f3520b = 0L;
            this.f3522d = 2147483647L;
            this.f3523e = -2147483648L;
        }
    }

    public void c(long j10) {
        b((SystemClock.elapsedRealtimeNanos() / 1000) - j10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j10 = this.f3520b;
        if (j10 == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        c(j10);
    }
}
