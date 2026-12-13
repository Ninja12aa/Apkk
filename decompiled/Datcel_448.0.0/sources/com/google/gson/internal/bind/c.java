package com.google.gson.internal.bind;

import B.j;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class c extends U5.b {

    /* renamed from: G, reason: collision with root package name */
    public static final b f11176G = new b();

    /* renamed from: H, reason: collision with root package name */
    public static final Object f11177H = new Object();

    /* renamed from: C, reason: collision with root package name */
    public Object[] f11178C;

    /* renamed from: D, reason: collision with root package name */
    public int f11179D;

    /* renamed from: E, reason: collision with root package name */
    public String[] f11180E;

    /* renamed from: F, reason: collision with root package name */
    public int[] f11181F;

    @Override // U5.b
    public final void D() {
        int d4 = j.d(x());
        if (d4 == 1) {
            e();
            return;
        }
        if (d4 != 9) {
            if (d4 == 3) {
                f();
                return;
            }
            if (d4 == 4) {
                I(true);
                return;
            }
            K();
            int i9 = this.f11179D;
            if (i9 > 0) {
                int[] iArr = this.f11181F;
                int i10 = i9 - 1;
                iArr[i10] = iArr[i10] + 1;
            }
        }
    }

    public final void F(int i9) {
        if (x() == i9) {
            return;
        }
        throw new IllegalStateException("Expected " + U4.e.r(i9) + " but was " + U4.e.r(x()) + H());
    }

    public final String G(boolean z8) {
        StringBuilder sb = new StringBuilder("$");
        int i9 = 0;
        while (true) {
            int i10 = this.f11179D;
            if (i9 >= i10) {
                return sb.toString();
            }
            Object[] objArr = this.f11178C;
            Object obj = objArr[i9];
            if (obj instanceof com.google.gson.b) {
                i9++;
                if (i9 < i10 && (objArr[i9] instanceof Iterator)) {
                    int i11 = this.f11181F[i9];
                    if (z8 && i11 > 0 && (i9 == i10 - 1 || i9 == i10 - 2)) {
                        i11--;
                    }
                    sb.append('[');
                    sb.append(i11);
                    sb.append(']');
                }
            } else if ((obj instanceof com.google.gson.h) && (i9 = i9 + 1) < i10 && (objArr[i9] instanceof Iterator)) {
                sb.append('.');
                String str = this.f11180E[i9];
                if (str != null) {
                    sb.append(str);
                }
            }
            i9++;
        }
    }

    public final String H() {
        return " at path " + G(false);
    }

    public final String I(boolean z8) {
        F(5);
        Map.Entry entry = (Map.Entry) ((Iterator) J()).next();
        String str = (String) entry.getKey();
        this.f11180E[this.f11179D - 1] = z8 ? "<skipped>" : str;
        L(entry.getValue());
        return str;
    }

    public final Object J() {
        return this.f11178C[this.f11179D - 1];
    }

    public final Object K() {
        Object[] objArr = this.f11178C;
        int i9 = this.f11179D - 1;
        this.f11179D = i9;
        Object obj = objArr[i9];
        objArr[i9] = null;
        return obj;
    }

    public final void L(Object obj) {
        int i9 = this.f11179D;
        Object[] objArr = this.f11178C;
        if (i9 == objArr.length) {
            int i10 = i9 * 2;
            this.f11178C = Arrays.copyOf(objArr, i10);
            this.f11181F = Arrays.copyOf(this.f11181F, i10);
            this.f11180E = (String[]) Arrays.copyOf(this.f11180E, i10);
        }
        Object[] objArr2 = this.f11178C;
        int i11 = this.f11179D;
        this.f11179D = i11 + 1;
        objArr2[i11] = obj;
    }

    @Override // U5.b
    public final void a() {
        F(1);
        L(((com.google.gson.b) J()).f11105a.iterator());
        this.f11181F[this.f11179D - 1] = 0;
    }

    @Override // U5.b
    public final void b() {
        F(3);
        L(((com.google.gson.internal.h) ((com.google.gson.h) J()).f11107a.entrySet()).iterator());
    }

    @Override // U5.b, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11178C = new Object[]{f11177H};
        this.f11179D = 1;
    }

    @Override // U5.b
    public final void e() {
        F(2);
        K();
        K();
        int i9 = this.f11179D;
        if (i9 > 0) {
            int[] iArr = this.f11181F;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
    }

    @Override // U5.b
    public final void f() {
        F(4);
        this.f11180E[this.f11179D - 1] = null;
        K();
        K();
        int i9 = this.f11179D;
        if (i9 > 0) {
            int[] iArr = this.f11181F;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
    }

    @Override // U5.b
    public final String h() {
        return G(false);
    }

    @Override // U5.b
    public final String j() {
        return G(true);
    }

    @Override // U5.b
    public final boolean k() {
        int x8 = x();
        return (x8 == 4 || x8 == 2 || x8 == 10) ? false : true;
    }

    @Override // U5.b
    public final boolean n() {
        F(8);
        boolean i9 = ((com.google.gson.j) K()).i();
        int i10 = this.f11179D;
        if (i10 > 0) {
            int[] iArr = this.f11181F;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return i9;
    }

    @Override // U5.b
    public final double o() {
        int x8 = x();
        if (x8 != 7 && x8 != 6) {
            throw new IllegalStateException("Expected " + U4.e.r(7) + " but was " + U4.e.r(x8) + H());
        }
        com.google.gson.j jVar = (com.google.gson.j) J();
        double doubleValue = jVar.f11271a instanceof Number ? jVar.w().doubleValue() : Double.parseDouble(jVar.v());
        if (!this.f6814b && (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue))) {
            throw new U5.d("JSON forbids NaN and infinities: " + doubleValue);
        }
        K();
        int i9 = this.f11179D;
        if (i9 > 0) {
            int[] iArr = this.f11181F;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return doubleValue;
    }

    @Override // U5.b
    public final int p() {
        int x8 = x();
        if (x8 != 7 && x8 != 6) {
            throw new IllegalStateException("Expected " + U4.e.r(7) + " but was " + U4.e.r(x8) + H());
        }
        com.google.gson.j jVar = (com.google.gson.j) J();
        int intValue = jVar.f11271a instanceof Number ? jVar.w().intValue() : Integer.parseInt(jVar.v());
        K();
        int i9 = this.f11179D;
        if (i9 > 0) {
            int[] iArr = this.f11181F;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return intValue;
    }

    @Override // U5.b
    public final long q() {
        int x8 = x();
        if (x8 != 7 && x8 != 6) {
            throw new IllegalStateException("Expected " + U4.e.r(7) + " but was " + U4.e.r(x8) + H());
        }
        com.google.gson.j jVar = (com.google.gson.j) J();
        long longValue = jVar.f11271a instanceof Number ? jVar.w().longValue() : Long.parseLong(jVar.v());
        K();
        int i9 = this.f11179D;
        if (i9 > 0) {
            int[] iArr = this.f11181F;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return longValue;
    }

    @Override // U5.b
    public final String r() {
        return I(false);
    }

    @Override // U5.b
    public final void t() {
        F(9);
        K();
        int i9 = this.f11179D;
        if (i9 > 0) {
            int[] iArr = this.f11181F;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
    }

    @Override // U5.b
    public final String toString() {
        return c.class.getSimpleName() + H();
    }

    @Override // U5.b
    public final String v() {
        int x8 = x();
        if (x8 != 6 && x8 != 7) {
            throw new IllegalStateException("Expected " + U4.e.r(6) + " but was " + U4.e.r(x8) + H());
        }
        String v9 = ((com.google.gson.j) K()).v();
        int i9 = this.f11179D;
        if (i9 > 0) {
            int[] iArr = this.f11181F;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return v9;
    }

    @Override // U5.b
    public final int x() {
        if (this.f11179D == 0) {
            return 10;
        }
        Object J8 = J();
        if (J8 instanceof Iterator) {
            boolean z8 = this.f11178C[this.f11179D - 2] instanceof com.google.gson.h;
            Iterator it = (Iterator) J8;
            if (!it.hasNext()) {
                return z8 ? 4 : 2;
            }
            if (z8) {
                return 5;
            }
            L(it.next());
            return x();
        }
        if (J8 instanceof com.google.gson.h) {
            return 3;
        }
        if (J8 instanceof com.google.gson.b) {
            return 1;
        }
        if (J8 instanceof com.google.gson.j) {
            Serializable serializable = ((com.google.gson.j) J8).f11271a;
            if (serializable instanceof String) {
                return 6;
            }
            if (serializable instanceof Boolean) {
                return 8;
            }
            if (serializable instanceof Number) {
                return 7;
            }
            throw new AssertionError();
        }
        if (J8 instanceof com.google.gson.g) {
            return 9;
        }
        if (J8 == f11177H) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new U5.d("Custom JsonElement subclass " + J8.getClass().getName() + " is not supported");
    }
}
