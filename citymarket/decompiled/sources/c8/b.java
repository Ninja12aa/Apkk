package c8;

import aa.k;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final int f5789a;

    /* renamed from: b, reason: collision with root package name */
    private final c f5790b;

    /* renamed from: c, reason: collision with root package name */
    private final k8.a f5791c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f5792d;

    public b(int i10, c cVar, k8.a aVar, boolean z10) {
        k.g(cVar, "lensPosition");
        k.g(aVar, "cameraOrientation");
        this.f5789a = i10;
        this.f5790b = cVar;
        this.f5791c = aVar;
        this.f5792d = z10;
    }

    public final int a() {
        return this.f5789a;
    }

    public final k8.a b() {
        return this.f5791c;
    }

    public final c c() {
        return this.f5790b;
    }

    public final boolean d() {
        return this.f5792d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5789a == bVar.f5789a && k.a(this.f5790b, bVar.f5790b) && k.a(this.f5791c, bVar.f5791c) && this.f5792d == bVar.f5792d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i10 = this.f5789a * 31;
        c cVar = this.f5790b;
        int hashCode = (i10 + (cVar != null ? cVar.hashCode() : 0)) * 31;
        k8.a aVar = this.f5791c;
        int hashCode2 = (hashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        boolean z10 = this.f5792d;
        int i11 = z10;
        if (z10 != 0) {
            i11 = 1;
        }
        return hashCode2 + i11;
    }

    public String toString() {
        return "Characteristics(cameraId=" + this.f5789a + ", lensPosition=" + this.f5790b + ", cameraOrientation=" + this.f5791c + ", isMirrored=" + this.f5792d + ")";
    }
}
