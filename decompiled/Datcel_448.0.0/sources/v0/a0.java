package v0;

import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f16865d = new a0(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f16866a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16867b;

    /* renamed from: c, reason: collision with root package name */
    public final float f16868c;

    static {
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
        AbstractC1527v.F(3);
    }

    public a0(int i9, int i10) {
        this(1.0f, i9, i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            if (this.f16866a == a0Var.f16866a && this.f16867b == a0Var.f16867b && this.f16868c == a0Var.f16868c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f16868c) + ((((217 + this.f16866a) * 31) + this.f16867b) * 31);
    }

    public a0(float f9, int i9, int i10) {
        this.f16866a = i9;
        this.f16867b = i10;
        this.f16868c = f9;
    }
}
