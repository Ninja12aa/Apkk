package com.huawei.hms.scankit.p;

/* compiled from: BoundingBox.java */
/* loaded from: classes5.dex */
final class a0 {
    private final s a;
    private final u6 b;
    private final u6 c;
    private final u6 d;
    private final u6 e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(s sVar, u6 u6Var, u6 u6Var2, u6 u6Var3, u6 u6Var4) throws a {
        boolean z = u6Var == null || u6Var2 == null;
        boolean z2 = u6Var3 == null || u6Var4 == null;
        if (z && z2) {
            throw a.a();
        }
        if (z) {
            u6Var = new u6(0.0f, u6Var3.c());
            u6Var2 = new u6(0.0f, u6Var4.c());
        } else if (z2) {
            u6Var3 = new u6(sVar.e() - 1, u6Var.c());
            u6Var4 = new u6(sVar.e() - 1, u6Var2.c());
        }
        this.a = sVar;
        this.b = u6Var;
        this.c = u6Var2;
        this.d = u6Var3;
        this.e = u6Var4;
        this.f = (int) Math.min(u6Var.b(), u6Var2.b());
        this.g = (int) Math.max(u6Var3.b(), u6Var4.b());
        this.h = (int) Math.min(u6Var.c(), u6Var3.c());
        this.i = (int) Math.max(u6Var2.c(), u6Var4.c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a0 a(a0 a0Var, a0 a0Var2) throws a {
        return a0Var == null ? a0Var2 : a0Var2 == null ? a0Var : new a0(a0Var.a, a0Var.b, a0Var.c, a0Var2.d, a0Var2.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u6 b() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u6 g() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u6 h() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a0 a(int i, int i2, boolean z) throws a {
        u6 u6Var;
        u6 u6Var2;
        u6 u6Var3;
        u6 u6Var4;
        u6 u6Var5 = this.b;
        u6 u6Var6 = this.c;
        u6 u6Var7 = this.d;
        u6 u6Var8 = this.e;
        if (i > 0) {
            u6 u6Var9 = z ? u6Var5 : u6Var7;
            int c = ((int) u6Var9.c()) - i;
            if (c < 0) {
                c = 0;
            }
            u6 u6Var10 = new u6(u6Var9.b(), c);
            if (!z) {
                u6Var2 = u6Var10;
                u6Var = u6Var5;
                if (i2 <= 0) {
                    u6 u6Var11 = z ? this.c : this.e;
                    int c2 = ((int) u6Var11.c()) + i2;
                    if (c2 >= this.a.c()) {
                        c2 = this.a.c() - 1;
                    }
                    u6 u6Var12 = new u6(u6Var11.b(), c2);
                    if (!z) {
                        u6Var4 = u6Var12;
                        u6Var3 = u6Var6;
                        return new a0(this.a, u6Var, u6Var3, u6Var2, u6Var4);
                    }
                    u6Var3 = u6Var12;
                } else {
                    u6Var3 = u6Var6;
                }
                u6Var4 = u6Var8;
                return new a0(this.a, u6Var, u6Var3, u6Var2, u6Var4);
            }
            u6Var = u6Var10;
        } else {
            u6Var = u6Var5;
        }
        u6Var2 = u6Var7;
        if (i2 <= 0) {
        }
        u6Var4 = u6Var8;
        return new a0(this.a, u6Var, u6Var3, u6Var2, u6Var4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(a0 a0Var) {
        this.a = a0Var.a;
        this.b = a0Var.g();
        this.c = a0Var.a();
        this.d = a0Var.h();
        this.e = a0Var.b();
        this.f = a0Var.e();
        this.g = a0Var.c();
        this.h = a0Var.f();
        this.i = a0Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u6 a() {
        return this.c;
    }
}
