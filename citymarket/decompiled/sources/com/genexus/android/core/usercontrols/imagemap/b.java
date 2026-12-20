package com.genexus.android.core.usercontrols.imagemap;

import android.content.Context;
import k3.m;
import k3.n;
import l3.i;

/* loaded from: classes.dex */
public class b extends com.genexus.android.core.controls.grids.a {

    /* renamed from: d, reason: collision with root package name */
    private static String f7505d;

    /* renamed from: e, reason: collision with root package name */
    private static String f7506e;

    /* renamed from: f, reason: collision with root package name */
    private static String f7507f;

    /* renamed from: g, reason: collision with root package name */
    private static String f7508g;

    /* renamed from: h, reason: collision with root package name */
    private static String f7509h;

    /* renamed from: i, reason: collision with root package name */
    private static String f7510i;

    /* renamed from: j, reason: collision with root package name */
    private static String f7511j;

    /* renamed from: k, reason: collision with root package name */
    private static String f7512k;

    public b(Context context, n nVar) {
        super(context, nVar);
    }

    @Override // com.genexus.android.core.controls.grids.a
    protected void f(n nVar, m mVar) {
        f7505d = i.g(mVar.k("@SDImageMapImage"));
        f7506e = d("@SDImageMapImageAtt", "@SDImageMapImageField");
        f7507f = d("@SDImageMapHCoordAtt", "@SDImageMapHCoordField");
        f7508g = d("@SDImageMapVCoordAtt", "@SDImageMapVCoordField");
        f7509h = d("@SDImageMapSizeAtt", "@SDImageMapSizeField");
        f7510i = d("@SDImageMapWidthAtt", "@SDImageMapWidthField");
        f7511j = d("@SDImageMapHeightAtt", "@SDImageMapHeightField");
        f7512k = d("@SDImageMapRotationAtt", "@SDImageMapRotationField");
    }

    public String g() {
        return f7507f;
    }

    public String h() {
        return f7511j;
    }

    public String i() {
        return f7512k;
    }

    public String j() {
        return f7509h;
    }

    public String k() {
        return f7508g;
    }

    public String l() {
        return f7510i;
    }

    public String m() {
        return f7505d;
    }
}
