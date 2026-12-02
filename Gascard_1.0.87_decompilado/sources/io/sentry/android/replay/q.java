package io.sentry.android.replay;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q extends ArrayList {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ RootViewsSpy f9629H;

    public q(RootViewsSpy rootViewsSpy) {
        this.f9629H = rootViewsSpy;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        View view = (View) obj;
        G5.i.f("element", view);
        Iterator it = this.f9629H.f9509M.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(view, true);
        }
        return super.add(view);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        G5.i.f("elements", collection);
        Iterator it = this.f9629H.f9509M.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                gVar.a((View) it2.next(), true);
            }
        }
        return super.addAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof View)) {
            return false;
        }
        return super.contains((View) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof View)) {
            return -1;
        }
        return super.indexOf((View) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof View)) {
            return -1;
        }
        return super.lastIndexOf((View) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof View) {
            return super.remove((View) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        Object remove = super.remove(i6);
        G5.i.e("removeAt(...)", remove);
        View view = (View) remove;
        Iterator it = this.f9629H.f9509M.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(view, false);
        }
        return view;
    }
}
