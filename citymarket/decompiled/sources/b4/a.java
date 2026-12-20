package b4;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import kb.h;
import kb.n;
import n9.m;
import org.json.JSONException;
import org.json.JSONObject;
import u3.g0;
import va.b0;
import va.c0;
import va.d0;
import va.e0;
import va.u;
import va.y;

/* loaded from: classes.dex */
public abstract class a {
    private static void a(JSONObject jSONObject, u uVar) {
        JSONObject jSONObject2 = new JSONObject();
        Iterator it = uVar.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            jSONObject2.put((String) mVar.c(), mVar.d());
        }
        jSONObject.put("headers", jSONObject2);
    }

    private static boolean b(u uVar) {
        String l10 = uVar.l(HttpHeaders.CONTENT_ENCODING);
        return (l10 == null || l10.equalsIgnoreCase("identity") || l10.equalsIgnoreCase("gzip")) ? false : true;
    }

    private static boolean c(int i10) {
        return (i10 == 200 || i10 == 201 || i10 == 304 || i10 == 303 || i10 == 202) ? false : true;
    }

    private static void d(String str, JSONObject jSONObject, boolean z10) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(str, jSONObject);
            e(jSONObject2.toString(), z10);
        } catch (JSONException unused) {
        }
    }

    private static void e(String str, boolean z10) {
        if (z10) {
            g0.f34465j.p(1, "Genexus-HTTP", str);
        } else {
            g0.f34465j.q(1, "Genexus-HTTP", str);
        }
    }

    public static void f(b0 b0Var, IOException iOException) {
        int s10 = g0.f34465j.s(1);
        if (s10 >= 1) {
            String vVar = b0Var.j().toString();
            String name = iOException.getClass().getName();
            if (s10 < 4) {
                g0.f34465j.o(1, "Genexus-HTTP", String.format("Error (%s) from %s", name, vVar), iOException);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ImagesContract.URL, b0Var.j().toString());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("class", name);
                jSONObject2.put("message", iOException.getMessage());
                jSONObject.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, jSONObject2);
                jSONObject.put("localizedDescription", iOException.getLocalizedMessage());
                d("requestFail", jSONObject, true);
            } catch (JSONException unused) {
            }
        }
    }

    public static void g(b0 b0Var) {
        int s10 = g0.f34465j.s(1);
        if (s10 >= 3) {
            String vVar = b0Var.j().toString();
            String h10 = b0Var.h();
            if (s10 < 4) {
                e(String.format("Request (%s) to %s ", h10, vVar), false);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ImagesContract.URL, vVar);
                jSONObject.put(FirebaseAnalytics.Param.METHOD, h10);
                a(jSONObject, b0Var.f());
                h(b0Var, jSONObject);
                d("request", jSONObject, false);
            } catch (JSONException unused) {
            }
        }
    }

    private static void h(b0 b0Var, JSONObject jSONObject) {
        String k02;
        c0 a10 = b0Var.a();
        if (a10 != null) {
            try {
                if (b(b0Var.f())) {
                    k02 = "(encoded body omitted)";
                } else if (a10.d()) {
                    k02 = "(duplex request body omitted)";
                } else if (a10.e()) {
                    k02 = "(one-shot body omitted)";
                } else if (a10 instanceof d) {
                    k02 = "(binary stream body omitted)";
                } else {
                    kb.f fVar = new kb.f();
                    a10.f(fVar);
                    y b10 = a10.b();
                    Charset charset = StandardCharsets.UTF_8;
                    if (b10 != null) {
                        charset = b10.c(charset);
                    }
                    k02 = b.f5237a.a(fVar) ? fVar.k0(charset) : "(byte body omitted)";
                }
                jSONObject.put("body", k02);
            } catch (IOException | JSONException unused) {
            }
        }
    }

    public static void i(b0 b0Var, d0 d0Var) {
        int s10 = g0.f34465j.s(1);
        if (s10 >= 3) {
            String vVar = b0Var.j().toString();
            int e10 = d0Var.e();
            if (s10 < 4) {
                e(String.format("Response (%s) from %s", Integer.valueOf(e10), vVar), c(e10));
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ImagesContract.URL, vVar);
                jSONObject.put("statusCode", e10);
                a(jSONObject, d0Var.k());
                j(d0Var, jSONObject);
                d("response", jSONObject, c(e10));
            } catch (JSONException unused) {
            }
        }
    }

    private static void j(d0 d0Var, JSONObject jSONObject) {
        Long l10;
        String k02;
        try {
            e0 a10 = d0Var.a();
            if (a10 != null) {
                if (b(d0Var.k())) {
                    k02 = "(encoded body omitted)";
                } else {
                    h e10 = a10.e();
                    e10.t0(Long.MAX_VALUE);
                    kb.f l11 = e10.l();
                    Long valueOf = Long.valueOf(a10.c());
                    if ("gzip".equalsIgnoreCase(d0Var.h(HttpHeaders.CONTENT_ENCODING))) {
                        l10 = Long.valueOf(l11.N());
                        n nVar = new n(l11.clone());
                        try {
                            l11 = new kb.f();
                            l11.S0(nVar);
                            nVar.close();
                        } catch (Throwable th) {
                            try {
                                nVar.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } else {
                        l10 = null;
                    }
                    y d10 = a10.d();
                    Charset charset = StandardCharsets.UTF_8;
                    if (d10 != null) {
                        charset = d10.c(charset);
                    }
                    jSONObject.put("bytes", l11.N());
                    if (l10 != null) {
                        jSONObject.put("gzipped-byte", l10);
                    }
                    if (!b.f5237a.a(l11)) {
                        jSONObject.put("data", "(byte body omitted)");
                        return;
                    } else if (valueOf.longValue() == 0) {
                        return;
                    } else {
                        k02 = l11.clone().k0(charset);
                    }
                }
                jSONObject.put("data", k02);
            }
        } catch (IOException | JSONException unused) {
        }
    }
}
