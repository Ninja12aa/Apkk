package com.squareup.picasso;

import android.net.NetworkInfo;
import com.squareup.picasso.p;
import com.squareup.picasso.t;
import java.io.IOException;
import va.b0;
import va.d;
import va.d0;
import va.e0;

/* loaded from: classes3.dex */
class n extends t {

    /* renamed from: a, reason: collision with root package name */
    private final u7.b f25908a;

    /* renamed from: b, reason: collision with root package name */
    private final v f25909b;

    static class a extends IOException {
        a(String str) {
            super(str);
        }
    }

    static final class b extends IOException {

        /* renamed from: a, reason: collision with root package name */
        final int f25910a;

        /* renamed from: b, reason: collision with root package name */
        final int f25911b;

        b(int i10, int i11) {
            super("HTTP " + i10);
            this.f25910a = i10;
            this.f25911b = i11;
        }
    }

    n(u7.b bVar, v vVar) {
        this.f25908a = bVar;
        this.f25909b = vVar;
    }

    private static b0 j(r rVar, int i10) {
        va.d dVar;
        if (i10 == 0) {
            dVar = null;
        } else if (m.a(i10)) {
            dVar = va.d.f34901o;
        } else {
            d.a aVar = new d.a();
            if (!m.b(i10)) {
                aVar.d();
            }
            if (!m.c(i10)) {
                aVar.e();
            }
            dVar = aVar.a();
        }
        b0.a m10 = new b0.a().m(rVar.f25959d.toString());
        if (dVar != null) {
            m10.c(dVar);
        }
        return m10.b();
    }

    @Override // com.squareup.picasso.t
    public boolean c(r rVar) {
        String scheme = rVar.f25959d.getScheme();
        return "http".equals(scheme) || "https".equals(scheme);
    }

    @Override // com.squareup.picasso.t
    int e() {
        return 2;
    }

    @Override // com.squareup.picasso.t
    public t.a f(r rVar, int i10) {
        d0 a10 = this.f25908a.a(j(rVar, i10));
        e0 a11 = a10.a();
        if (!a10.isSuccessful()) {
            a11.close();
            throw new b(a10.e(), rVar.f25958c);
        }
        p.e eVar = a10.c() == null ? p.e.NETWORK : p.e.DISK;
        if (eVar == p.e.DISK && a11.c() == 0) {
            a11.close();
            throw new a("Received response with 0 content-length header.");
        }
        if (eVar == p.e.NETWORK && a11.c() > 0) {
            this.f25909b.f(a11.c());
        }
        return new t.a(a11.e(), eVar);
    }

    @Override // com.squareup.picasso.t
    boolean h(boolean z10, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    @Override // com.squareup.picasso.t
    boolean i() {
        return true;
    }
}
