package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class T2 extends K2 implements Y2 {

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference f7128c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7129d;

    public T2() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        this.f7128c = new AtomicReference();
    }

    /* JADX WARN: Code restructure failed: missing block: B:2:0x0002, code lost:
    
        r3 = r3.get("r");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object J(android.os.Bundle r3, java.lang.Class r4) {
        /*
            if (r3 == 0) goto L38
            java.lang.String r0 = "r"
            java.lang.Object r3 = r3.get(r0)
            if (r3 == 0) goto L38
            java.lang.Object r3 = r4.cast(r3)     // Catch: java.lang.ClassCastException -> Lf
            return r3
        Lf:
            r0 = move-exception
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected object type. Expected, Received: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = ", "
            r1.append(r4)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r4 = "AM"
            android.util.Log.w(r4, r3, r0)
            throw r0
        L38:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.T2.J(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final boolean d(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) L2.a(parcel, Bundle.CREATOR);
        L2.d(parcel);
        n(bundle);
        parcel2.writeNoException();
        return true;
    }

    public final String e(long j) {
        return (String) J(f(j), String.class);
    }

    public final Bundle f(long j) {
        Bundle bundle;
        AtomicReference atomicReference = this.f7128c;
        synchronized (atomicReference) {
            if (!this.f7129d) {
                try {
                    atomicReference.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f7128c.get();
        }
        return bundle;
    }

    @Override // com.google.android.gms.internal.measurement.Y2
    public final void n(Bundle bundle) {
        AtomicReference atomicReference = this.f7128c;
        synchronized (atomicReference) {
            try {
                try {
                    atomicReference.set(bundle);
                    this.f7129d = true;
                } finally {
                    this.f7128c.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
