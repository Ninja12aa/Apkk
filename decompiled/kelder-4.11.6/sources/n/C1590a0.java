package n;

import android.database.DataSetObserver;

/* renamed from: n.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1590a0 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC1596d0 f11106a;

    public C1590a0(AbstractC1596d0 abstractC1596d0) {
        this.f11106a = abstractC1596d0;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        AbstractC1596d0 abstractC1596d0 = this.f11106a;
        if (abstractC1596d0.f11132n0.isShowing()) {
            abstractC1596d0.show();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f11106a.dismiss();
    }
}
