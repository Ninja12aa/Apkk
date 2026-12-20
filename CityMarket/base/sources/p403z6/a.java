package p403z6;

import F0.c;
import android.view.View;
import com.google.android.material.search.SearchBar;

/* JADX INFO: compiled from: SearchBar.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchBar f38257a;

    public a(SearchBar searchBar) {
        this.f38257a = searchBar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        SearchBar searchBar = this.f38257a;
        searchBar.f20165k0.addTouchExplorationStateChangeListener(new c(searchBar.f20166l0));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        SearchBar searchBar = this.f38257a;
        searchBar.f20165k0.removeTouchExplorationStateChangeListener(new c(searchBar.f20166l0));
    }
}
