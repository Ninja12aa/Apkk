package t;

/* loaded from: classes.dex */
public final class i implements androidx.lifecycle.C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16090a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f16091b;

    public /* synthetic */ i(o oVar, int i9) {
        this.f16090a = i9;
        this.f16091b = oVar;
    }

    @Override // androidx.lifecycle.C
    public final void n(Object obj) {
        switch (this.f16090a) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    o oVar = this.f16091b;
                    if (oVar.d0()) {
                        oVar.i0(charSequence);
                    }
                    oVar.f16095l0.d(null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    o oVar2 = this.f16091b;
                    oVar2.Z(1);
                    oVar2.a0();
                    v vVar = oVar2.f16095l0;
                    if (vVar.f16119v == null) {
                        vVar.f16119v = new androidx.lifecycle.B();
                    }
                    v.h(vVar.f16119v, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
