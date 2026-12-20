package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.s1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
final class j7 {

    /* renamed from: d, reason: collision with root package name */
    private static j7 f23735d;

    /* renamed from: a, reason: collision with root package name */
    private i7 f23736a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f23737b = true;

    /* renamed from: c, reason: collision with root package name */
    private boolean f23738c;

    private j7() {
    }

    protected static j7 b() {
        if (f23735d == null) {
            f23735d = new j7();
        }
        return f23735d;
    }

    ArrayList<r1> a() {
        i7 i7Var = this.f23736a;
        if (i7Var != null) {
            return i7Var.b();
        }
        return null;
    }

    boolean c() {
        i7 i7Var = this.f23736a;
        if (i7Var != null) {
            return i7Var.c();
        }
        return false;
    }

    void a(ConfigurationContract configurationContract) {
        MedalliaDigitalBrainConfigurationContract medalliaDigitalBrain;
        if (configurationContract == null || configurationContract.getSdkConfiguration() == null || (medalliaDigitalBrain = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain()) == null) {
            return;
        }
        boolean isTREV2Enabled = medalliaDigitalBrain.isTREV2Enabled();
        this.f23736a = isTREV2Enabled ? new m7() : new l7();
        this.f23736a.a(this.f23737b, this.f23738c);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("TargetEvaluator ");
        sb2.append(isTREV2Enabled ? "V2" : "V1");
        sb2.append(" is running");
        z3.e(sb2.toString());
    }

    void b(ConfigurationContract configurationContract) {
        i7 i7Var = this.f23736a;
        if (i7Var != null) {
            i7Var.a(configurationContract);
        }
    }

    void a(s1.b bVar) {
        i7 i7Var = this.f23736a;
        if (i7Var != null) {
            i7Var.a(bVar);
        }
    }

    void a(boolean z10) {
        i7 i7Var = this.f23736a;
        if (i7Var != null) {
            i7Var.a(z10);
        } else {
            this.f23738c = z10;
        }
    }

    void a(boolean z10, boolean z11) {
        i7 i7Var = this.f23736a;
        if (i7Var == null || !z11) {
            this.f23737b = z10;
        } else {
            i7Var.b(z10);
        }
    }
}
