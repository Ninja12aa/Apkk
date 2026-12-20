package com.genexus.android.core.controls;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f7094a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f7095b;

    /* renamed from: c, reason: collision with root package name */
    private final Drawable f7096c;

    /* renamed from: d, reason: collision with root package name */
    private final int f7097d;

    public y(Context context, k3.w wVar) {
        this(context, wVar, wVar.getThemeClass());
    }

    public Drawable a() {
        return this.f7096c;
    }

    public int b() {
        return this.f7097d;
    }

    public boolean c() {
        return this.f7094a;
    }

    public boolean d() {
        return this.f7095b;
    }

    public y(Context context, k3.w wVar, p3.j jVar) {
        String str;
        boolean z10;
        int intrinsicHeight;
        if (jVar != null) {
            z10 = jVar.y0("sd_row_horizontal_line_separator", jVar.w1() ? false : !x3.v.b(jVar.v(), "GridRow", true));
            str = jVar.k("ThemeHorizontalLineClassReference");
        } else {
            str = null;
            z10 = false;
        }
        str = u3.g0.f34473r.i(str) ? str : "HorizontalLine";
        this.f7095b = z10;
        p3.j i10 = u3.g0.f34475t.i(str);
        if (i10 != null) {
            n5.a aVar = new n5.a();
            aVar.h(true);
            Drawable k10 = n5.t.k(context, i10, aVar);
            this.f7096c = k10;
            Integer H = u3.g0.f34473r.H(i10.k("height"), "dip");
            if (k10 != null || H != null) {
                this.f7094a = false;
                if (H == null || H.intValue() <= 0) {
                    intrinsicHeight = (k10 != null && k10.getIntrinsicHeight() > 0) ? k10.getIntrinsicHeight() : intrinsicHeight;
                } else {
                    intrinsicHeight = u3.g0.f34458c.f(H.intValue());
                }
                this.f7097d = intrinsicHeight;
                return;
            }
            this.f7094a = true;
        } else {
            this.f7094a = true;
            this.f7096c = null;
        }
        this.f7097d = 1;
    }
}
