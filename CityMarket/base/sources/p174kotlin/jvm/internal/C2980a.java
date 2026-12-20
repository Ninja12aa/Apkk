package p174kotlin.jvm.internal;

import java.io.Serializable;
import p183l7.i;

/* JADX INFO: renamed from: kotlin.jvm.internal.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdaptedFunctionReference.java */
/* JADX INFO: loaded from: classes3.dex */
public class C2980a implements InterfaceC2985n, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f31239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31244g;

    public C2980a(int i10, Class cls, String str, String str2, int i11) {
        this(i10, AbstractC2982f.NO_RECEIVER, cls, str, str2, i11);
    }

    public C2980a(int i10, Object obj, Class cls, String str, String str2, int i11) {
        this.f31238a = obj;
        this.f31239b = cls;
        this.f31240c = str;
        this.f31241d = str2;
        this.f31242e = (i11 & 1) == 1;
        this.f31243f = i10;
        this.f31244g = i11 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2980a)) {
            return false;
        }
        C2980a c2980a = (C2980a) obj;
        return this.f31242e == c2980a.f31242e && this.f31243f == c2980a.f31243f && this.f31244g == c2980a.f31244g && Intrinsics.a(this.f31238a, c2980a.f31238a) && Intrinsics.a(this.f31239b, c2980a.f31239b) && this.f31240c.equals(c2980a.f31240c) && this.f31241d.equals(c2980a.f31241d);
    }

    @Override // p174kotlin.jvm.internal.InterfaceC2985n
    public final int getArity() {
        return this.f31243f;
    }

    public final int hashCode() {
        Object obj = this.f31238a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f31239b;
        return ((((i.a(i.a((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31, 31, this.f31240c), 31, this.f31241d) + (this.f31242e ? 1231 : 1237)) * 31) + this.f31243f) * 31) + this.f31244g;
    }

    public final String toString() {
        return J.f31221a.h(this);
    }
}
