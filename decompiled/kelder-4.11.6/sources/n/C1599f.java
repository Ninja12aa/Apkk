package n;

import android.content.Context;
import android.view.View;
import m.AbstractC1572k;
import m.C1574m;
import m.MenuC1570i;
import mx.kelder.R;

/* renamed from: n.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1599f extends C1574m {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f11133l = 1;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1605i f11134m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1599f(C1605i c1605i, Context context, MenuC1570i menuC1570i, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, menuC1570i, true);
        this.f11134m = c1605i;
        this.f10837f = 8388613;
        i1.n nVar = c1605i.f11161n0;
        this.f10839h = nVar;
        AbstractC1572k abstractC1572k = this.f10840i;
        if (abstractC1572k != null) {
            abstractC1572k.i(nVar);
        }
    }

    @Override // m.C1574m
    public final void c() {
        switch (this.f11133l) {
            case 0:
                C1605i c1605i = this.f11134m;
                c1605i.f11159k0 = null;
                c1605i.getClass();
                super.c();
                break;
            default:
                C1605i c1605i2 = this.f11134m;
                MenuC1570i menuC1570i = c1605i2.f11143U;
                if (menuC1570i != null) {
                    menuC1570i.c(true);
                }
                c1605i2.f11158j0 = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1599f(C1605i c1605i, Context context, m.s sVar, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, sVar, false);
        this.f11134m = c1605i;
        if ((sVar.f10862w.f10827x & 32) != 32) {
            View view2 = c1605i.f11148Z;
            this.f10836e = view2 == null ? c1605i.f11147Y : view2;
        }
        i1.n nVar = c1605i.f11161n0;
        this.f10839h = nVar;
        AbstractC1572k abstractC1572k = this.f10840i;
        if (abstractC1572k != null) {
            abstractC1572k.i(nVar);
        }
    }
}
