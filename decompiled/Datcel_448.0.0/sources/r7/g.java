package r7;

import java.util.List;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f15771a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15772b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15773c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15774d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15775e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f15776f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f15777g;

    /* renamed from: h, reason: collision with root package name */
    public final Long f15778h;

    /* renamed from: i, reason: collision with root package name */
    public final String f15779i;

    public g(long j9, long j10, String str, String str2, boolean z8, Long l, Long l8, Long l9, String str3) {
        this.f15771a = j9;
        this.f15772b = j10;
        this.f15773c = str;
        this.f15774d = str2;
        this.f15775e = z8;
        this.f15776f = l;
        this.f15777g = l8;
        this.f15778h = l9;
        this.f15779i = str3;
    }

    public final List a() {
        return y7.h.K(Long.valueOf(this.f15771a), Long.valueOf(this.f15772b), this.f15773c, this.f15774d, Boolean.valueOf(this.f15775e), this.f15776f, this.f15777g, this.f15778h, this.f15779i);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.f(a(), ((g) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "ExoPlayerAudioTrackData(groupIndex=" + this.f15771a + ", trackIndex=" + this.f15772b + ", label=" + this.f15773c + ", language=" + this.f15774d + ", isSelected=" + this.f15775e + ", bitrate=" + this.f15776f + ", sampleRate=" + this.f15777g + ", channelCount=" + this.f15778h + ", codec=" + this.f15779i + ")";
    }
}
