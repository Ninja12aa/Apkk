package o;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import p.A;

/* loaded from: classes.dex */
public final class e extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    public final Context f14449a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1019a f14450b;

    public e(Context context, AbstractC1019a abstractC1019a) {
        this.f14449a = context;
        this.f14450b = abstractC1019a;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f14450b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f14450b.b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new A(this.f14449a, this.f14450b.d());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f14450b.e();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f14450b.f();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f14450b.f14435a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f14450b.h();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f14450b.f14436b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f14450b.i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f14450b.j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f14450b.k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f14450b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f14450b.f14435a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f14450b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z8) {
        this.f14450b.p(z8);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i9) {
        this.f14450b.l(i9);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i9) {
        this.f14450b.n(i9);
    }
}
