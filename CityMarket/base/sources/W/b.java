package W;

import O.InterfaceC0963n;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: AutoValue_Packet.java */
/* JADX INFO: loaded from: classes.dex */
public final class b<T> extends m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f8616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q.f f8617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f8619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f8620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix f8622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC0963n f8623h;

    public b(T t10, Q.f fVar, int i10, Size size, Rect rect, int i11, Matrix matrix, InterfaceC0963n interfaceC0963n) {
        if (t10 == null) {
            throw new NullPointerException("Null data");
        }
        this.f8616a = t10;
        this.f8617b = fVar;
        this.f8618c = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f8619d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f8620e = rect;
        this.f8621f = i11;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f8622g = matrix;
        if (interfaceC0963n == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f8623h = interfaceC0963n;
    }

    @Override // W.m
    public final InterfaceC0963n a() {
        return this.f8623h;
    }

    @Override // W.m
    public final Rect b() {
        return this.f8620e;
    }

    @Override // W.m
    public final T c() {
        return this.f8616a;
    }

    @Override // W.m
    public final Q.f d() {
        return this.f8617b;
    }

    @Override // W.m
    public final int e() {
        return this.f8618c;
    }

    public final boolean equals(Object obj) {
        Q.f fVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f8616a.equals(mVar.c()) && ((fVar = this.f8617b) != null ? fVar.equals(mVar.d()) : mVar.d() == null) && this.f8618c == mVar.e() && this.f8619d.equals(mVar.h()) && this.f8620e.equals(mVar.b()) && this.f8621f == mVar.f() && this.f8622g.equals(mVar.g()) && this.f8623h.equals(mVar.a());
    }

    @Override // W.m
    public final int f() {
        return this.f8621f;
    }

    @Override // W.m
    public final Matrix g() {
        return this.f8622g;
    }

    @Override // W.m
    public final Size h() {
        return this.f8619d;
    }

    public final int hashCode() {
        int iHashCode = (this.f8616a.hashCode() ^ 1000003) * 1000003;
        Q.f fVar = this.f8617b;
        return ((((((((((((iHashCode ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003) ^ this.f8618c) * 1000003) ^ this.f8619d.hashCode()) * 1000003) ^ this.f8620e.hashCode()) * 1000003) ^ this.f8621f) * 1000003) ^ this.f8622g.hashCode()) * 1000003) ^ this.f8623h.hashCode();
    }

    public final String toString() {
        return "Packet{data=" + this.f8616a + ", exif=" + this.f8617b + ", format=" + this.f8618c + ", size=" + this.f8619d + ", cropRect=" + this.f8620e + ", rotationDegrees=" + this.f8621f + ", sensorToBufferTransform=" + this.f8622g + ", cameraCaptureResult=" + this.f8623h + "}";
    }
}
