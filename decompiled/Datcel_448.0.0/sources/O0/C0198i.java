package O0;

import java.util.Locale;
import y0.AbstractC1527v;

/* renamed from: O0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0198i {

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f4870g = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4871a;

    /* renamed from: b, reason: collision with root package name */
    public final byte f4872b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4873c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4874d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4875e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f4876f;

    public C0198i(C0197h c0197h) {
        this.f4871a = c0197h.f4864a;
        this.f4872b = c0197h.f4865b;
        this.f4873c = c0197h.f4866c;
        this.f4874d = c0197h.f4867d;
        this.f4875e = c0197h.f4868e;
        this.f4876f = c0197h.f4869f;
    }

    public static int a(int i9) {
        return B2.x.r(i9 + 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0198i.class == obj.getClass()) {
            C0198i c0198i = (C0198i) obj;
            if (this.f4872b == c0198i.f4872b && this.f4873c == c0198i.f4873c && this.f4871a == c0198i.f4871a && this.f4874d == c0198i.f4874d && this.f4875e == c0198i.f4875e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = (((((527 + this.f4872b) * 31) + this.f4873c) * 31) + (this.f4871a ? 1 : 0)) * 31;
        long j9 = this.f4874d;
        return ((i9 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f4875e;
    }

    public final String toString() {
        Object[] objArr = {Byte.valueOf(this.f4872b), Integer.valueOf(this.f4873c), Long.valueOf(this.f4874d), Integer.valueOf(this.f4875e), Boolean.valueOf(this.f4871a)};
        String str = AbstractC1527v.f17731a;
        return String.format(Locale.US, "RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", objArr);
    }
}
