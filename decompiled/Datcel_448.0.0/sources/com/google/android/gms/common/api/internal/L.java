package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class L extends com.google.android.gms.common.api.v implements com.google.android.gms.common.api.t {

    /* renamed from: a, reason: collision with root package name */
    public L f10021a = null;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10022b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f10023c;

    public L(WeakReference weakReference) {
        com.google.android.gms.common.internal.D.h(weakReference, "GoogleApiClient reference must not be null");
        this.f10023c = weakReference;
        com.google.android.gms.common.api.o oVar = (com.google.android.gms.common.api.o) weakReference.get();
        new K(this, oVar != null ? ((C) oVar).f9999b.getLooper() : Looper.getMainLooper());
    }

    public final void a(Status status) {
        synchronized (this.f10022b) {
            synchronized (this.f10022b) {
            }
        }
    }
}
