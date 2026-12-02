package com.huawei.hms.scankit.p;

/* compiled from: Detector.java */
/* loaded from: classes5.dex */
public final class d2 {
    private final s a;
    private final j8 b;

    public d2(s sVar) throws a {
        this.a = sVar;
        this.b = new j8(sVar);
    }

    private u6[] b(u6[] u6VarArr) {
        u6 u6Var = u6VarArr[0];
        u6 u6Var2 = u6VarArr[1];
        u6 u6Var3 = u6VarArr[3];
        u6 u6Var4 = u6VarArr[2];
        int a = a(u6Var, u6Var2);
        int a2 = a(u6Var2, u6Var3);
        int a3 = a(u6Var3, u6Var4);
        int a4 = a(u6Var4, u6Var);
        u6[] u6VarArr2 = {u6Var4, u6Var, u6Var2, u6Var3};
        if (a > a2) {
            u6VarArr2[0] = u6Var;
            u6VarArr2[1] = u6Var2;
            u6VarArr2[2] = u6Var3;
            u6VarArr2[3] = u6Var4;
            a = a2;
        }
        if (a > a3) {
            u6VarArr2[0] = u6Var2;
            u6VarArr2[1] = u6Var3;
            u6VarArr2[2] = u6Var4;
            u6VarArr2[3] = u6Var;
        } else {
            a3 = a;
        }
        if (a3 > a4) {
            u6VarArr2[0] = u6Var3;
            u6VarArr2[1] = u6Var4;
            u6VarArr2[2] = u6Var;
            u6VarArr2[3] = u6Var2;
        }
        return u6VarArr2;
    }

    private u6[] c(u6[] u6VarArr) {
        u6 u6Var = u6VarArr[0];
        u6 u6Var2 = u6VarArr[1];
        u6 u6Var3 = u6VarArr[2];
        u6 u6Var4 = u6VarArr[3];
        int a = (a(u6Var, u6Var4) + 1) * 4;
        if (a(a(u6Var2, u6Var3, a), u6Var) < a(a(u6Var3, u6Var2, a), u6Var4)) {
            u6VarArr[0] = u6Var;
            u6VarArr[1] = u6Var2;
            u6VarArr[2] = u6Var3;
            u6VarArr[3] = u6Var4;
        } else {
            u6VarArr[0] = u6Var2;
            u6VarArr[1] = u6Var3;
            u6VarArr[2] = u6Var4;
            u6VarArr[3] = u6Var;
        }
        return u6VarArr;
    }

    private u6[] d(u6[] u6VarArr) {
        u6 u6Var = u6VarArr[0];
        u6 u6Var2 = u6VarArr[1];
        u6 u6Var3 = u6VarArr[2];
        u6 u6Var4 = u6VarArr[3];
        int a = a(u6Var, u6Var4) + 1;
        u6 a2 = a(u6Var, u6Var2, (a(u6Var3, u6Var4) + 1) * 4);
        u6 a3 = a(u6Var3, u6Var2, a * 4);
        int a4 = a(a2, u6Var4);
        int i = a4 + 1;
        int a5 = a(a3, u6Var4);
        int i2 = a5 + 1;
        if ((i & 1) == 1) {
            i = a4 + 2;
        }
        if ((i2 & 1) == 1) {
            i2 = a5 + 2;
        }
        float b = (((u6Var.b() + u6Var2.b()) + u6Var3.b()) + u6Var4.b()) / 4.0f;
        float c = (((u6Var.c() + u6Var2.c()) + u6Var3.c()) + u6Var4.c()) / 4.0f;
        u6 a6 = a(u6Var, b, c);
        u6 a7 = a(u6Var2, b, c);
        u6 a8 = a(u6Var3, b, c);
        u6 a9 = a(u6Var4, b, c);
        int i3 = i2 * 4;
        int i4 = i * 4;
        return new u6[]{a(a(a6, a7, i3), a9, i4), a(a(a7, a6, i3), a8, i4), a(a(a8, a9, i3), a7, i4), a(a(a9, a8, i3), a6, i4)};
    }

