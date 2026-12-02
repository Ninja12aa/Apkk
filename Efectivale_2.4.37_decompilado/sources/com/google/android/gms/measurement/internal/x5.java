package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzcl;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class x5 {

    /* renamed from: a, reason: collision with root package name */
    final Context f8822a;

    /* renamed from: b, reason: collision with root package name */
    String f8823b;

    /* renamed from: c, reason: collision with root package name */
    String f8824c;

    /* renamed from: d, reason: collision with root package name */
    String f8825d;

    /* renamed from: e, reason: collision with root package name */
    Boolean f8826e;

    /* renamed from: f, reason: collision with root package name */
    long f8827f;

    /* renamed from: g, reason: collision with root package name */
    zzcl f8828g;

    /* renamed from: h, reason: collision with root package name */
    boolean f8829h;

    /* renamed from: i, reason: collision with root package name */
    final Long f8830i;

    /* renamed from: j, reason: collision with root package name */
    String f8831j;

    public x5(Context context, zzcl zzclVar, Long l6) {
        this.f8829h = true;
        t1.e.m(context);
        Context applicationContext = context.getApplicationContext();
        t1.e.m(applicationContext);
        this.f8822a = applicationContext;
        this.f8830i = l6;
        if (zzclVar != null) {
            this.f8828g = zzclVar;
            this.f8823b = zzclVar.zzf;
            this.f8824c = zzclVar.zze;
            this.f8825d = zzclVar.zzd;
            this.f8829h = zzclVar.zzc;
            this.f8827f = zzclVar.zzb;
            this.f8831j = zzclVar.zzh;
            Bundle bundle = zzclVar.zzg;
            if (bundle != null) {
                this.f8826e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
