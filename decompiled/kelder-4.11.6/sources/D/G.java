package D;

import B.C0034w;
import android.os.SystemClock;
import java.io.Serializable;
import java.net.URL;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final int f909a;

    /* renamed from: b, reason: collision with root package name */
    public final long f910b;

    /* renamed from: c, reason: collision with root package name */
    public final Serializable f911c;

    public G(long j, Exception exc) {
        this.f910b = SystemClock.elapsedRealtime() - j;
        if (exc instanceof L) {
            this.f909a = 2;
            this.f911c = exc;
            return;
        }
        if (!(exc instanceof B.k0)) {
            this.f909a = 0;
            this.f911c = exc;
            return;
        }
        Throwable cause = exc.getCause();
        exc = cause != null ? cause : exc;
        this.f911c = exc;
        if (exc instanceof C0034w) {
            this.f909a = 2;
        } else if (exc instanceof IllegalArgumentException) {
            this.f909a = 1;
        } else {
            this.f909a = 0;
        }
    }

    public G(int i5, URL url, long j) {
        this.f909a = i5;
        this.f911c = url;
        this.f910b = j;
    }
}
