package com.android.volley.toolbox;

import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class b implements com.android.volley.h {

    /* renamed from: a, reason: collision with root package name */
    protected final g f6208a;

    /* renamed from: b, reason: collision with root package name */
    private final a f6209b;

    /* renamed from: c, reason: collision with root package name */
    protected final c f6210c;

    public b(a aVar) {
        this(aVar, new c(4096));
    }

    @Override // com.android.volley.h
    public com.android.volley.k a(com.android.volley.n nVar) {
        IOException iOException;
        f fVar;
        byte[] bArr;
        f a10;
        int d10;
        List c10;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            try {
                a10 = this.f6209b.a(nVar, e.c(nVar.getCacheEntry()));
                try {
                    d10 = a10.d();
                    c10 = a10.c();
                    break;
                } catch (IOException e10) {
                    bArr = null;
                    fVar = a10;
                    iOException = e10;
                }
            } catch (IOException e11) {
                iOException = e11;
                fVar = null;
                bArr = null;
            }
            l.a(nVar, l.e(nVar, iOException, elapsedRealtime, fVar, bArr));
        }
        if (d10 == 304) {
            return l.b(nVar, SystemClock.elapsedRealtime() - elapsedRealtime, c10);
        }
        InputStream a11 = a10.a();
        byte[] c11 = a11 != null ? l.c(a11, a10.b(), this.f6210c) : new byte[0];
        l.d(SystemClock.elapsedRealtime() - elapsedRealtime, nVar, c11, d10);
        if (d10 < 200 || d10 > 299) {
            throw new IOException();
        }
        return new com.android.volley.k(d10, c11, false, SystemClock.elapsedRealtime() - elapsedRealtime, c10);
    }

    public b(a aVar, c cVar) {
        this.f6209b = aVar;
        this.f6208a = aVar;
        this.f6210c = cVar;
    }
}
