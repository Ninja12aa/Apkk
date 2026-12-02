package io.sentry.android.replay;

import io.sentry.SentryReplayEvent;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final ScreenshotRecorderConfig f9591a;

    /* renamed from: b, reason: collision with root package name */
    public final ReplayCache f9592b;

    /* renamed from: c, reason: collision with root package name */
    public final Date f9593c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9594d;

    /* renamed from: e, reason: collision with root package name */
    public final long f9595e;

    /* renamed from: f, reason: collision with root package name */
    public final SentryReplayEvent.ReplayType f9596f;

    /* renamed from: g, reason: collision with root package name */
    public final String f9597g;

    /* renamed from: h, reason: collision with root package name */
    public final List f9598h;

    public f(ScreenshotRecorderConfig screenshotRecorderConfig, ReplayCache replayCache, Date date, int i6, long j, SentryReplayEvent.ReplayType replayType, String str, List list) {
        this.f9591a = screenshotRecorderConfig;
        this.f9592b = replayCache;
        this.f9593c = date;
        this.f9594d = i6;
        this.f9595e = j;
        this.f9596f = replayType;
        this.f9597g = str;
        this.f9598h = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (G5.i.a(this.f9591a, fVar.f9591a) && G5.i.a(this.f9592b, fVar.f9592b) && G5.i.a(this.f9593c, fVar.f9593c) && this.f9594d == fVar.f9594d && this.f9595e == fVar.f9595e && this.f9596f == fVar.f9596f && G5.i.a(this.f9597g, fVar.f9597g) && G5.i.a(this.f9598h, fVar.f9598h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f9596f.hashCode() + ((Long.hashCode(this.f9595e) + ((Integer.hashCode(this.f9594d) + ((this.f9593c.hashCode() + ((this.f9592b.hashCode() + (this.f9591a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f9597g;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.f9598h.hashCode() + ((hashCode2 + hashCode) * 31);
    }

    public final String toString() {
        return "LastSegmentData(recorderConfig=" + this.f9591a + ", cache=" + this.f9592b + ", timestamp=" + this.f9593c + ", id=" + this.f9594d + ", duration=" + this.f9595e + ", replayType=" + this.f9596f + ", screenAtStart=" + this.f9597g + ", events=" + this.f9598h + ')';
    }
}
