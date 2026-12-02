package io.sentry.android.replay.video;

import android.media.MediaMuxer;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f9741a;

    /* renamed from: b, reason: collision with root package name */
    public final MediaMuxer f9742b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9743c;

    /* renamed from: d, reason: collision with root package name */
    public int f9744d;

    /* renamed from: e, reason: collision with root package name */
    public int f9745e;

    /* renamed from: f, reason: collision with root package name */
    public long f9746f;

    public b(String str, float f2) {
        this.f9741a = ((float) TimeUnit.SECONDS.toMicros(1L)) / f2;
        this.f9742b = new MediaMuxer(str, 0);
    }

    public final void a() {
        boolean z3 = this.f9743c;
        MediaMuxer mediaMuxer = this.f9742b;
        if (z3 && this.f9745e > 0) {
            mediaMuxer.stop();
        }
        mediaMuxer.release();
    }
}
