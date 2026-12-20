package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.MutableContextWrapper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class s4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static s4 f25291e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MedalliaWebView.f f25292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<MedalliaWebView.f, MedalliaWebView> f25293b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConfigurationContract f25294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f25295d;

    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MedalliaWebView.f f25296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Boolean f25297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ O0 f25298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Boolean f25299d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ MedalliaWebView.e f25300e;

        public a(MedalliaWebView.f fVar, Boolean bool, O0 o10, Boolean bool2, MedalliaWebView.e eVar) {
            this.f25296a = fVar;
            this.f25297b = bool;
            this.f25298c = o10;
            this.f25299d = bool2;
            this.f25300e = eVar;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            MedalliaWebView medalliaWebView = (MedalliaWebView) s4.this.f25293b.get(this.f25296a);
            if (!this.f25297b.booleanValue()) {
                if (!this.f25299d.booleanValue() || medalliaWebView == null) {
                    return;
                }
                medalliaWebView.load(this.f25300e);
                return;
            }
            if (medalliaWebView == null || this.f25296a != MedalliaWebView.f.preload || medalliaWebView.getFormData() == null || !medalliaWebView.getFormData().equals(this.f25298c)) {
                if (medalliaWebView != null) {
                    s4.this.a(this.f25296a);
                }
                if (A1.b().e()) {
                    s4 s4Var = s4.this;
                    s4Var.a(s4Var.f25292a);
                }
                MedalliaWebView medalliaWebViewA = s4.this.a(this.f25296a, this.f25298c);
                medalliaWebViewA.setConfiguration(s4.this.f25294c);
                s4.this.f25293b.put(this.f25296a, medalliaWebViewA);
                if (this.f25299d.booleanValue()) {
                    medalliaWebViewA.load(this.f25300e);
                }
            }
        }
    }

    private s4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MedalliaWebView a(MedalliaWebView.f fVar, O0 o10) {
        this.f25292a = fVar;
        MutableContextWrapper mutableContextWrapperD = S1.c().d();
        long j10 = 1 + this.f25295d;
        this.f25295d = j10;
        MedalliaWebView medalliaWebView = new MedalliaWebView(mutableContextWrapperD, fVar, o10, j10);
        medalliaWebView.loadUrl("about:blank");
        return medalliaWebView;
    }

    public static s4 b() {
        if (f25291e == null) {
            f25291e = new s4();
        }
        return f25291e;
    }

    public ConfigurationContract a() {
        return this.f25294c;
    }

    public void a(ConfigurationContract configurationContract) {
        this.f25294c = configurationContract;
    }

    public void a(MedalliaWebView.f fVar) {
        if (fVar == MedalliaWebView.f.preload) {
            return;
        }
        a(this.f25293b.get(fVar));
    }

    public void a(MedalliaWebView.f fVar, O0 o10, V0 v10, C2607t2 c2607t2, boolean z10, boolean z11, int i10, int i11, boolean z12, Integer num) {
        MedalliaWebView medalliaWebView = new MedalliaWebView(S1.c().d(), true, v10, MedalliaWebView.f.showForm, o10, 0L, c2607t2, z10, z11, i10, i11, z12, num);
        medalliaWebView.loadUrl("about:blank");
        medalliaWebView.load(null);
        medalliaWebView.setType(fVar);
        this.f25292a = fVar;
        this.f25293b.put(fVar, medalliaWebView);
    }

    public void a(MedalliaWebView medalliaWebView) {
        a(medalliaWebView, false);
    }

    public void a(MedalliaWebView medalliaWebView, boolean z10) {
        MedalliaWebView medalliaWebView2;
        if (medalliaWebView == null || z10 || medalliaWebView.isPreload() || (medalliaWebView2 = this.f25293b.get(medalliaWebView.getWebViewType())) == null || medalliaWebView2.getWebViewId() != medalliaWebView.getWebViewId()) {
            return;
        }
        medalliaWebView2.clearAndDestroy();
        this.f25293b.remove(medalliaWebView.getWebViewType());
    }

    public void a(O0 o10, MedalliaWebView.e eVar, MedalliaWebView.f fVar, Boolean bool, Boolean bool2) {
        try {
            ((Activity) S1.c().d().getBaseContext()).runOnUiThread(new a(fVar, bool, o10, bool2, eVar));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void b(MedalliaWebView.f fVar) {
        MedalliaWebView medalliaWebViewC;
        if (fVar == null || (medalliaWebViewC = c(fVar)) == null) {
            return;
        }
        a(medalliaWebViewC, true);
    }

    public MedalliaWebView c(MedalliaWebView.f fVar) {
        return this.f25293b.get(fVar);
    }

    public HashMap<MedalliaWebView.f, MedalliaWebView> c() {
        return this.f25293b;
    }
}
