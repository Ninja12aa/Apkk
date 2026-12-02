package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import e3.m;
import m.g;
import m.i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements g, AdapterView.OnItemClickListener {

    /* renamed from: H, reason: collision with root package name */
    public static final int[] f5567H = {R.attr.background, R.attr.divider};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        m O6 = m.O(context, attributeSet, f5567H, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) O6.f7338Q;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(O6.J(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(O6.J(1));
        }
        O6.R();
    }

    @Override // m.g
    public final boolean a(i iVar) {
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
    public final void onItemClick(AdapterView adapterView, View view, int i6, long j) {
        throw null;
    }
}
