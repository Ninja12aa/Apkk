package com.genexus.android.core.controls;

import android.app.Activity;
import android.app.SearchManager;
import android.content.Context;
import android.view.MenuItem;
import androidx.appcompat.widget.SearchView;
import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: classes.dex */
public class q0 extends SearchView {

    /* renamed from: b0, reason: collision with root package name */
    private final SearchView.m f6958b0;

    /* renamed from: c0, reason: collision with root package name */
    private final SearchView.n f6959c0;

    class a implements SearchView.m {
        a() {
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean a(String str) {
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean b(String str) {
            q0.this.n0();
            return false;
        }
    }

    class b implements SearchView.n {
        b() {
        }

        @Override // androidx.appcompat.widget.SearchView.n
        public boolean a(int i10) {
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.n
        public boolean b(int i10) {
            q0.this.n0();
            return false;
        }
    }

    private q0(Context context) {
        super(context);
        this.f6958b0 = new a();
        this.f6959c0 = new b();
    }

    public static q0 m0(Activity activity, MenuItem menuItem) {
        p3.j j10;
        Integer a10;
        q0 q0Var = new q0(c4.a.b(activity));
        q0Var.setIconifiedByDefault(true);
        q0Var.setSearchableInfo(((SearchManager) activity.getSystemService(FirebaseAnalytics.Event.SEARCH)).getSearchableInfo(activity.getComponentName()));
        q0Var.setOnQueryTextListener(q0Var.f6958b0);
        q0Var.setOnSuggestionListener(q0Var.f6959c0);
        SearchView.SearchAutoComplete searchAutoComplete = (SearchView.SearchAutoComplete) q0Var.findViewById(f.f.J);
        if (searchAutoComplete != null && (j10 = u3.g0.f34475t.j()) != null && (a10 = p3.b.a(j10)) != null) {
            searchAutoComplete.setHintTextColor(a10.intValue());
        }
        menuItem.setActionView(q0Var);
        return q0Var;
    }

    public void n0() {
        d0("", false);
        setIconified(true);
    }

    public void o0() {
        setIconified(false);
    }
}