    public j2 a() throws a {
        int i;
        int i2;
        u6[] c = c(b(this.b.a()));
        u6 a = a(c);
        c[3] = a;
        if (a != null) {
            u6[] d = d(c);
            u6 u6Var = d[0];
            u6 u6Var2 = d[1];
            u6 u6Var3 = d[2];
            u6 u6Var4 = d[3];
            int a2 = a(u6Var, u6Var4);
            int i3 = a2 + 1;
            int a3 = a(u6Var3, u6Var4);
            int i4 = a3 + 1;
            if ((i3 & 1) == 1) {
                i3 = a2 + 2;
            }
            if ((i4 & 1) == 1) {
                i4 = a3 + 2;
            }
            if (i3 * 4 >= i4 * 7 || i4 * 4 >= i3 * 7) {
                i = i3;
                i2 = i4;
            } else {
                i = Math.max(i3, i4);
                i2 = i;
            }
            return new j2(a(this.a, u6Var, u6Var2, u6Var3, u6Var4, i, i2), new u6[]{u6Var, u6Var2, u6Var3, u6Var4});
        }
        throw a.a();
    }

    private static u6 a(u6 u6Var, u6 u6Var2, int i) {
        float f = i + 1;
        return new u6(u6Var.b() + ((u6Var2.b() - u6Var.b()) / f), u6Var.c() + ((u6Var2.c() - u6Var.c()) / f));
    }

    private static u6 a(u6 u6Var, float f, float f2) {
        float b = u6Var.b();
        float c = u6Var.c();
        return new u6(b < f ? b - 1.0f : b + 1.0f, c < f2 ? c - 1.0f : c + 1.0f);
    }

    private u6 a(u6[] u6VarArr) {
        u6 u6Var = u6VarArr[0];
        u6 u6Var2 = u6VarArr[1];
        u6 u6Var3 = u6VarArr[2];
        u6 u6Var4 = u6VarArr[3];
        int a = a(u6Var, u6Var4);
        u6 a2 = a(u6Var, u6Var2, (a(u6Var2, u6Var4) + 1) * 4);
        u6 a3 = a(u6Var3, u6Var2, (a + 1) * 4);
        int a4 = a(a2, u6Var4);
        int a5 = a(a3, u6Var4);
        float f = a4 + 1;
        u6 u6Var5 = new u6(u6Var4.b() + ((u6Var3.b() - u6Var2.b()) / f), u6Var4.c() + ((u6Var3.c() - u6Var2.c()) / f));
        float f2 = a5 + 1;
        u6 u6Var6 = new u6(u6Var4.b() + ((u6Var.b() - u6Var2.b()) / f2), u6Var4.c() + ((u6Var.c() - u6Var2.c()) / f2));
        if (a(u6Var5)) {
            return (a(u6Var6) && a(a2, u6Var5) + a(a3, u6Var5) <= a(a2, u6Var6) + a(a3, u6Var6)) ? u6Var6 : u6Var5;
        }
        if (a(u6Var6)) {
            return u6Var6;
        }
        return null;
    }

    private boolean a(u6 u6Var) {
        return u6Var.b() >= 0.0f && u6Var.b() < ((float) this.a.e()) && u6Var.c() > 0.0f && u6Var.c() < ((float) this.a.c());
    }

    private static s a(s sVar, u6 u6Var, u6 u6Var2, u6 u6Var3, u6 u6Var4, int i, int i2) throws a {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return s3.a().a(sVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, u6Var.b(), u6Var.c(), u6Var4.b(), u6Var4.c(), u6Var3.b(), u6Var3.c(), u6Var2.b(), u6Var2.c());
    }

    private int a(u6 u6Var, u6 u6Var2) {
        int i;
        boolean z;
        d2 d2Var = this;
        int b = (int) u6Var.b();
        int c = (int) u6Var.c();
        int b2 = (int) u6Var2.b();
        int c2 = (int) u6Var2.c();
        boolean z2 = Math.abs(c2 - c) > Math.abs(b2 - b);
        if (!z2) {
            c = b;
            b = c;
            c2 = b2;
            b2 = c2;
        }
        int abs = Math.abs(c2 - c);
        int abs2 = Math.abs(b2 - b);
        int i2 = (-abs) / 2;
        int i3 = b < b2 ? 1 : -1;
        int i4 = c < c2 ? 1 : -1;
        boolean b3 = d2Var.a.b(z2 ? b : c, z2 ? c : b);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (c != c2) {
            boolean b4 = d2Var.a.b(z2 ? b : c, z2 ? c : b);
            i5++;
            if (b4 != b3) {
                i = c2;
                z = z2;
                if (i5 > Math.ceil(i6 / 1.5d)) {
                    i7++;
                    i6 -= (i6 - i5) / i7;
                    b3 = b4;
                    i5 = 0;
                }
            } else {
                i = c2;
                z = z2;
            }
            i2 += abs2;
            if (i2 > 0) {
                if (b == b2) {
                    break;
                }
                b += i3;
                i2 -= abs;
            }
            c += i4;
            d2Var = this;
            z2 = z;
            c2 = i;
        }
        return i7;
    }
}
