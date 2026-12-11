package D;

import android.util.Size;
import u.AbstractC1781v;

/* renamed from: D.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0093m {

    /* renamed from: a, reason: collision with root package name */
    public final int f1140a;

    /* renamed from: b, reason: collision with root package name */
    public final U0 f1141b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1142c;

    public C0093m(int i5, U0 u02, long j) {
        if (i5 == 0) {
            throw new NullPointerException("Null configType");
        }
        this.f1140a = i5;
        this.f1141b = u02;
        this.f1142c = j;
    }

    public static int a(int i5) {
        if (i5 == 35) {
            return 2;
        }
        if (i5 == 256) {
            return 3;
        }
        if (i5 == 4101) {
            return 4;
        }
        return i5 == 32 ? 5 : 1;
    }

    public static C0093m b(int i5, int i6, Size size, C0095n c0095n) {
        int a3 = a(i6);
        U0 u02 = U0.NOT_SUPPORT;
        int a6 = L.b.a(size);
        if (i5 == 1) {
            if (a6 <= L.b.a((Size) c0095n.f1147b.get(Integer.valueOf(i6)))) {
                u02 = U0.s720p;
            } else {
                if (a6 <= L.b.a((Size) c0095n.f1149d.get(Integer.valueOf(i6)))) {
                    u02 = U0.s1440p;
                }
            }
        } else if (a6 <= L.b.a(c0095n.f1146a)) {
            u02 = U0.VGA;
        } else if (a6 <= L.b.a(c0095n.f1148c)) {
            u02 = U0.PREVIEW;
        } else if (a6 <= L.b.a(c0095n.f1150e)) {
            u02 = U0.RECORD;
        } else {
            if (a6 <= L.b.a((Size) c0095n.f1151f.get(Integer.valueOf(i6)))) {
                u02 = U0.MAXIMUM;
            } else {
                Size size2 = (Size) c0095n.f1152g.get(Integer.valueOf(i6));
                if (size2 != null) {
                    if (a6 <= size2.getHeight() * size2.getWidth()) {
                        u02 = U0.ULTRA_MAXIMUM;
                    }
                }
            }
        }
        return new C0093m(a3, u02, 0L);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0093m)) {
            return false;
        }
        C0093m c0093m = (C0093m) obj;
        return AbstractC1781v.a(this.f1140a, c0093m.f1140a) && this.f1141b.equals(c0093m.f1141b) && this.f1142c == c0093m.f1142c;
    }

    public final int hashCode() {
        int j = (((AbstractC1781v.j(this.f1140a) ^ 1000003) * 1000003) ^ this.f1141b.hashCode()) * 1000003;
        long j6 = this.f1142c;
        return j ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceConfig{configType=");
        int i5 = this.f1140a;
        sb.append(i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? "null" : "RAW" : "JPEG_R" : "JPEG" : "YUV" : "PRIV");
        sb.append(", configSize=");
        sb.append(this.f1141b);
        sb.append(", streamUseCase=");
        return android.support.v4.media.session.a.o(sb, this.f1142c, "}");
    }
}
