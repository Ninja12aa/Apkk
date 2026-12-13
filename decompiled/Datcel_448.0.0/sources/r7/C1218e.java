package r7;

import java.util.List;
import w0.AbstractC1404c;

/* renamed from: r7.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1218e {

    /* renamed from: a, reason: collision with root package name */
    public final String f15759a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15760b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15761c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15762d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f15763e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f15764f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f15765g;

    /* renamed from: h, reason: collision with root package name */
    public final String f15766h;

    public C1218e(String str, String str2, String str3, boolean z8, Long l, Long l8, Long l9, String str4) {
        this.f15759a = str;
        this.f15760b = str2;
        this.f15761c = str3;
        this.f15762d = z8;
        this.f15763e = l;
        this.f15764f = l8;
        this.f15765g = l9;
        this.f15766h = str4;
    }

    public final List a() {
        return y7.h.K(this.f15759a, this.f15760b, this.f15761c, Boolean.valueOf(this.f15762d), this.f15763e, this.f15764f, this.f15765g, this.f15766h);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1218e)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.f(a(), ((C1218e) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioTrackMessage(id=");
        sb.append(this.f15759a);
        sb.append(", label=");
        sb.append(this.f15760b);
        sb.append(", language=");
        sb.append(this.f15761c);
        sb.append(", isSelected=");
        sb.append(this.f15762d);
        sb.append(", bitrate=");
        sb.append(this.f15763e);
        sb.append(", sampleRate=");
        sb.append(this.f15764f);
        sb.append(", channelCount=");
        sb.append(this.f15765g);
        sb.append(", codec=");
        return B2.v.n(sb, this.f15766h, ")");
    }
}
