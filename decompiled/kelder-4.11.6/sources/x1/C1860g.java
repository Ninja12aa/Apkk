package x1;

import java.util.Arrays;
import java.util.List;

/* renamed from: x1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1860g {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1855b f12522a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f12523b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12524c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12525d;

    /* renamed from: e, reason: collision with root package name */
    public final List f12526e;

    /* renamed from: f, reason: collision with root package name */
    public final H f12527f;

    /* renamed from: g, reason: collision with root package name */
    public final EnumC1861h f12528g;

    public C1860g(EnumC1855b enumC1855b, byte[] bArr, long j, long j6, List list, H h6, EnumC1861h enumC1861h) {
        this.f12522a = enumC1855b;
        this.f12523b = bArr;
        this.f12524c = j;
        this.f12525d = j6;
        this.f12526e = list;
        this.f12527f = h6;
        this.f12528g = enumC1861h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1860g)) {
            return false;
        }
        C1860g c1860g = (C1860g) obj;
        return this.f12522a == c1860g.f12522a && kotlin.jvm.internal.l.a(this.f12523b, c1860g.f12523b) && this.f12524c == c1860g.f12524c && this.f12525d == c1860g.f12525d && kotlin.jvm.internal.l.a(this.f12526e, c1860g.f12526e) && kotlin.jvm.internal.l.a(this.f12527f, c1860g.f12527f) && this.f12528g == c1860g.f12528g;
    }

    public final int hashCode() {
        int hashCode = this.f12522a.hashCode() * 31;
        byte[] bArr = this.f12523b;
        int hashCode2 = (Long.hashCode(this.f12525d) + ((Long.hashCode(this.f12524c) + ((hashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31)) * 31)) * 31;
        List list = this.f12526e;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        H h6 = this.f12527f;
        int hashCode4 = (hashCode3 + (h6 == null ? 0 : h6.hashCode())) * 31;
        EnumC1861h enumC1861h = this.f12528g;
        return hashCode4 + (enumC1861h != null ? enumC1861h.hashCode() : 0);
    }

    public final String toString() {
        return "AnalysisImageWrapper(format=" + this.f12522a + ", bytes=" + Arrays.toString(this.f12523b) + ", width=" + this.f12524c + ", height=" + this.f12525d + ", planes=" + this.f12526e + ", cropRect=" + this.f12527f + ", rotation=" + this.f12528g + ')';
    }
}
