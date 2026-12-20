package yb;

import java.util.Vector;

/* loaded from: classes3.dex */
public class j implements h {

    /* renamed from: a, reason: collision with root package name */
    private static final Vector f36676a = new Vector(0);

    @Override // yb.h
    public int[] a(int[] iArr) {
        return null;
    }

    @Override // yb.h
    public Vector b(int[] iArr) {
        return f36676a;
    }

    @Override // yb.h
    public boolean c(int[] iArr) {
        return iArr[0] >= 0;
    }

    @Override // yb.h
    public boolean d() {
        return false;
    }

    @Override // yb.h
    public boolean e(wb.h hVar) {
        return false;
    }

    @Override // yb.h
    public int[] f() {
        return new int[]{0};
    }

    @Override // yb.h
    public String g(int i10) {
        return null;
    }

    @Override // yb.h
    public Object h(ic.c cVar, int[] iArr, wb.h hVar) {
        if (iArr[0] < 0) {
            iArr[0] = -2;
            return null;
        }
        iArr[0] = -1;
        return null;
    }
}
