package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.e0;
import com.medallia.digital.mobilesdk.n6;
import java.io.InputStream;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class d7 extends e0<String> {

    class a extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23259a;

        a(String str) {
            this.f23259a = str;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            z3.b("Status: " + d7.this.h());
            if (d7.this.g() != null) {
                try {
                    d7.this.g().a(new j6(d7.this.h(), this.f23259a));
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    protected d7(e0.d dVar, String str, HashMap<String, String> hashMap, JSONObject jSONObject, int i10, n6.a aVar) {
        super(dVar, str, hashMap, jSONObject, i10, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.e0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public String b(InputStream inputStream) {
        try {
            return u8.a(inputStream).toString("UTF-8");
        } catch (Exception unused) {
            a(-44);
            return null;
        }
    }

    protected d7(e0.d dVar, String str, HashMap<String, String> hashMap, JSONObject jSONObject, String str2, int i10, n6.a aVar) {
        super(dVar, str, hashMap, jSONObject, str2, i10, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.e0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(String str) {
        v7.b().a().execute(new a(str));
    }
}
