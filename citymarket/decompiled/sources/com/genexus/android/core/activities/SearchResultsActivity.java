package com.genexus.android.core.activities;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import com.genexus.android.core.controls.s1;
import com.genexus.android.core.controls.t1;
import y3.f1;
import y3.t2;

/* loaded from: classes.dex */
public class SearchResultsActivity extends GenexusActivity {
    private s1 G;
    private b H;
    private t1 I;
    private String J;
    private boolean K = false;

    private boolean A0() {
        if (this.I == null) {
            return false;
        }
        for (s4.j jVar : F()) {
            if (jVar.getDefinition() != null && jVar.getDefinition().Y().equalsIgnoreCase(this.I.b())) {
                return true;
            }
        }
        return false;
    }

    private void z0(Menu menu) {
        p3.j i10;
        getMenuInflater().inflate(i2.v.f29159c, menu);
        MenuItem findItem = menu.findItem(i2.t.W);
        t2.i(this.H.l(), findItem, "Search");
        if (ActivityHelper.o(this.H.l())) {
            findItem.setShowAsAction(2);
        }
        u3.g0.f34465j.b(" addSearchToActionBar SearchBox create ");
        s1 u02 = s1.u0(this.H.l(), findItem, this.I);
        this.G = u02;
        u02.setLastRunQueryString(this.J);
        this.G.setGxValue(this.J);
        if (x3.v.d(this.I.c()) && (i10 = u3.g0.f34475t.i(this.I.c())) != null) {
            this.G.C(i10);
        }
        if (x3.v.d(this.J)) {
            this.G.clearFocus();
        }
    }

    @Override // com.genexus.android.core.activities.GenexusActivity, s4.k
    public void E(s4.a aVar) {
        super.E(aVar);
        u3.g0.f34465j.b(" SearchResultsActivity destroyComponent ");
        this.K = true;
    }

    @Override // com.genexus.android.core.activities.GenexusActivity, s4.o
    protected boolean j0(b bVar) {
        this.I = (t1) f1.i(getIntent(), "SearchBoxDefinition", t1.class);
        u3.g0.f34465j.b(" dynamic: " + this.I.d() + " ");
        this.J = this.I.a();
        this.H = bVar;
        return super.j0(bVar);
    }

    @Override // com.genexus.android.core.activities.GenexusActivity, s4.o
    protected boolean l0(b bVar, Bundle bundle, s4.p pVar) {
        if (pVar != null) {
            this.K = pVar.a("Gx::SearchPattern::Destroy", false);
        }
        return super.l0(bVar, bundle, pVar);
    }

    @Override // s4.o, com.genexus.android.core.activities.y, androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // s4.o, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        u3.g0.f34465j.b(" SearchResultsActivity onCreateOptionsMenu ");
        s1 s1Var = this.G;
        if (s1Var != null) {
            this.J = s1Var.getGxValue();
        }
        super.onCreateOptionsMenu(menu);
        if (!this.K || A0()) {
            z0(menu);
            return true;
        }
        u3.g0.f34465j.b(" SearchResultsActivity onCreateOptionsMenu not add search, replaced ");
        return true;
    }

    @Override // com.genexus.android.core.activities.GenexusActivity, s4.o
    protected void v0(s4.p pVar) {
        super.v0(pVar);
        pVar.g("Gx::SearchPattern::Destroy", Boolean.valueOf(this.K));
    }
}
