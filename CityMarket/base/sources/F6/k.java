package F6;

import android.view.View;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2027b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f2026a = i10;
        this.f2027b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f2027b;
        switch (this.f2026a) {
            case 0:
                ((o) obj).u();
                break;
            case 1:
                com.google.android.material.datepicker.p pVar = (com.google.android.material.datepicker.p) obj;
                pVar.f19957Q.setEnabled(pVar.h().C0());
                pVar.f19955O.toggle();
                pVar.f19944D = pVar.f19944D == 1 ? 0 : 1;
                pVar.l(pVar.f19955O);
                pVar.k();
                break;
            default:
                int i10 = SearchView.f20169D;
                SearchView searchView = (SearchView) obj;
                if (!searchView.f20171B.equals(SearchView.TransitionState.HIDDEN) && !searchView.f20171B.equals(SearchView.TransitionState.HIDING)) {
                    searchView.f20187o.j();
                    break;
                }
                break;
        }
    }
}
