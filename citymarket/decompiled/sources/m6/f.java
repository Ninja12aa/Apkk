package m6;

import h2.u0;
import h2.z;
import java.sql.SQLException;

/* loaded from: classes.dex */
public class f extends g implements n {

    /* renamed from: l, reason: collision with root package name */
    static Object f31120l = new Object();

    /* renamed from: k, reason: collision with root package name */
    protected q f31121k;

    public f(u0 u0Var, int i10, q qVar, Object[] objArr) {
        super(u0Var, i10);
        this.f31121k = qVar;
        this.f31125d = qVar.a();
        n(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d7 A[LOOP:1: B:29:0x0067->B:66:0x01d7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b1 A[ADDED_TO_REGION, EDGE_INSN: B:83:0x01b1->B:64:0x01b1 BREAK  A[LOOP:4: B:56:0x00e9->B:81:0x01ad], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m(int i10, Object[] objArr, boolean z10) {
        byte b10;
        b bVar = this.f31125d[i10];
        if (h2.c.b().c() && (bVar instanceof k) && z.d(bVar.f31102b)) {
            return;
        }
        n6.a k10 = k();
        int i11 = k10 == null ? 1 : k10.E;
        byte b11 = 3;
        Object[] objArr2 = null;
        byte[] bArr = null;
        if (z10) {
            do {
                this.f31123b.f30175b.f28477e = (byte) 3;
                try {
                    bArr = bVar.g(i10, this, j(), objArr);
                } catch (SQLException e10) {
                    i.b(this.f31129h, e10, this.f31123b, this.f31124c, this.f31121k, this.f31125d[i10]);
                }
            } while (this.f31123b.f30175b.f28477e == 1);
        }
        if (this.f31123b.f30175b.f28477e == 0) {
            this.f31131j = null;
            return;
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (objArr != null) {
                while (true) {
                    this.f31123b.f30175b.f28477e = b11;
                    if (bArr != null) {
                        try {
                            Object[] objArr3 = new Object[objArr.length + bArr.length];
                            for (int i14 = 0; i14 < bArr.length; i14++) {
                                objArr3[i14] = new Byte(bArr[i14]);
                            }
                            System.arraycopy(objArr, i12, objArr3, bArr.length, objArr.length);
                            try {
                                this.f31121k.f(i10, (p) bVar.f31106f, objArr3);
                            } catch (Exception e11) {
                                System.err.println("Set dynamic parameters warning " + e11.getMessage());
                            }
                        } catch (SQLException e12) {
                            i.b(this.f31129h, e12, this.f31123b, this.f31124c, this.f31121k, this.f31125d[i10]);
                        }
                    } else {
                        this.f31121k.f(i10, (p) bVar.f31106f, objArr);
                    }
                    if (this.f31123b.f30175b.f28477e != 1) {
                        break;
                    } else {
                        i12 = 0;
                    }
                }
            }
            if (this.f31123b.f30175b.f28477e == 0) {
                this.f31131j = objArr2;
                return;
            }
            int i15 = 0;
            boolean z11 = false;
            while (true) {
                this.f31123b.f30175b.f28477e = b11;
                bVar.f31101a = 0;
                try {
                    bVar.f(this, j());
                } catch (SQLException e13) {
                    if (j().f31636n.g(e13)) {
                        try {
                            h().c();
                            f(i10, objArr);
                            return;
                        } catch (SQLException e14) {
                            i.b(this.f31129h, e14, this.f31123b, this.f31124c, this.f31121k, this.f31125d[i10]);
                            if (j().f31636n.n(e13)) {
                            }
                            if (i13 >= 2) {
                            }
                            i.b(this.f31129h, e13, this.f31123b, this.f31124c, this.f31121k, this.f31125d[i10]);
                            i15++;
                            b10 = this.f31123b.f30175b.f28477e;
                            if (b10 != 1) {
                                break;
                            } else {
                                break;
                            }
                            i13++;
                            if (z11) {
                                if (b10 == 0) {
                                    this.f31131j = null;
                                    return;
                                }
                                if ((bVar instanceof k) && bVar.f31101a != 103) {
                                    e(i10);
                                    if (bVar.f31101a == 101) {
                                        ((k) bVar).h();
                                    }
                                }
                                this.f31131j = null;
                                return;
                            }
                            b11 = 3;
                            objArr2 = null;
                            i12 = 0;
                        }
                    }
                    if (j().f31636n.n(e13)) {
                        try {
                            h().b(bVar);
                            f(i10, objArr);
                            return;
                        } catch (SQLException e15) {
                            i.b(this.f31129h, e15, this.f31123b, this.f31124c, this.f31121k, this.f31125d[i10]);
                            if (i13 >= 2) {
                            }
                            i.b(this.f31129h, e13, this.f31123b, this.f31124c, this.f31121k, this.f31125d[i10]);
                            i15++;
                            b10 = this.f31123b.f30175b.f28477e;
                            if (b10 != 1) {
                            }
                            i13++;
                            if (z11) {
                            }
                        }
                    }
                    if (i13 >= 2 && (bVar instanceof w) && ((w) bVar).h()) {
                        try {
                            bVar.f31106f.clearParameters();
                        } catch (SQLException e16) {
                            i.b(this.f31129h, e16, this.f31123b, this.f31124c, this.f31121k, this.f31125d[i10]);
                        }
                        z11 = true;
                    } else {
                        i.b(this.f31129h, e13, this.f31123b, this.f31124c, this.f31121k, this.f31125d[i10]);
                    }
                }
                i15++;
                b10 = this.f31123b.f30175b.f28477e;
                if (b10 != 1 || (i11 != 0 && i15 >= i11)) {
                    break;
                } else {
                    b11 = 3;
                }
            }
            b11 = 3;
            objArr2 = null;
            i12 = 0;
        }
    }

    private void n(Object[] objArr) {
        int i10 = 0;
        while (true) {
            b[] bVarArr = this.f31125d;
            if (i10 >= bVarArr.length) {
                return;
            }
            b bVar = bVarArr[i10];
            if (bVar instanceof k) {
                ((k) bVar).k((Object[]) objArr[i10]);
            }
            i10++;
        }
    }

    @Override // m6.n
    public int a(int i10) {
        b bVar = this.f31125d[i10];
        if (h2.c.b().c() && (bVar instanceof k) && z.d(bVar.f31102b)) {
            return 101;
        }
        return bVar.f31101a;
    }

    @Override // m6.n
    public void b(int i10) {
        f(i10, null);
    }

    @Override // m6.n
    public void c(int i10) {
        b bVar = this.f31125d[i10];
        if (h2.c.b().c() && (bVar instanceof k) && z.d(bVar.f31102b)) {
            return;
        }
        n6.a k10 = k();
        int i11 = k10 == null ? 1 : k10.E;
        while (true) {
            this.f31123b.f30175b.f28477e = (byte) 3;
            try {
                bVar.a();
            } catch (SQLException e10) {
                i.b(this.f31129h, e10, this.f31123b, this.f31124c, this.f31121k, this.f31125d[i10]);
            }
            if (this.f31123b.f30175b.f28477e != 1 || (i11 != 0 && i11 <= 0)) {
                break;
            }
        }
        if (h2.c.b().c() && (bVar instanceof k)) {
            z.a(bVar.f31102b);
        }
    }

    @Override // m6.n
    public String d() {
        this.f31123b.f30175b.f28477e = (byte) 3;
        try {
            return h().getUserName();
        } catch (SQLException e10) {
            k kVar = new k("userId", "userId", false, 16, false, i(), 1, 0, true);
            kVar.f31101a = 999;
            i.b(this.f31129h, e10, this.f31123b, this.f31124c, this.f31121k, kVar);
            return "";
        }
    }

    @Override // m6.n
    public void e(int i10) {
        k kVar = (k) this.f31125d[i10];
        n6.a k10 = k();
        int i11 = k10 == null ? 1 : k10.E;
        int i12 = 0;
        while (true) {
            this.f31123b.f30175b.f28477e = (byte) 3;
            try {
                if (kVar.f31137j == null || !kVar.j(this.f31126e)) {
                    kVar.f31101a = 101;
                } else if (kVar.f31101a == 0) {
                    this.f31121k.b(i10, kVar.f31137j, kVar.f31136i);
                }
            } catch (SQLException e10) {
                i.b(this.f31129h, e10, this.f31123b, this.f31124c, this.f31121k, this.f31125d[i10]);
            }
            i12++;
            if (this.f31123b.f30175b.f28477e != 1) {
                return;
            }
            if (i11 != 0 && i12 >= i11) {
                return;
            }
        }
    }

    @Override // m6.n
    public synchronized void f(int i10, Object[] objArr) {
        m(i10, objArr, true);
    }

    @Override // k6.b
    public m i() {
        return this.f31121k;
    }
}
