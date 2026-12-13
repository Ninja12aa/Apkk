package com.google.firebase.storage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.BufferedInputStream;
import java.io.IOException;
import o4.AbstractC1032b;

/* loaded from: classes.dex */
public final class y extends t {
    public n l;
    public M5.e m;

    /* renamed from: n, reason: collision with root package name */
    public volatile Exception f11083n;

    /* renamed from: o, reason: collision with root package name */
    public volatile int f11084o;

    /* renamed from: p, reason: collision with root package name */
    public F0.l f11085p;

    /* renamed from: q, reason: collision with root package name */
    public long f11086q;

    /* renamed from: r, reason: collision with root package name */
    public long f11087r;

    /* renamed from: s, reason: collision with root package name */
    public BufferedInputStream f11088s;

    /* renamed from: t, reason: collision with root package name */
    public N5.a f11089t;

    /* renamed from: u, reason: collision with root package name */
    public String f11090u;

    @Override // com.google.firebase.storage.t
    public final n d() {
        return this.l;
    }

    @Override // com.google.firebase.storage.t
    public final void e() {
        this.m.f4401e = true;
        this.f11083n = j.a(Status.f9978v);
    }

    @Override // com.google.firebase.storage.t
    public final void f() {
        this.f11087r = this.f11086q;
    }

    @Override // com.google.firebase.storage.t
    public final boolean g() {
        throw new UnsupportedOperationException("this operation is not supported on StreamDownloadTask.");
    }

    @Override // com.google.firebase.storage.t
    public final boolean j() {
        throw new UnsupportedOperationException("this operation is not supported on StreamDownloadTask.");
    }

    @Override // com.google.firebase.storage.t
    public final void k() {
        if (this.f11083n != null) {
            o(64, false);
            return;
        }
        if (o(4, false)) {
            v vVar = new v(this, 0);
            w wVar = new w();
            wVar.f11076a = this;
            wVar.f11078c = vVar;
            this.f11088s = new BufferedInputStream(wVar);
            try {
                wVar.b();
                F0.l lVar = this.f11085p;
                if (lVar != null) {
                    try {
                        lVar.G(this.f11088s);
                    } catch (Exception e9) {
                        Log.w("StreamDownloadTask", "Exception occurred calling doInBackground.", e9);
                        this.f11083n = e9;
                    }
                }
            } catch (IOException e10) {
                Log.d("StreamDownloadTask", "Initial opening of Stream failed", e10);
                this.f11083n = e10;
            }
            if (this.f11088s == null) {
                this.f11089t.o();
                this.f11089t = null;
            }
            if (this.f11083n == null && this.f11069h == 4) {
                o(4, false);
                o(128, false);
                return;
            }
            if (o(this.f11069h == 32 ? 256 : 64, false)) {
                return;
            }
            Log.w("StreamDownloadTask", "Unable to change download task to final state from " + this.f11069h);
        }
    }

    @Override // com.google.firebase.storage.t
    public final void l() {
        AbstractC1032b.f14626d.execute(new com.google.android.material.timepicker.e(this, 1));
    }

    @Override // com.google.firebase.storage.t
    public final s n() {
        return new x(this, j.b(this.f11083n, this.f11084o));
    }
}
