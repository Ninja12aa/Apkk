package p;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import k.C0892b;
import k.DialogInterfaceC0895e;

/* loaded from: classes.dex */
public final class h implements x, AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public Context f14801a;

    /* renamed from: b, reason: collision with root package name */
    public LayoutInflater f14802b;

    /* renamed from: c, reason: collision with root package name */
    public l f14803c;

    /* renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f14804d;

    /* renamed from: e, reason: collision with root package name */
    public w f14805e;

    /* renamed from: f, reason: collision with root package name */
    public g f14806f;

    public h(ContextWrapper contextWrapper) {
        this.f14801a = contextWrapper;
        this.f14802b = LayoutInflater.from(contextWrapper);
    }

    @Override // p.x
    public final void a(l lVar, boolean z8) {
        w wVar = this.f14805e;
        if (wVar != null) {
            wVar.a(lVar, z8);
        }
    }

    @Override // p.x
    public final void d() {
        g gVar = this.f14806f;
        if (gVar != null) {
            gVar.notifyDataSetChanged();
        }
    }

    @Override // p.x
    public final boolean e(D d4) {
        if (!d4.hasVisibleItems()) {
            return false;
        }
        m mVar = new m();
        mVar.f14838a = d4;
        Context context = d4.f14825a;
        L0.w wVar = new L0.w(context);
        C0892b c0892b = (C0892b) wVar.f4274b;
        h hVar = new h(c0892b.f13519a);
        mVar.f14840c = hVar;
        hVar.f14805e = mVar;
        d4.b(hVar, context);
        h hVar2 = mVar.f14840c;
        if (hVar2.f14806f == null) {
            hVar2.f14806f = new g(hVar2);
        }
        c0892b.m = hVar2.f14806f;
        c0892b.f13530n = mVar;
        View view = d4.f14815B;
        if (view != null) {
            c0892b.f13523e = view;
        } else {
            c0892b.f13521c = d4.f14814A;
            c0892b.f13522d = d4.f14837z;
        }
        c0892b.l = mVar;
        DialogInterfaceC0895e e9 = wVar.e();
        mVar.f14839b = e9;
        e9.setOnDismissListener(mVar);
        WindowManager.LayoutParams attributes = mVar.f14839b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        mVar.f14839b.show();
        w wVar2 = this.f14805e;
        if (wVar2 == null) {
            return true;
        }
        wVar2.j(d4);
        return true;
    }

    @Override // p.x
    public final void g(Context context, l lVar) {
        if (this.f14801a != null) {
            this.f14801a = context;
            if (this.f14802b == null) {
                this.f14802b = LayoutInflater.from(context);
            }
        }
        this.f14803c = lVar;
        g gVar = this.f14806f;
        if (gVar != null) {
            gVar.notifyDataSetChanged();
        }
    }

    @Override // p.x
    public final boolean h(n nVar) {
        return false;
    }

    @Override // p.x
    public final boolean i() {
        return false;
    }

    @Override // p.x
    public final void j(w wVar) {
        throw null;
    }

    @Override // p.x
    public final boolean k(n nVar) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j9) {
        this.f14803c.q(this.f14806f.getItem(i9), this, 0);
    }
}
