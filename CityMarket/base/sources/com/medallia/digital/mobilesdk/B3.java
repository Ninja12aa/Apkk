package com.medallia.digital.mobilesdk;

import java.io.InputStream;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class B3 extends E<String> {

    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23194a;

        public a(String str) {
            this.f23194a = str;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            J1.b("Status: " + B3.this.h());
            if (B3.this.g() != null) {
                try {
                    B3.this.g().a(new C2514d3(B3.this.h(), this.f23194a));
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public B3(E.c cVar, String str, HashMap<String, String> map, JSONObject jSONObject, int i10, C2538h3.a aVar) {
        super(cVar, str, map, jSONObject, i10, aVar);
    }

    public B3(E.c cVar, String str, HashMap<String, String> map, JSONObject jSONObject, String str2, int i10, C2538h3.a aVar) {
        super(cVar, str, map, jSONObject, str2, i10, aVar);
    }

    @Override // com.medallia.digital.mobilesdk.E
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(String str) {
        S3.b().a().execute(new a(str));
    }

    @Override // com.medallia.digital.mobilesdk.E
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String b(InputStream inputStream) {
        try {
            return r4.a(inputStream).toString("UTF-8");
        } catch (Exception unused) {
            a(-44);
            return null;
        }
    }
}
