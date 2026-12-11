package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import g3.J1;
import m.InterfaceC1569h;
import m.MenuItemC1571j;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC1569h, AdapterView.OnItemClickListener {

    /* renamed from: S, reason: collision with root package name */
    public static final int[] f5336S = {R.attr.background, R.attr.divider};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        J1 h6 = J1.h(context, attributeSet, f5336S, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) h6.f9191V;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(h6.e(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(h6.e(1));
        }
        h6.j();
    }

    @Override // m.InterfaceC1569h
    public final boolean a(MenuItemC1571j menuItemC1571j) {
        throw null;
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
    public final void onItemClick(AdapterView adapterView, View view, int i5, long j) {
        throw null;
    }
}
