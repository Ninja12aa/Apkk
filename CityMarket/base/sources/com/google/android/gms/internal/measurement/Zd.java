package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Zd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17867a = false;

    static {
        new AtomicInteger();
    }

    private Zd() {
    }

    public static Zd b() {
        return new Zd();
    }

    public final Object a(Cd cd2) throws IOException {
        if (this.f17867a) {
            if (cd2.f17326b.isEmpty()) {
                return cd2.f17325a.c(cd2.f17328d);
            }
            throw new Td("Short circuit would skip transforms.");
        }
        Sd sdA = Sd.a(C1564ae.b(cd2));
        try {
            Closeable closeable = sdA.f17693a;
            if (!(closeable instanceof Od)) {
                throw new IOException("Not convertible and fallback to pipe is disabled.");
            }
            File fileZza = ((Od) closeable).zza();
            sdA.close();
            return fileZza;
        } catch (Throwable th) {
            try {
                sdA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
