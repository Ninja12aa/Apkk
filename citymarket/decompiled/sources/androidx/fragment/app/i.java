package androidx.fragment.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.n0;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final k f3611a;

    private i(k kVar) {
        this.f3611a = kVar;
    }

    public static i b(k kVar) {
        return new i((k) androidx.core.util.h.h(kVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        k kVar = this.f3611a;
        kVar.f3616e.k(kVar, kVar, fragment);
    }

    public void c() {
        this.f3611a.f3616e.y();
    }

    public void d(Configuration configuration) {
        this.f3611a.f3616e.A(configuration);
    }

    public boolean e(MenuItem menuItem) {
        return this.f3611a.f3616e.B(menuItem);
    }

    public void f() {
        this.f3611a.f3616e.C();
    }

    public boolean g(Menu menu, MenuInflater menuInflater) {
        return this.f3611a.f3616e.D(menu, menuInflater);
    }

    public void h() {
        this.f3611a.f3616e.E();
    }

    public void i() {
        this.f3611a.f3616e.G();
    }

    public void j(boolean z10) {
        this.f3611a.f3616e.H(z10);
    }

    public boolean k(MenuItem menuItem) {
        return this.f3611a.f3616e.J(menuItem);
    }

    public void l(Menu menu) {
        this.f3611a.f3616e.K(menu);
    }

    public void m() {
        this.f3611a.f3616e.M();
    }

    public void n(boolean z10) {
        this.f3611a.f3616e.N(z10);
    }

    public boolean o(Menu menu) {
        return this.f3611a.f3616e.O(menu);
    }

    public void p() {
        this.f3611a.f3616e.Q();
    }

    public void q() {
        this.f3611a.f3616e.R();
    }

    public void r() {
        this.f3611a.f3616e.T();
    }

    public boolean s() {
        return this.f3611a.f3616e.a0(true);
    }

    public n t() {
        return this.f3611a.f3616e;
    }

    public void u() {
        this.f3611a.f3616e.T0();
    }

    public View v(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3611a.f3616e.u0().onCreateView(view, str, context, attributeSet);
    }

    public void w(Parcelable parcelable) {
        k kVar = this.f3611a;
        if (!(kVar instanceof n0)) {
            throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
        }
        kVar.f3616e.h1(parcelable);
    }

    public Parcelable x() {
        return this.f3611a.f3616e.j1();
    }
}
