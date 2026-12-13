package S1;

import android.view.View;

/* loaded from: classes.dex */
public final class h extends n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6223a;

    /* renamed from: b, reason: collision with root package name */
    public Object f6224b;

    public /* synthetic */ h() {
        this.f6223a = 2;
    }

    @Override // S1.n, S1.l
    public void a(m mVar) {
        switch (this.f6223a) {
            case 2:
                a aVar = (a) this.f6224b;
                if (!aVar.f6204M) {
                    aVar.E();
                    aVar.f6204M = true;
                    break;
                }
                break;
        }
    }

    @Override // S1.l
    public final void c(m mVar) {
        switch (this.f6223a) {
            case 0:
                u uVar = t.f6270a;
                uVar.s((View) this.f6224b, 1.0f);
                uVar.getClass();
                mVar.v(this);
                break;
            case 1:
                ((m) this.f6224b).x();
                mVar.v(this);
                break;
            default:
                a aVar = (a) this.f6224b;
                int i9 = aVar.f6203L - 1;
                aVar.f6203L = i9;
                if (i9 == 0) {
                    aVar.f6204M = false;
                    aVar.m();
                }
                mVar.v(this);
                break;
        }
    }

    public /* synthetic */ h(Object obj, int i9) {
        this.f6223a = i9;
        this.f6224b = obj;
    }
}
