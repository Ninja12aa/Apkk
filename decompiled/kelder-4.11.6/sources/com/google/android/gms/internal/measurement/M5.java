package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class M5 implements Closeable {

    /* renamed from: S, reason: collision with root package name */
    public final Inflater f7038S = new Inflater(true);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f7038S.end();
    }
}
