package H;

import B.C0023l0;
import B.C0034w;
import android.os.SystemClock;
import java.io.Serializable;
import java.net.URL;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final int f1170a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1171b;

    /* renamed from: c, reason: collision with root package name */
    public final Serializable f1172c;

    public H(long j, Exception exc) {
        this.f1171b = SystemClock.elapsedRealtime() - j;
        if (exc instanceof P) {
            this.f1170a = 2;
            this.f1172c = exc;
            return;
        }
        if (exc instanceof C0023l0) {
            Throwable cause = exc.getCause();
            exc = cause != null ? cause : exc;
            this.f1172c = exc;
            if (exc instanceof C0034w) {
                this.f1170a = 2;
                return;
            } else if (exc instanceof IllegalArgumentException) {
                this.f1170a = 1;
                return;
            } else {
                this.f1170a = 0;
                return;
            }
        }
        this.f1170a = 0;
        this.f1172c = exc;
    }

    public H(int i6, URL url, long j) {
        this.f1170a = i6;
        this.f1172c = url;
        this.f1171b = j;
    }
}
