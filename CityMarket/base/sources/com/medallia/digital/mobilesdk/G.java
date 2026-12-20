package com.medallia.digital.mobilesdk;

import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f23542a;

    public class a implements X0.f<JSONObject> {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.X0.f
        public void a() {
        }

        @Override // com.medallia.digital.mobilesdk.X0.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(JSONObject jSONObject) {
            if (jSONObject != null) {
                X.b(jSONObject.toString());
                V.c().a(new PropertyConfigurationContract(jSONObject));
            }
            if (A1.b().a("com.medallia.digital.mobilesdk.MedalliaFullFormActivity") || A1.b().a("com.medallia.digital.mobilesdk.MedalliaModalFormActivity")) {
                return;
            }
            s4.b().b(MedalliaWebView.f.preload);
            G.this.f23542a.a(X0.e().f());
        }
    }

    public G(F f10) {
        this.f23542a = f10;
    }

    public void a(String str) {
        X0.e().a(str, new a());
    }

    public void a(Locale locale, boolean z10) {
        if (locale == null) {
            return;
        }
        G1.e().a(locale);
        if (z10) {
            a(G1.e().d());
        }
    }

    public boolean a() {
        if (G1.e().c() != null) {
            return false;
        }
        return G1.e().i();
    }
}
