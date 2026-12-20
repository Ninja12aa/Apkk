package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.MutableContextWrapper;
import com.medallia.digital.mobilesdk.MedalliaWebView;
import java.util.HashMap;

/* loaded from: classes3.dex */
final class v8 {

    /* renamed from: e, reason: collision with root package name */
    private static v8 f24525e;

    /* renamed from: a, reason: collision with root package name */
    private MedalliaWebView.f f24526a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<MedalliaWebView.f, MedalliaWebView> f24527b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private ConfigurationContract f24528c;

    /* renamed from: d, reason: collision with root package name */
    private long f24529d;

    class a extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MedalliaWebView.f f24530a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h2 f24531b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ MedalliaWebView.e f24532c;

        a(MedalliaWebView.f fVar, h2 h2Var, MedalliaWebView.e eVar) {
            this.f24530a = fVar;
            this.f24531b = h2Var;
            this.f24532c = eVar;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            MedalliaWebView medalliaWebView = (MedalliaWebView) v8.this.f24527b.get(this.f24530a);
            if (medalliaWebView == null || this.f24530a != MedalliaWebView.f.preload || medalliaWebView.getFormData() == null || !medalliaWebView.getFormData().equals(this.f24531b)) {
                if (medalliaWebView != null) {
                    v8.this.a(this.f24530a);
                }
                if (q3.b().e()) {
                    v8 v8Var = v8.this;
                    v8Var.a(v8Var.f24526a);
                }
                MedalliaWebView a10 = v8.this.a(this.f24530a, this.f24531b);
                a10.setConfiguration(v8.this.f24528c);
                v8.this.f24527b.put(this.f24530a, a10);
                a10.load(this.f24532c);
            }
        }
    }

    private v8() {
    }

    protected ConfigurationContract a() {
        return this.f24528c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MedalliaWebView a(MedalliaWebView.f fVar, h2 h2Var) {
        this.f24526a = fVar;
        MutableContextWrapper d10 = g4.c().d();
        long j10 = 1 + this.f24529d;
        this.f24529d = j10;
        MedalliaWebView medalliaWebView = new MedalliaWebView(d10, fVar, h2Var, j10);
        medalliaWebView.loadUrl("about:blank");
        return medalliaWebView;
    }

    protected static v8 b() {
        if (f24525e == null) {
            f24525e = new v8();
        }
        return f24525e;
    }

    protected MedalliaWebView c(MedalliaWebView.f fVar) {
        return this.f24527b.get(fVar);
    }

    protected void b(MedalliaWebView.f fVar) {
        MedalliaWebView c10;
        if (fVar == null || (c10 = c(fVar)) == null) {
            return;
        }
        a(c10, true);
    }

    protected HashMap<MedalliaWebView.f, MedalliaWebView> c() {
        return this.f24527b;
    }

    protected void a(ConfigurationContract configurationContract) {
        this.f24528c = configurationContract;
    }

    protected void a(MedalliaWebView.f fVar) {
        if (fVar == MedalliaWebView.f.preload) {
            return;
        }
        a(this.f24527b.get(fVar));
    }

    public void a(MedalliaWebView.f fVar, h2 h2Var, m2 m2Var, z4 z4Var, boolean z10, boolean z11, int i10, int i11, boolean z12, Integer num) {
        MedalliaWebView medalliaWebView = new MedalliaWebView(g4.c().d(), true, m2Var, MedalliaWebView.f.showForm, h2Var, 0L, z4Var, z10, z11, i10, i11, z12, num);
        medalliaWebView.loadUrl("about:blank");
        medalliaWebView.load(null);
        medalliaWebView.setType(fVar);
        this.f24526a = fVar;
        this.f24527b.put(fVar, medalliaWebView);
    }

    protected void a(MedalliaWebView medalliaWebView) {
        a(medalliaWebView, false);
    }

    protected void a(MedalliaWebView medalliaWebView, boolean z10) {
        MedalliaWebView medalliaWebView2;
        if (medalliaWebView == null || z10 || medalliaWebView.isPreload() || (medalliaWebView2 = this.f24527b.get(medalliaWebView.getWebViewType())) == null || medalliaWebView2.getWebViewId() != medalliaWebView.getWebViewId()) {
            return;
        }
        medalliaWebView2.clearAndDestroy();
        this.f24527b.remove(medalliaWebView.getWebViewType());
    }

    protected void a(h2 h2Var, MedalliaWebView.e eVar, MedalliaWebView.f fVar) {
        try {
            ((Activity) g4.c().d().getBaseContext()).runOnUiThread(new a(fVar, h2Var, eVar));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
