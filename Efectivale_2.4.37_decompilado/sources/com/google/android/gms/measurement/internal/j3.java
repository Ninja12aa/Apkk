package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f8348b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8349e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ Object f8350f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Object f8351g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ Object f8352h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ m3 f8353i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j3(m3 m3Var, int i6, String str, Object obj, Object obj2, Object obj3) {
        this.f8353i = m3Var;
        this.f8348b = i6;
        this.f8349e = str;
        this.f8350f = obj;
        this.f8351g = obj2;
        this.f8352h = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c7;
        long j6;
        char c8;
        long j7;
        b4 F = this.f8353i.f8546a.F();
        if (F.n()) {
            m3 m3Var = this.f8353i;
            c7 = m3Var.f8427c;
            if (c7 == 0) {
                if (m3Var.f8546a.z().H()) {
                    m3 m3Var2 = this.f8353i;
                    m3Var2.f8546a.d();
                    m3Var2.f8427c = 'C';
                } else {
                    m3 m3Var3 = this.f8353i;
                    m3Var3.f8546a.d();
                    m3Var3.f8427c = 'c';
                }
            }
            m3 m3Var4 = this.f8353i;
            j6 = m3Var4.f8428d;
            if (j6 < 0) {
                m3Var4.f8546a.z().q();
                m3Var4.f8428d = 73000L;
            }
            char charAt = "01VDIWEA?".charAt(this.f8348b);
            m3 m3Var5 = this.f8353i;
            c8 = m3Var5.f8427c;
            j7 = m3Var5.f8428d;
            String str = "2" + charAt + c8 + j7 + ":" + m3.A(true, this.f8349e, this.f8350f, this.f8351g, this.f8352h);
            if (str.length() > 1024) {
                str = this.f8349e.substring(0, 1024);
            }
            z3 z3Var = F.f8116d;
            if (z3Var != null) {
                z3Var.b(str, 1L);
                return;
            }
            return;
        }
        Log.println(6, this.f8353i.C(), "Persisted config not initialized. Not logging error/warn");
    }
}
