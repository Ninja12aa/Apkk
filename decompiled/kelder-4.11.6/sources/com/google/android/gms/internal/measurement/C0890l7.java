package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.internal.measurement.l7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0890l7 implements X6 {

    /* renamed from: S, reason: collision with root package name */
    public boolean f7435S;

    static {
        new AtomicInteger();
    }

    @Override // com.google.android.gms.internal.measurement.X6
    public final Object a(W6 w6) {
        if (this.f7435S) {
            if (w6.f7177b.isEmpty()) {
                return w6.f7176a.f(w6.f7179d);
            }
            throw new P4.c("Short circuit would skip transforms.");
        }
        Closeable d4 = AbstractC0823f0.d(w6);
        try {
            if (!(d4 instanceof InterfaceC0820e7)) {
                throw new IOException("Not convertible and fallback to pipe is disabled.");
            }
            File zza = ((InterfaceC0820e7) d4).zza();
            if (d4 != null) {
                d4.close();
            }
            return zza;
        } catch (Throwable th) {
            if (d4 != null) {
                try {
                    d4.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
