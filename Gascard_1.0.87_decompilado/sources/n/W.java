package n;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class W implements AdapterView.OnItemSelectedListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ AbstractC1416d0 f11899H;

    public W(AbstractC1416d0 abstractC1416d0) {
        this.f11899H = abstractC1416d0;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i6, long j) {
        C1424h0 c1424h0;
        if (i6 != -1 && (c1424h0 = this.f11899H.f11913M) != null) {
            c1424h0.setListSelectionHidden(false);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
