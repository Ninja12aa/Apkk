package androidx.camera.core;

import android.graphics.Matrix;

/* JADX INFO: renamed from: androidx.camera.core.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ImmutableImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1420g extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.q0 f13613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f13616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13617e;

    public C1420g(O.q0 q0Var, long j10, int i10, Matrix matrix, int i11) {
        if (q0Var == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.f13613a = q0Var;
        this.f13614b = j10;
        this.f13615c = i10;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.f13616d = matrix;
        this.f13617e = i11;
    }

    @Override // androidx.camera.core.W
    public final O.q0 a() {
        return this.f13613a;
    }

    @Override // androidx.camera.core.W
    public final int b() {
        return this.f13615c;
    }

    @Override // androidx.camera.core.e0
    public final Matrix c() {
        return this.f13616d;
    }

    @Override // androidx.camera.core.e0, androidx.camera.core.W
    public final int d() {
        return this.f13617e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        C1420g c1420g = (C1420g) e0Var;
        if (this.f13613a.equals(c1420g.f13613a)) {
            if (this.f13614b == c1420g.f13614b && this.f13615c == c1420g.f13615c) {
                if (this.f13616d.equals(e0Var.c()) && this.f13617e == e0Var.d()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.camera.core.W
    public final long getTimestamp() {
        return this.f13614b;
    }

    public final int hashCode() {
        int iHashCode = (this.f13613a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f13614b;
        return ((((((iHashCode ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003) ^ this.f13615c) * 1000003) ^ this.f13616d.hashCode()) * 1000003) ^ this.f13617e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ImmutableImageInfo{tagBundle=");
        sb2.append(this.f13613a);
        sb2.append(", timestamp=");
        sb2.append(this.f13614b);
        sb2.append(", rotationDegrees=");
        sb2.append(this.f13615c);
        sb2.append(", sensorToBufferTransformMatrix=");
        sb2.append(this.f13616d);
        sb2.append(", flashState=");
        return p183l7.h.g(sb2, this.f13617e, "}");
    }
}
