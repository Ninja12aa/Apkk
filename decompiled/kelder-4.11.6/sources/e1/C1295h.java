package e1;

import android.view.View;

/* renamed from: e1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1295h extends t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8561a;

    /* renamed from: b, reason: collision with root package name */
    public Object f8562b;

    public /* synthetic */ C1295h() {
        this.f8561a = 2;
    }

    @Override // e1.t, e1.r
    public void d(s sVar) {
        switch (this.f8561a) {
            case 2:
                x xVar = (x) this.f8562b;
                if (!xVar.q0) {
                    xVar.I();
                    xVar.q0 = true;
                    break;
                }
                break;
        }
    }

    @Override // e1.r
    public final void e(s sVar) {
        switch (this.f8561a) {
            case 0:
                C1282B c1282b = AbstractC1281A.f8523a;
                c1282b.b((View) this.f8562b, 1.0f);
                c1282b.getClass();
                sVar.z(this);
                break;
            case 1:
                ((s) this.f8562b).C();
                sVar.z(this);
                break;
            default:
                x xVar = (x) this.f8562b;
                int i5 = xVar.p0 - 1;
                xVar.p0 = i5;
                if (i5 == 0) {
                    xVar.q0 = false;
                    xVar.q();
                }
                sVar.z(this);
                break;
        }
    }

    public /* synthetic */ C1295h(int i5, Object obj) {
        this.f8561a = i5;
        this.f8562b = obj;
    }
}
