package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import com.squareup.picasso.r;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class s {

    /* renamed from: h, reason: collision with root package name */
    private static final AtomicInteger f25993h = new AtomicInteger();

    /* renamed from: a, reason: collision with root package name */
    private final p f25994a;

    /* renamed from: b, reason: collision with root package name */
    private final r.b f25995b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f25996c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f25997d = true;

    /* renamed from: e, reason: collision with root package name */
    private int f25998e;

    /* renamed from: f, reason: collision with root package name */
    private int f25999f;

    /* renamed from: g, reason: collision with root package name */
    private Object f26000g;

    s(p pVar, Uri uri, int i10) {
        if (pVar.f25930n) {
            throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
        }
        this.f25994a = pVar;
        this.f25995b = new r.b(uri, i10, pVar.f25927k);
    }

    private r a(long j10) {
        int andIncrement = f25993h.getAndIncrement();
        r a10 = this.f25995b.a();
        a10.f25956a = andIncrement;
        a10.f25957b = j10;
        boolean z10 = this.f25994a.f25929m;
        if (z10) {
            w.t("Main", "created", a10.g(), a10.toString());
        }
        r l10 = this.f25994a.l(a10);
        if (l10 != a10) {
            l10.f25956a = andIncrement;
            l10.f25957b = j10;
            if (z10) {
                w.t("Main", "changed", l10.d(), "into " + l10);
            }
        }
        return l10;
    }

    public Bitmap b() {
        long nanoTime = System.nanoTime();
        w.d();
        if (this.f25996c) {
            throw new IllegalStateException("Fit cannot be used with get.");
        }
        if (!this.f25995b.b()) {
            return null;
        }
        r a10 = a(nanoTime);
        h hVar = new h(this.f25994a, a10, this.f25998e, this.f25999f, this.f26000g, w.g(a10, new StringBuilder()));
        p pVar = this.f25994a;
        return c.g(pVar, pVar.f25921e, pVar.f25922f, pVar.f25923g, hVar).t();
    }

    public s c(int i10, int i11) {
        this.f25995b.c(i10, i11);
        return this;
    }
}
