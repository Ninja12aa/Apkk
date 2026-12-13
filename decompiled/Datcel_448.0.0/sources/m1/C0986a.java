package m1;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1383z;
import v0.InterfaceC1339B;
import y0.C1521p;

/* renamed from: m1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0986a implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final int f14240a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14241b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14242c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14243d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14244e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14245f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14246g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f14247h;

    public C0986a(int i9, String str, String str2, int i10, int i11, int i12, int i13, byte[] bArr) {
        this.f14240a = i9;
        this.f14241b = str;
        this.f14242c = str2;
        this.f14243d = i10;
        this.f14244e = i11;
        this.f14245f = i12;
        this.f14246g = i13;
        this.f14247h = bArr;
    }

    public static C0986a d(C1521p c1521p) {
        int k2 = c1521p.k();
        String n2 = AbstractC1341D.n(c1521p.v(c1521p.k(), StandardCharsets.US_ASCII));
        String v9 = c1521p.v(c1521p.k(), StandardCharsets.UTF_8);
        int k8 = c1521p.k();
        int k9 = c1521p.k();
        int k10 = c1521p.k();
        int k11 = c1521p.k();
        int k12 = c1521p.k();
        byte[] bArr = new byte[k12];
        c1521p.i(bArr, 0, k12);
        return new C0986a(k2, n2, v9, k8, k9, k10, k11, bArr);
    }

    @Override // v0.InterfaceC1339B
    public final void c(C1383z c1383z) {
        c1383z.a(this.f14247h, this.f14240a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0986a.class == obj.getClass()) {
            C0986a c0986a = (C0986a) obj;
            if (this.f14240a == c0986a.f14240a && this.f14241b.equals(c0986a.f14241b) && this.f14242c.equals(c0986a.f14242c) && this.f14243d == c0986a.f14243d && this.f14244e == c0986a.f14244e && this.f14245f == c0986a.f14245f && this.f14246g == c0986a.f14246g && Arrays.equals(this.f14247h, c0986a.f14247h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f14247h) + ((((((((AbstractC1330t.a(AbstractC1330t.a((527 + this.f14240a) * 31, 31, this.f14241b), 31, this.f14242c) + this.f14243d) * 31) + this.f14244e) * 31) + this.f14245f) * 31) + this.f14246g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f14241b + ", description=" + this.f14242c;
    }
}
