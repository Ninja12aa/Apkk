package u;

import android.os.SystemClock;
import com.google.firebase.perf.util.Constants;

/* renamed from: u.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1782w {

    /* renamed from: a, reason: collision with root package name */
    public final long f12122a;

    /* renamed from: b, reason: collision with root package name */
    public long f12123b = -1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1784y f12124c;

    public C1782w(C1784y c1784y, long j) {
        this.f12124c = c1784y;
        this.f12122a = j;
    }

    public final int a() {
        if (!this.f12124c.c()) {
            return Constants.FROZEN_FRAME_TIME;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f12123b == -1) {
            this.f12123b = uptimeMillis;
        }
        long j = uptimeMillis - this.f12123b;
        if (j <= 120000) {
            return 1000;
        }
        if (j <= 300000) {
            return Constants.MAX_URL_LENGTH;
        }
        return 4000;
    }

    public final int b() {
        boolean c6 = this.f12124c.c();
        long j = this.f12122a;
        if (c6) {
            if (j > 0) {
                return Math.min((int) j, 1800000);
            }
            return 1800000;
        }
        if (j > 0) {
            return Math.min((int) j, 10000);
        }
        return 10000;
    }
}
