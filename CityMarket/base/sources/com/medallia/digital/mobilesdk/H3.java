package com.medallia.digital.mobilesdk;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class H3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static H3 f23808d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private G3 f23809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23810b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23811c;

    private H3() {
    }

    public static H3 b() {
        if (f23808d == null) {
            f23808d = new H3();
        }
        return f23808d;
    }

    public ArrayList<C2625x0> a() {
        G3 g10 = this.f23809a;
        if (g10 != null) {
            return g10.b();
        }
        return null;
    }

    public void a(ConfigurationContract configurationContract) {
        if (configurationContract == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null) {
            return;
        }
        I3 i10 = new I3();
        this.f23809a = i10;
        i10.a(this.f23810b, this.f23811c);
        J1.e("TargetEvaluator (V2) is running");
    }

    public void a(C2630y0.b bVar) {
        G3 g10 = this.f23809a;
        if (g10 != null) {
            g10.a(bVar);
        }
    }

    public void a(boolean z10) {
        G3 g10 = this.f23809a;
        if (g10 != null) {
            g10.a(z10);
        } else {
            this.f23811c = z10;
        }
    }

    public void a(boolean z10, boolean z11) {
        G3 g10 = this.f23809a;
        if (g10 == null || !z11) {
            this.f23810b = z10;
        } else {
            g10.b(z10);
        }
    }

    public void b(ConfigurationContract configurationContract) {
        G3 g10 = this.f23809a;
        if (g10 != null) {
            g10.a(configurationContract);
        }
    }

    public boolean c() {
        G3 g10 = this.f23809a;
        if (g10 != null) {
            return g10.isEnabled();
        }
        return false;
    }
}
