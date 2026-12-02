package B;

import H.R0;
import android.graphics.Matrix;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0014h implements InterfaceC0007d0 {

    /* renamed from: a, reason: collision with root package name */
    public final R0 f250a;

    /* renamed from: b, reason: collision with root package name */
    public final long f251b;

    /* renamed from: c, reason: collision with root package name */
    public final int f252c;

    /* renamed from: d, reason: collision with root package name */
    public final Matrix f253d;

    /* renamed from: e, reason: collision with root package name */
    public final int f254e;

    public C0014h(R0 r02, long j, int i6, Matrix matrix, int i7) {
        if (r02 != null) {
            this.f250a = r02;
            this.f251b = j;
            this.f252c = i6;
            this.f253d = matrix;
            this.f254e = i7;
            return;
        }
        throw new NullPointerException("Null tagBundle");
    }

    @Override // B.InterfaceC0007d0
    public final R0 a() {
        return this.f250a;
    }

    @Override // B.InterfaceC0007d0
    public final int b() {
        return this.f254e;
    }

    @Override // B.InterfaceC0007d0
    public final long d() {
        return this.f251b;
    }

    @Override // B.InterfaceC0007d0
    public final int e() {
        return this.f252c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0014h) {
            C0014h c0014h = (C0014h) obj;
            if (this.f250a.equals(c0014h.f250a) && this.f251b == c0014h.f251b && this.f252c == c0014h.f252c && this.f253d.equals(c0014h.f253d) && this.f254e == c0014h.f254e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f250a.hashCode() ^ 1000003) * 1000003;
        long j = this.f251b;
        return ((((((hashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ this.f252c) * 1000003) ^ this.f253d.hashCode()) * 1000003) ^ this.f254e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableImageInfo{tagBundle=");
        sb.append(this.f250a);
        sb.append(", timestamp=");
        sb.append(this.f251b);
        sb.append(", rotationDegrees=");
        sb.append(this.f252c);
        sb.append(", sensorToBufferTransformMatrix=");
        sb.append(this.f253d);
        sb.append(", flashState=");
        return AbstractC0025m0.n(sb, this.f254e, "}");
    }
}
