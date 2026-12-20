package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Sd implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Closeable f17693a;

    private Sd(Closeable closeable) {
        this.f17693a = closeable;
    }

    public static Sd a(InputStream inputStream) {
        return new Sd(inputStream);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Closeable closeable = this.f17693a;
        if (closeable != null) {
            closeable.close();
        }
    }
}
