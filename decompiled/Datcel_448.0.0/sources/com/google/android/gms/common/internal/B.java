package com.google.android.gms.common.internal;

import android.os.Bundle;
import u3.C1283b;

/* loaded from: classes.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f10099a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10100b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0571f f10101c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10102d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f10103e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC0571f f10104f;

    public B(AbstractC0571f abstractC0571f, int i9, Bundle bundle) {
        this.f10104f = abstractC0571f;
        Boolean bool = Boolean.TRUE;
        this.f10101c = abstractC0571f;
        this.f10099a = bool;
        this.f10100b = false;
        this.f10102d = i9;
        this.f10103e = bundle;
    }

    public abstract boolean a();

    public abstract void b(C1283b c1283b);
}
