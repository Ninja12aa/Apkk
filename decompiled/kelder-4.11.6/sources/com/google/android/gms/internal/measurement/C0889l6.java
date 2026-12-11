package com.google.android.gms.internal.measurement;

import android.content.Context;
import n3.C1646C;

/* renamed from: com.google.android.gms.internal.measurement.l6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0889l6 {

    /* renamed from: a, reason: collision with root package name */
    public final m3.d f7431a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7432b;

    /* renamed from: c, reason: collision with root package name */
    public final C1646C f7433c;

    /* renamed from: d, reason: collision with root package name */
    public volatile String f7434d = null;

    public C0889l6(m3.d dVar, boolean z2, C1646C c1646c) {
        this.f7431a = dVar;
        this.f7432b = z2;
        this.f7433c = c1646c;
    }

    public final String a(Context context) {
        String str = this.f7434d;
        if (str != null) {
            return str;
        }
        String str2 = (String) this.f7431a.apply(context);
        this.f7434d = str2;
        return str2;
    }
}
