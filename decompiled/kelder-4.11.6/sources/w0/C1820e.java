package w0;

import B.AbstractC0020i;
import java.util.Objects;

/* renamed from: w0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1820e {

    /* renamed from: a, reason: collision with root package name */
    public final String f12341a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12342b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12343c;

    public C1820e(String str, int i5, int i6) {
        this.f12341a = str;
        this.f12342b = i5;
        this.f12343c = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1820e)) {
            return false;
        }
        C1820e c1820e = (C1820e) obj;
        return Objects.equals(this.f12341a, c1820e.f12341a) && this.f12342b == c1820e.f12342b && this.f12343c == c1820e.f12343c;
    }

    public final int hashCode() {
        Integer valueOf = Integer.valueOf(this.f12342b);
        Integer valueOf2 = Integer.valueOf(this.f12343c);
        Float valueOf3 = Float.valueOf(1.0f);
        return Objects.hash(this.f12341a, valueOf, valueOf2, valueOf3, 0, 0, 0, valueOf3);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisplayShapeCompat{ spec=");
        String str = this.f12341a;
        sb.append(str != null ? Integer.valueOf(str.hashCode()) : "null");
        sb.append(" displayWidth=");
        sb.append(this.f12342b);
        sb.append(" displayHeight=");
        return AbstractC0020i.k(sb, this.f12343c, " physicalPixelDisplaySizeRatio=1.0 rotation=0 offsetX=0 offsetY=0 scale=1.0}");
    }
}
