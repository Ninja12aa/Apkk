package O;

import android.util.Size;
import java.util.Map;

/* JADX INFO: renamed from: O.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceSizeDefinition.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0960k extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f5373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Integer, Size> f5374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f5375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<Integer, Size> f5376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Size f5377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<Integer, Size> f5378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map<Integer, Size> f5379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<Integer, Size> f5380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map<Integer, Size> f5381i;

    public C0960k(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4, Map<Integer, Size> map5, Map<Integer, Size> map6) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f5373a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.f5374b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f5375c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.f5376d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f5377e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f5378f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null maximum4x3SizeMap");
        }
        this.f5379g = map4;
        if (map5 == null) {
            throw new NullPointerException("Null maximum16x9SizeMap");
        }
        this.f5380h = map5;
        if (map6 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.f5381i = map6;
    }

    @Override // O.o0
    public final Size a() {
        return this.f5373a;
    }

    @Override // O.o0
    public final Map<Integer, Size> b() {
        return this.f5380h;
    }

    @Override // O.o0
    public final Map<Integer, Size> c() {
        return this.f5379g;
    }

    @Override // O.o0
    public final Map<Integer, Size> d() {
        return this.f5378f;
    }

    @Override // O.o0
    public final Size e() {
        return this.f5375c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f5373a.equals(o0Var.a()) && this.f5374b.equals(o0Var.h()) && this.f5375c.equals(o0Var.e()) && this.f5376d.equals(o0Var.g()) && this.f5377e.equals(o0Var.f()) && this.f5378f.equals(o0Var.d()) && this.f5379g.equals(o0Var.c()) && this.f5380h.equals(o0Var.b()) && this.f5381i.equals(o0Var.i());
    }

    @Override // O.o0
    public final Size f() {
        return this.f5377e;
    }

    @Override // O.o0
    public final Map<Integer, Size> g() {
        return this.f5376d;
    }

    @Override // O.o0
    public final Map<Integer, Size> h() {
        return this.f5374b;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f5373a.hashCode() ^ 1000003) * 1000003) ^ this.f5374b.hashCode()) * 1000003) ^ this.f5375c.hashCode()) * 1000003) ^ this.f5376d.hashCode()) * 1000003) ^ this.f5377e.hashCode()) * 1000003) ^ this.f5378f.hashCode()) * 1000003) ^ this.f5379g.hashCode()) * 1000003) ^ this.f5380h.hashCode()) * 1000003) ^ this.f5381i.hashCode();
    }

    @Override // O.o0
    public final Map<Integer, Size> i() {
        return this.f5381i;
    }

    public final String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f5373a + ", s720pSizeMap=" + this.f5374b + ", previewSize=" + this.f5375c + ", s1440pSizeMap=" + this.f5376d + ", recordSize=" + this.f5377e + ", maximumSizeMap=" + this.f5378f + ", maximum4x3SizeMap=" + this.f5379g + ", maximum16x9SizeMap=" + this.f5380h + ", ultraMaximumSizeMap=" + this.f5381i + "}";
    }
}
