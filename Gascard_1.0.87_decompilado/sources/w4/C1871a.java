package w4;

import M1.C0153z;
import android.os.SystemClock;
import android.util.Log;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import v2.v;
import v4.C1853a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: w4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1871a {

    /* renamed from: c, reason: collision with root package name */
    public static final C0153z f13984c = new C0153z("StreamingFormatChecker", "");

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f13985a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public long f13986b = -1;

    public final void a(C1853a c1853a) {
        if (c1853a.f13842f == -1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Long valueOf = Long.valueOf(elapsedRealtime);
            LinkedList linkedList = this.f13985a;
            linkedList.add(valueOf);
            if (linkedList.size() > 5) {
                linkedList.removeFirst();
            }
            if (linkedList.size() == 5) {
                Long l4 = (Long) linkedList.peekFirst();
                v.g(l4);
                if (elapsedRealtime - l4.longValue() < 5000) {
                    long j = this.f13986b;
                    if (j == -1 || elapsedRealtime - j >= TimeUnit.SECONDS.toMillis(5L)) {
                        this.f13986b = elapsedRealtime;
                        C0153z c0153z = f13984c;
                        if (Log.isLoggable(c0153z.f2105a, 5)) {
                            Log.w("StreamingFormatChecker", c0153z.c("ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit."));
                        }
                    }
                }
            }
        }
    }
}
