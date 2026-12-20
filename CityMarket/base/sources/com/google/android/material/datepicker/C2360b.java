package com.google.android.material.datepicker;

import E0.L;
import E0.V;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.google.android.material.datepicker.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarItemStyle.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2360b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Rect f19909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f19910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f19911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f19912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B6.l f19914f;

    private C2360b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, B6.l lVar, @NonNull Rect rect) {
        D0.f.e(rect.left);
        D0.f.e(rect.top);
        D0.f.e(rect.right);
        D0.f.e(rect.bottom);
        this.f19909a = rect;
        this.f19910b = colorStateList2;
        this.f19911c = colorStateList;
        this.f19912d = colorStateList3;
        this.f19913e = i10;
        this.f19914f = lVar;
    }

    @NonNull
    public static C2360b a(@NonNull Context context, int i10) {
        D0.f.a("Cannot create a CalendarItemStyle with a styleResId of 0", i10 != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, p006a6.a.f10572v);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListA = p371x6.c.a(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListA2 = p371x6.c.a(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListA3 = p371x6.c.a(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(6, 0);
        B6.j jVar = B6.l.f415m;
        B6.l lVarA = B6.l.a(context, resourceId, resourceId2, new B6.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new C2360b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, lVarA, rect);
    }

    public final void b(@NonNull TextView textView) {
        B6.g gVar = new B6.g();
        B6.g gVar2 = new B6.g();
        B6.l lVar = this.f19914f;
        gVar.setShapeAppearanceModel(lVar);
        gVar2.setShapeAppearanceModel(lVar);
        gVar.n(this.f19911c);
        gVar.f370a.f403j = this.f19913e;
        gVar.invalidateSelf();
        gVar.t(this.f19912d);
        ColorStateList colorStateList = this.f19910b;
        textView.setTextColor(colorStateList);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList.withAlpha(30), gVar, gVar2);
        Rect rect = this.f19909a;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        textView.setBackground(insetDrawable);
    }
}
