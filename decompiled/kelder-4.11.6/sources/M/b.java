package M;

import D.InterfaceC0110v;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2370a;

    /* renamed from: b, reason: collision with root package name */
    public final F.i f2371b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2372c;

    /* renamed from: d, reason: collision with root package name */
    public final Size f2373d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f2374e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2375f;

    /* renamed from: g, reason: collision with root package name */
    public final Matrix f2376g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC0110v f2377h;

    public b(Object obj, F.i iVar, int i5, Size size, Rect rect, int i6, Matrix matrix, InterfaceC0110v interfaceC0110v) {
        if (obj == null) {
            throw new NullPointerException("Null data");
        }
        this.f2370a = obj;
        this.f2371b = iVar;
        this.f2372c = i5;
        this.f2373d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f2374e = rect;
        this.f2375f = i6;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f2376g = matrix;
        if (interfaceC0110v == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f2377h = interfaceC0110v;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f2370a.equals(bVar.f2370a)) {
                F.i iVar = bVar.f2371b;
                F.i iVar2 = this.f2371b;
                if (iVar2 != null ? iVar2.equals(iVar) : iVar == null) {
                    if (this.f2372c == bVar.f2372c && this.f2373d.equals(bVar.f2373d) && this.f2374e.equals(bVar.f2374e) && this.f2375f == bVar.f2375f && this.f2376g.equals(bVar.f2376g) && this.f2377h.equals(bVar.f2377h)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f2370a.hashCode() ^ 1000003) * 1000003;
        F.i iVar = this.f2371b;
        return ((((((((((((hashCode ^ (iVar == null ? 0 : iVar.hashCode())) * 1000003) ^ this.f2372c) * 1000003) ^ this.f2373d.hashCode()) * 1000003) ^ this.f2374e.hashCode()) * 1000003) ^ this.f2375f) * 1000003) ^ this.f2376g.hashCode()) * 1000003) ^ this.f2377h.hashCode();
    }

    public final String toString() {
        return "Packet{data=" + this.f2370a + ", exif=" + this.f2371b + ", format=" + this.f2372c + ", size=" + this.f2373d + ", cropRect=" + this.f2374e + ", rotationDegrees=" + this.f2375f + ", sensorToBufferTransform=" + this.f2376g + ", cameraCaptureResult=" + this.f2377h + "}";
    }
}
