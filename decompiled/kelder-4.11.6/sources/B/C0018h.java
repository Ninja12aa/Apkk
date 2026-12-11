package B;

import D.V0;
import android.graphics.Matrix;

/* renamed from: B.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0018h implements InterfaceC0017g0 {

    /* renamed from: a, reason: collision with root package name */
    public final V0 f214a;

    /* renamed from: b, reason: collision with root package name */
    public final long f215b;

    /* renamed from: c, reason: collision with root package name */
    public final int f216c;

    /* renamed from: d, reason: collision with root package name */
    public final Matrix f217d;

    public C0018h(V0 v02, long j, int i5, Matrix matrix) {
        if (v02 == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.f214a = v02;
        this.f215b = j;
        this.f216c = i5;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.f217d = matrix;
    }

    @Override // B.InterfaceC0017g0
    public final void a(F.m mVar) {
        mVar.d(this.f216c);
    }

    @Override // B.InterfaceC0017g0
    public final V0 b() {
        return this.f214a;
    }

    @Override // B.InterfaceC0017g0
    public final long c() {
        return this.f215b;
    }

    @Override // B.InterfaceC0017g0
    public final int d() {
        return this.f216c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0018h) {
            C0018h c0018h = (C0018h) obj;
            if (this.f214a.equals(c0018h.f214a) && this.f215b == c0018h.f215b && this.f216c == c0018h.f216c && this.f217d.equals(c0018h.f217d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f214a.hashCode() ^ 1000003) * 1000003;
        long j = this.f215b;
        return ((((hashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ this.f216c) * 1000003) ^ this.f217d.hashCode();
    }

    public final String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f214a + ", timestamp=" + this.f215b + ", rotationDegrees=" + this.f216c + ", sensorToBufferTransformMatrix=" + this.f217d + "}";
    }
}
