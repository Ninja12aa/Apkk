package N;

import android.util.Size;
import androidx.camera.core.InterfaceC1416c0;
import java.util.List;

/* JADX INFO: renamed from: N.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CaptureNode_In.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0896b extends C0912s.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Size f4776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<Integer> f4778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4779i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC1416c0 f4780j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final E f4781k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final W.i<I> f4782l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final W.i<O.a> f4783m;

    public C0896b(Size size, int i10, List<Integer> list, boolean z10, InterfaceC1416c0 interfaceC1416c0, E e10, W.i<I> iVar, W.i<O.a> iVar2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f4776f = size;
        this.f4777g = i10;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.f4778h = list;
        this.f4779i = z10;
        this.f4780j = interfaceC1416c0;
        this.f4781k = e10;
        if (iVar == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f4782l = iVar;
        if (iVar2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.f4783m = iVar2;
    }

    @Override // N.C0912s.b
    public final W.i<O.a> a() {
        return this.f4783m;
    }

    @Override // N.C0912s.b
    public final InterfaceC1416c0 b() {
        return this.f4780j;
    }

    @Override // N.C0912s.b
    public final int c() {
        return this.f4777g;
    }

    @Override // N.C0912s.b
    public final List<Integer> d() {
        return this.f4778h;
    }

    @Override // N.C0912s.b
    public final E e() {
        return this.f4781k;
    }

    public final boolean equals(Object obj) {
        InterfaceC1416c0 interfaceC1416c0;
        E e10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0912s.b)) {
            return false;
        }
        C0912s.b bVar = (C0912s.b) obj;
        return this.f4776f.equals(bVar.g()) && this.f4777g == bVar.c() && this.f4778h.equals(bVar.d()) && this.f4779i == bVar.h() && ((interfaceC1416c0 = this.f4780j) != null ? interfaceC1416c0.equals(bVar.b()) : bVar.b() == null) && ((e10 = this.f4781k) != null ? e10.equals(bVar.e()) : bVar.e() == null) && this.f4782l.equals(bVar.f()) && this.f4783m.equals(bVar.a());
    }

    @Override // N.C0912s.b
    public final W.i<I> f() {
        return this.f4782l;
    }

    @Override // N.C0912s.b
    public final Size g() {
        return this.f4776f;
    }

    @Override // N.C0912s.b
    public final boolean h() {
        return this.f4779i;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f4776f.hashCode() ^ 1000003) * 1000003) ^ this.f4777g) * 1000003) ^ this.f4778h.hashCode()) * 1000003) ^ (this.f4779i ? 1231 : 1237)) * 1000003;
        InterfaceC1416c0 interfaceC1416c0 = this.f4780j;
        int iHashCode2 = (iHashCode ^ (interfaceC1416c0 == null ? 0 : interfaceC1416c0.hashCode())) * 1000003;
        E e10 = this.f4781k;
        return ((((iHashCode2 ^ (e10 != null ? e10.hashCode() : 0)) * 1000003) ^ this.f4782l.hashCode()) * 1000003) ^ this.f4783m.hashCode();
    }

    public final String toString() {
        return "In{size=" + this.f4776f + ", inputFormat=" + this.f4777g + ", outputFormats=" + this.f4778h + ", virtualCamera=" + this.f4779i + ", imageReaderProxyProvider=" + this.f4780j + ", postviewSettings=" + this.f4781k + ", requestEdge=" + this.f4782l + ", errorEdge=" + this.f4783m + "}";
    }
}
