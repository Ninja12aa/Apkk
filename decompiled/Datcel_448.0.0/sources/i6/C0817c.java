package i6;

import V5.o;

/* renamed from: i6.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0817c {

    /* renamed from: a, reason: collision with root package name */
    public final int f12585a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f12586b;

    /* renamed from: c, reason: collision with root package name */
    public final o[] f12587c;

    public C0817c(int i9, int i10, int i11, int i12, int[] iArr) {
        this.f12585a = i9;
        this.f12586b = iArr;
        float f9 = i12;
        this.f12587c = new o[]{new o(i10, f9), new o(i11, f9)};
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0817c) && this.f12585a == ((C0817c) obj).f12585a;
    }

    public final int hashCode() {
        return this.f12585a;
    }
}
