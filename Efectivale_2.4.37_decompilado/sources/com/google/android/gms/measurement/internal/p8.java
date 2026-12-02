package com.google.android.gms.measurement.internal;

import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import l1.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p8 extends i9 {

    /* renamed from: d, reason: collision with root package name */
    private final Map f8553d;

    /* renamed from: e, reason: collision with root package name */
    public final w3 f8554e;

    /* renamed from: f, reason: collision with root package name */
    public final w3 f8555f;

    /* renamed from: g, reason: collision with root package name */
    public final w3 f8556g;

    /* renamed from: h, reason: collision with root package name */
    public final w3 f8557h;

    /* renamed from: i, reason: collision with root package name */
    public final w3 f8558i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p8(u9 u9Var) {
        super(u9Var);
        this.f8553d = new HashMap();
        b4 F = this.f8546a.F();
        F.getClass();
        this.f8554e = new w3(F, "last_delete_stale", 0L);
        b4 F2 = this.f8546a.F();
        F2.getClass();
        this.f8555f = new w3(F2, "backoff", 0L);
        b4 F3 = this.f8546a.F();
        F3.getClass();
        this.f8556g = new w3(F3, "last_upload", 0L);
        b4 F4 = this.f8546a.F();
        F4.getClass();
        this.f8557h = new w3(F4, "last_upload_attempt", 0L);
        b4 F5 = this.f8546a.F();
        F5.getClass();
        this.f8558i = new w3(F5, "midnight_offset", 0L);
    }

    @Override // com.google.android.gms.measurement.internal.i9
    protected final boolean l() {
        return false;
    }

    final Pair m(String str) {
        o8 o8Var;
        a.C0150a a7;
        h();
        long b7 = this.f8546a.c().b();
        o8 o8Var2 = (o8) this.f8553d.get(str);
        if (o8Var2 != null && b7 < o8Var2.f8523c) {
            return new Pair(o8Var2.f8521a, Boolean.valueOf(o8Var2.f8522b));
        }
        l1.a.b(true);
        long r6 = b7 + this.f8546a.z().r(str, b3.f8066c);
        try {
            a7 = l1.a.a(this.f8546a.f());
        } catch (Exception e6) {
            this.f8546a.b().q().b("Unable to get advertising id", e6);
            o8Var = new o8("", false, r6);
        }
        if (a7 == null) {
            return new Pair("", Boolean.FALSE);
        }
        String a8 = a7.a();
        if (a8 != null) {
            o8Var = new o8(a8, a7.b(), r6);
        } else {
            o8Var = new o8("", a7.b(), r6);
        }
        this.f8553d.put(str, o8Var);
        l1.a.b(false);
        return new Pair(o8Var.f8521a, Boolean.valueOf(o8Var.f8522b));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Pair n(String str, h hVar) {
        if (hVar.i(g.AD_STORAGE)) {
            return m(str);
        }
        return new Pair("", Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String o(String str, boolean z6) {
        String str2;
        h();
        if (z6) {
            str2 = (String) m(str).first;
        } else {
            str2 = "00000000-0000-0000-0000-000000000000";
        }
        MessageDigest t6 = ba.t();
        if (t6 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, t6.digest(str2.getBytes())));
    }
}
