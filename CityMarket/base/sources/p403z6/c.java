package p403z6;

import android.view.View;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchView f38259b;

    public /* synthetic */ c(SearchView searchView, int i10) {
        this.f38258a = i10;
        this.f38259b = searchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SearchView searchView = this.f38259b;
        switch (this.f38258a) {
            case 0:
                searchView.f20182j.setText("");
                searchView.i();
                break;
            default:
                int i10 = SearchView.f20169D;
                searchView.k();
                break;
        }
    }
}
