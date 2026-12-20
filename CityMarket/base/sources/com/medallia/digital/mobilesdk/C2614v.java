package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import java.net.URLEncoder;
import java.util.HashMap;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2614v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f25373b = "sdkVersion";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f25374c = "osType";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2538h3 f25375a;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.v$a */
    public class a implements C2538h3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2532g3 f25376a;

        public a(InterfaceC2532g3 interfaceC2532g3) {
            this.f25376a = interfaceC2532g3;
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            R1 r1A = C2614v.this.a(c2502b3);
            J1.c("Get access token error = " + c2502b3.a());
            InterfaceC2532g3 interfaceC2532g3 = this.f25376a;
            if (interfaceC2532g3 != null) {
                interfaceC2532g3.a(r1A);
            }
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            R1.a aVarA = C2518e1.c().a(c2514d3 != null ? c2514d3.b() : null);
            if (aVarA == null) {
                J1.e("Access Token updated successfully");
                C2561l2.c().a(C2638z3.a.ACCESS_TOKEN, C2518e1.c().a() != null ? C2518e1.c().a().a() : null);
                this.f25376a.onSuccess(null);
            } else {
                J1.c("Could not parse access token");
                InterfaceC2532g3 interfaceC2532g3 = this.f25376a;
                if (interfaceC2532g3 != null) {
                    interfaceC2532g3.a(new C2620w0(aVarA));
                }
            }
        }
    }

    public C2614v(C2538h3 c2538h3) {
        this.f25375a = c2538h3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public R1 a(C2502b3 c2502b3) {
        C2620w0 c2620w0;
        if (C2502b3.a.NO_CONNECTION.equals(c2502b3.a())) {
            c2620w0 = new C2620w0(R1.a.f24254g);
        } else {
            c2620w0 = C2502b3.a.TIMEOUT.equals(c2502b3.a()) ? new C2620w0(R1.a.f24255h) : new C2620w0(R1.a.f24249d);
        }
        J1.c(c2620w0.getMessage());
        return c2620w0;
    }

    private HashMap<String, String> a() {
        HashMap<String, String> map = new HashMap<>();
        try {
            map.put(f25373b, URLEncoder.encode("4.11.3", "UTF-8"));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
        try {
            map.put(f25374c, URLEncoder.encode("android", "UTF-8"));
        } catch (Exception e11) {
            J1.c(e11.getMessage());
        }
        return map;
    }

    private boolean b() {
        return System.currentTimeMillis() - C2518e1.c().a().b() > C2518e1.c().a().e() - C2555k2.f().b();
    }

    public HashMap<String, String> a(C2555k2.c cVar) {
        HashMap<String, String> map = new HashMap<>();
        if (cVar == C2555k2.c.ACCESS_TOKEN && C2518e1.c().a() != null && !TextUtils.isEmpty(C2518e1.c().a().a())) {
            map.put("Authorization", "Bearer_" + C2518e1.c().a().a());
            return map;
        }
        if (cVar == C2555k2.c.API_TOKEN && C2518e1.c().b() != null && !TextUtils.isEmpty(C2518e1.c().b().a())) {
            map.put("Authorization", "Bearer_" + C2518e1.c().b().a());
        }
        return map;
    }

    public HashMap<String, String> a(String str) {
        HashMap<String, String> map = new HashMap<>();
        map.put("Authorization", "Bearer_" + str);
        return map;
    }

    public void a(InterfaceC2532g3<Void> interfaceC2532g3) {
        if (C2518e1.c().b() == null) {
            if (interfaceC2532g3 != null) {
                interfaceC2532g3.a(new C2620w0(R1.a.f24256i));
                return;
            }
            return;
        }
        if (C2518e1.c().a() == null) {
            String strA = C2561l2.c().a(C2638z3.a.ACCESS_TOKEN);
            if (!TextUtils.isEmpty(strA)) {
                C2518e1.c().a(ModelFactory.getInstance().createAccessToken(strA));
                if (C2518e1.c().a() == null) {
                    if (interfaceC2532g3 != null) {
                        interfaceC2532g3.a(new C2620w0(R1.a.f24257j));
                        return;
                    }
                    return;
                }
            }
        }
        if (C2518e1.c().a() != null && !b()) {
            interfaceC2532g3.onSuccess(null);
            return;
        }
        if (!TextUtils.isEmpty(C2518e1.c().b().b())) {
            J1.b("Get and store access token started");
            this.f25375a.b(C2518e1.c().b().b(), a(), a(C2555k2.c.API_TOKEN), null, C2555k2.f().i().a().a().intValue(), new a(interfaceC2532g3));
        } else if (interfaceC2532g3 != null) {
            interfaceC2532g3.a(new C2620w0(R1.a.f24251e));
        }
    }
}
