package r1;

import D3.c;
import s8.k;
import u7.AbstractC1330t;
import v0.C1383z;
import v0.InterfaceC1339B;

/* renamed from: r1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1186a implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final String f15666a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15667b;

    public C1186a(String str, String str2) {
        this.f15666a = k.w(str);
        this.f15667b = str2;
    }

    @Override // v0.InterfaceC1339B
    public final void c(C1383z c1383z) {
        String str;
        String str2 = this.f15666a;
        str2.getClass();
        str = this.f15667b;
        switch (str2) {
            case "TOTALTRACKS":
                Integer c02 = c.c0(str);
                if (c02 != null) {
                    c1383z.f17025i = c02;
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer c03 = c.c0(str);
                if (c03 != null) {
                    c1383z.f17036v = c03;
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer c04 = c.c0(str);
                if (c04 != null) {
                    c1383z.f17024h = c04;
                    break;
                }
                break;
            case "ALBUM":
                c1383z.f17019c = str;
                break;
            case "GENRE":
                c1383z.f17037w = str;
                break;
            case "TITLE":
                c1383z.f17017a = str;
                break;
            case "DESCRIPTION":
                c1383z.f17021e = str;
                break;
            case "DISCNUMBER":
                Integer c05 = c.c0(str);
                if (c05 != null) {
                    c1383z.f17035u = c05;
                    break;
                }
                break;
            case "ALBUMARTIST":
                c1383z.f17020d = str;
                break;
            case "ARTIST":
                c1383z.f17018b = str;
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1186a.class == obj.getClass()) {
            C1186a c1186a = (C1186a) obj;
            if (this.f15666a.equals(c1186a.f15666a) && this.f15667b.equals(c1186a.f15667b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f15667b.hashCode() + AbstractC1330t.a(527, 31, this.f15666a);
    }

    public final String toString() {
        return "VC: " + this.f15666a + "=" + this.f15667b;
    }
}
