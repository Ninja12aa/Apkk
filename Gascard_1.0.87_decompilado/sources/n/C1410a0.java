package n;

import android.database.DataSetObserver;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1410a0 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC1416d0 f11903a;

    public C1410a0(AbstractC1416d0 abstractC1416d0) {
        this.f11903a = abstractC1416d0;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        AbstractC1416d0 abstractC1416d0 = this.f11903a;
        if (abstractC1416d0.f11931o0.isShowing()) {
            abstractC1416d0.a();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f11903a.dismiss();
    }
}
