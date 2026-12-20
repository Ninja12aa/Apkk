package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.medallia.digital.mobilesdk.c7;
import com.medallia.digital.mobilesdk.f4;
import com.medallia.digital.mobilesdk.h6;
import com.medallia.digital.mobilesdk.n6;
import com.medallia.digital.mobilesdk.q4;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes3.dex */
class w {

    /* renamed from: b, reason: collision with root package name */
    private static final String f24534b = "sdkVersion";

    /* renamed from: c, reason: collision with root package name */
    private static final String f24535c = "osType";

    /* renamed from: a, reason: collision with root package name */
    private final n6 f24536a;

    class a implements n6.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ m6 f24537a;

        a(m6 m6Var) {
            this.f24537a = m6Var;
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            f4 a10 = w.this.a(h6Var);
            z3.c("Get access token error = " + h6Var.a());
            m6 m6Var = this.f24537a;
            if (m6Var != null) {
                m6Var.a(a10);
            }
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            f4.a a10 = u2.c().a(j6Var != null ? j6Var.b() : null);
            if (a10 == null) {
                z3.e("Access Token updated successfully");
                r4.f().a(c7.a.ACCESS_TOKEN, u2.c().a() != null ? u2.c().a().a() : null);
                this.f24537a.a((m6) null);
            } else {
                z3.c("Could not parse access token");
                m6 m6Var = this.f24537a;
                if (m6Var != null) {
                    m6Var.a((f4) new q1(a10));
                }
            }
        }
    }

    w(n6 n6Var) {
        this.f24536a = n6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f4 a(h6 h6Var) {
        q1 q1Var = h6.a.NO_CONNECTION.equals(h6Var.a()) ? new q1(f4.a.f23391j) : h6.a.TIMEOUT.equals(h6Var.a()) ? new q1(f4.a.f23392k) : new q1(f4.a.f23388g);
        z3.c(q1Var.getMessage());
        return q1Var;
    }

    private boolean b() {
        return System.currentTimeMillis() - u2.c().a().b() > u2.c().a().e() - q4.h().b();
    }

    private HashMap<String, String> a() {
        HashMap<String, String> hashMap = new HashMap<>();
        try {
            hashMap.put(f24534b, URLEncoder.encode("4.4.0", "UTF-8"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        try {
            hashMap.put(f24535c, URLEncoder.encode("android", "UTF-8"));
        } catch (Exception e11) {
            z3.c(e11.getMessage());
        }
        return hashMap;
    }

    HashMap<String, String> a(q4.c cVar) {
        String format;
        HashMap<String, String> hashMap = new HashMap<>();
        if (cVar == q4.c.ACCESS_TOKEN && u2.c().a() != null && !TextUtils.isEmpty(u2.c().a().a())) {
            format = String.format("%s%s", "Bearer_", u2.c().a().a());
        } else {
            if (cVar != q4.c.API_TOKEN || u2.c().b() == null || TextUtils.isEmpty(u2.c().b().a())) {
                return hashMap;
            }
            format = String.format("%s%s", "Bearer_", u2.c().b().a());
        }
        hashMap.put(HttpHeaders.AUTHORIZATION, format);
        return hashMap;
    }

    HashMap<String, String> a(String str) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(HttpHeaders.AUTHORIZATION, String.format("%s%s", "Bearer_", str));
        return hashMap;
    }

    protected void a(m6<Void> m6Var) {
        if (u2.c().b() == null) {
            if (m6Var != null) {
                m6Var.a(new q1(f4.a.f23393l));
                return;
            }
            return;
        }
        if (u2.c().a() == null) {
            String a10 = r4.f().a(c7.a.ACCESS_TOKEN);
            if (!TextUtils.isEmpty(a10)) {
                u2.c().a(ModelFactory.getInstance().createAccessToken(a10));
                if (u2.c().a() == null) {
                    if (m6Var != null) {
                        m6Var.a(new q1(f4.a.f23394m));
                        return;
                    }
                    return;
                }
            }
        }
        if (u2.c().a() != null && !b()) {
            m6Var.a((m6<Void>) null);
            return;
        }
        if (!TextUtils.isEmpty(u2.c().b().b())) {
            z3.b("Get and store access token started");
            this.f24536a.b(u2.c().b().b(), a(), a(q4.c.API_TOKEN), null, q4.h().k().a().a().intValue(), new a(m6Var));
        } else if (m6Var != null) {
            m6Var.a(new q1(f4.a.f23389h));
        }
    }
}
