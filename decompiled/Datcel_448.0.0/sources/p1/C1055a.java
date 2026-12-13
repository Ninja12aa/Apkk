package p1;

import E2.e;
import v0.InterfaceC1339B;

/* renamed from: p1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1055a implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final long f14897a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14898b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14899c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14900d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14901e;

    public C1055a(long j9, long j10, long j11, long j12, long j13) {
        this.f14897a = j9;
        this.f14898b = j10;
        this.f14899c = j11;
        this.f14900d = j12;
        this.f14901e = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1055a.class == obj.getClass()) {
            C1055a c1055a = (C1055a) obj;
            if (this.f14897a == c1055a.f14897a && this.f14898b == c1055a.f14898b && this.f14899c == c1055a.f14899c && this.f14900d == c1055a.f14900d && this.f14901e == c1055a.f14901e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return e.q(this.f14901e) + ((e.q(this.f14900d) + ((e.q(this.f14899c) + ((e.q(this.f14898b) + ((e.q(this.f14897a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f14897a + ", photoSize=" + this.f14898b + ", photoPresentationTimestampUs=" + this.f14899c + ", videoStartPosition=" + this.f14900d + ", videoSize=" + this.f14901e;
    }
}
