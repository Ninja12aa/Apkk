package com.genexus.android.controls.maps.google;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import i4.r;
import i4.s;
import i4.t;
import java.util.List;

/* loaded from: classes.dex */
public class o implements s, s.a {
    @Override // i4.s.a
    public boolean a() {
        return false;
    }

    @Override // i4.s
    public r3.b b(Activity activity, String str, String str2, List list, String str3, Boolean bool) {
        return (str == null || str2 == null) ? r3.d.e() : new t2.p(null, activity).a(str, str2, list, str3, bool.booleanValue(), false);
    }

    @Override // i4.s
    public r c() {
        return new n();
    }

    @Override // i4.s
    public Class e() {
        return LocationPickerActivity.class;
    }

    @Override // i4.s
    public i4.m f(double d10, double d11) {
        return new i(d10, d11);
    }

    @Override // i4.s
    public i4.l g() {
        return new h();
    }

    @Override // i4.s
    public String getId() {
        return "MAPS_GOOGLE_V2";
    }

    @Override // i4.s
    public String h(String str, int i10, int i11, String str2, int i12, String str3) {
        return b.d(str, i10, i11, str2, i12, str3);
    }

    @Override // i4.s
    public View i(Context context, String str, String str2, int i10) {
        return null;
    }

    @Override // i4.s.a
    public t j(Context context) {
        return null;
    }

    @Override // i4.s
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public f d(h4.b bVar, d4.o oVar) {
        return new f(bVar, oVar);
    }
}
