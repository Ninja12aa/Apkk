package ub;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class a extends d {

    /* renamed from: l, reason: collision with root package name */
    private boolean f34534l = true;

    /* renamed from: m, reason: collision with root package name */
    private boolean f34535m = true;

    @Override // ub.d
    public Iterator a() {
        if (this.f34534l) {
            return super.a();
        }
        return null;
    }

    @Override // ub.d, org.apache.xerces.impl.dv.i
    public boolean b(String str) {
        if (this.f34535m) {
            return super.b(str);
        }
        return true;
    }

    @Override // ub.d, org.apache.xerces.impl.dv.i
    public void c(String str) {
        if (this.f34534l) {
            super.c(str);
        }
    }

    @Override // ub.d, org.apache.xerces.impl.dv.i
    public void e(String str) {
        if (this.f34534l) {
            super.e(str);
        }
    }

    @Override // ub.d, org.apache.xerces.impl.dv.i
    public boolean f(String str) {
        if (this.f34534l) {
            return super.f(str);
        }
        return false;
    }

    public void q(boolean z10) {
        this.f34534l = z10;
    }

    public void r(boolean z10) {
        this.f34535m = z10;
    }
}
