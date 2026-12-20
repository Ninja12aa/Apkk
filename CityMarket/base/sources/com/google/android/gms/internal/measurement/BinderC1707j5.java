package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC1707j5 extends AbstractBinderC1792o5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f18088e = new AtomicReference();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18089f;

    public static final Object U3(Bundle bundle, Class cls) {
        Object obj;
        if (bundle == null || (obj = bundle.get("r")) == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e10) {
            Log.w("AM", androidx.camera.camera2.pipe.internal.j.m("Unexpected object type. Expected, Received: ", cls.getCanonicalName(), ", ", obj.getClass().getCanonicalName()), e10);
            throw e10;
        }
    }

    public final String M3(long j10) {
        return (String) U3(T3(j10), String.class);
    }

    public final Bundle T3(long j10) {
        Bundle bundle;
        AtomicReference atomicReference = this.f18088e;
        synchronized (atomicReference) {
            if (!this.f18089f) {
                try {
                    atomicReference.wait(j10);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f18088e.get();
        }
        return bundle;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1809p5
    public final void s(Bundle bundle) {
        AtomicReference atomicReference = this.f18088e;
        synchronized (atomicReference) {
            try {
                try {
                    atomicReference.set(bundle);
                    this.f18089f = true;
                    this.f18088e.notify();
                } catch (Throwable th) {
                    this.f18088e.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
