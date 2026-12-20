package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: renamed from: com.google.android.material.datepicker.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarStyle.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2361c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final C2360b f19915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final C2360b f19916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final C2360b f19917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final C2360b f19918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final C2360b f19919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final C2360b f19920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final C2360b f19921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final Paint f19922h;

    public C2361c(@NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(p371x6.b.c(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()).data, p006a6.a.f10571u);
        this.f19915a = C2360b.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        this.f19921g = C2360b.a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.f19916b = C2360b.a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.f19917c = C2360b.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        ColorStateList colorStateListA = p371x6.c.a(context, typedArrayObtainStyledAttributes, 7);
        this.f19918d = C2360b.a(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.f19919e = C2360b.a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f19920f = C2360b.a(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
        Paint paint = new Paint();
        this.f19922h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
