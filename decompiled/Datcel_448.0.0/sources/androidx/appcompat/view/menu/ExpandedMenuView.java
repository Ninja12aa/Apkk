package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import o4.C1035e;
import p.k;
import p.l;
import p.n;
import p.z;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements k, z, AdapterView.OnItemClickListener {

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f8563b = {R.attr.background, R.attr.divider};

    /* renamed from: a, reason: collision with root package name */
    public l f8564a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C1035e z8 = C1035e.z(context, attributeSet, f8563b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) z8.f14638b;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(z8.u(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(z8.u(1));
        }
        z8.A();
    }

    @Override // p.z
    public final void a(l lVar) {
        this.f8564a = lVar;
    }

    @Override // p.k
    public final boolean c(n nVar) {
        return this.f8564a.q(nVar, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j9) {
        c((n) getAdapter().getItem(i9));
    }
}
