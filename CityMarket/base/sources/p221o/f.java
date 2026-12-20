package p221o;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import p080f0.h;
import p237p.c;
import p237p.e;
import p365x0.b;

/* JADX INFO: compiled from: SupportActionModeWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f33774b;

    /* JADX INFO: compiled from: SupportActionModeWrapper.java */
    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f33775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f33776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<f> f33777c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final h<Menu, Menu> f33778d = new h<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f33776b = context;
            this.f33775a = callback;
        }

        @Override // o.b.a
        public final boolean a(b bVar, MenuItem menuItem) {
            return this.f33775a.onActionItemClicked(e(bVar), new c(this.f33776b, (b) menuItem));
        }

        @Override // o.b.a
        public final boolean b(b bVar, androidx.appcompat.view.menu.f fVar) {
            f fVarE = e(bVar);
            h<Menu, Menu> hVar = this.f33778d;
            Menu eVar = hVar.get(fVar);
            if (eVar == null) {
                eVar = new e(this.f33776b, fVar);
                hVar.put(fVar, eVar);
            }
            return this.f33775a.onPrepareActionMode(fVarE, eVar);
        }

        @Override // o.b.a
        public final boolean c(b bVar, androidx.appcompat.view.menu.f fVar) {
            f fVarE = e(bVar);
            h<Menu, Menu> hVar = this.f33778d;
            Menu eVar = hVar.get(fVar);
            if (eVar == null) {
                eVar = new e(this.f33776b, fVar);
                hVar.put(fVar, eVar);
            }
            return this.f33775a.onCreateActionMode(fVarE, eVar);
        }

        @Override // o.b.a
        public final void d(b bVar) {
            this.f33775a.onDestroyActionMode(e(bVar));
        }

        public final f e(b bVar) {
            ArrayList<f> arrayList = this.f33777c;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = arrayList.get(i10);
                if (fVar != null && fVar.f33774b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f33776b, bVar);
            arrayList.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f33773a = context;
        this.f33774b = bVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f33774b.c();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f33774b.d();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new e(this.f33773a, this.f33774b.e());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f33774b.f();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f33774b.g();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f33774b.f33759a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f33774b.h();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f33774b.f33760b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f33774b.i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f33774b.j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f33774b.k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i10) {
        this.f33774b.l(i10);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f33774b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f33774b.f33759a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i10) {
        this.f33774b.n(i10);
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f33774b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z10) {
        this.f33774b.p(z10);
    }
}
