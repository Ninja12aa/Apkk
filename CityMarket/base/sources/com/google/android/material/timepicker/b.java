package com.google.android.material.timepicker;

import B6.g;
import B6.j;
import B6.l;
import C6.h;
import E0.L;
import E0.V;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RadialViewGroup.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends ConstraintLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final h f20462q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f20463r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g f20464s;

    public b(@NonNull Context context) {
        this(context, null);
    }

    public b(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public b(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        g gVar = new g();
        this.f20464s = gVar;
        j jVar = new j(0.5f);
        l lVar = gVar.f370a.f394a;
        lVar.getClass();
        l.b bVar = new l.b(lVar);
        bVar.f432e = jVar;
        bVar.f433f = jVar;
        bVar.f434g = jVar;
        bVar.f435h = jVar;
        gVar.setShapeAppearanceModel(bVar.a());
        this.f20464s.n(ColorStateList.valueOf(-1));
        g gVar2 = this.f20464s;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        setBackground(gVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p006a6.a.f10540D, i10, 0);
        this.f20463r = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f20462q = new h(this, 18);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            h hVar = this.f20462q;
            handler.removeCallbacks(hVar);
            handler.post(hVar);
        }
    }

    public void e() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.b(this);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i11 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!map.containsKey(i11)) {
                    map.put(i11, new ArrayList());
                }
                ((List) map.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            int iRound = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f20463r * 0.66f) : this.f20463r;
            Iterator it = list.iterator();
            float size = 0.0f;
            while (it.hasNext()) {
                int id2 = ((View) it.next()).getId();
                HashMap<Integer, androidx.constraintlayout.widget.c.a> map2 = cVar.f14402c;
                if (!map2.containsKey(Integer.valueOf(id2))) {
                    map2.put(Integer.valueOf(id2), new androidx.constraintlayout.widget.c.a());
                }
                androidx.constraintlayout.widget.c.b bVar = map2.get(Integer.valueOf(id2)).f14406d;
                bVar.f14467w = R.id.circle_center;
                bVar.f14468x = iRound;
                bVar.f14469y = size;
                size += 360.0f / list.size();
            }
        }
        cVar.a(this);
        setConstraintSet(null);
        requestLayout();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        e();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            h hVar = this.f20462q;
            handler.removeCallbacks(hVar);
            handler.post(hVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i10) {
        this.f20464s.n(ColorStateList.valueOf(i10));
    }
}
