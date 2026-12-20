package b4;

import android.util.Pair;
import com.google.common.net.HttpHeaders;
import i2.w;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u3.g0;
import va.b0;
import va.d0;
import x3.v;
import y3.m0;
import y3.o0;

/* loaded from: classes.dex */
public class f implements o0 {

    /* renamed from: a, reason: collision with root package name */
    private JSONArray f5253a;

    /* renamed from: b, reason: collision with root package name */
    private int f5254b;

    /* renamed from: c, reason: collision with root package name */
    private Date f5255c;

    /* renamed from: d, reason: collision with root package name */
    private int f5256d;

    /* renamed from: e, reason: collision with root package name */
    private String f5257e;

    private f() {
        this.f5253a = new JSONArray();
        this.f5255c = new Date(0L);
        this.f5256d = 0;
    }

    public static f g(int i10, String str) {
        f fVar = new f();
        fVar.m(i10, str);
        return fVar;
    }

    public static f h(IOException iOException) {
        return g(1, g0.f34461f.j(iOException));
    }

    public static String i(d0 d0Var) {
        String h10 = d0Var.h(HttpHeaders.LOCATION);
        return (h10 == null || !v.d(h10)) ? "" : h10;
    }

    private boolean j(d0 d0Var, boolean z10) {
        try {
            return k(d0Var.a().f(), z10);
        } catch (IOException e10) {
            g0.f34465j.a("readEntity", e10);
            l(6, e10.getClass().getName());
            return false;
        }
    }

    private boolean k(String str, boolean z10) {
        try {
            this.f5253a = new JSONArray(str);
            return true;
        } catch (JSONException unused) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (z10 && jSONObject.names() != null && jSONObject.names().length() > 0) {
                    String string = jSONObject.names().getString(0);
                    JSONArray optJSONArray = jSONObject.optJSONArray(string);
                    if (optJSONArray != null) {
                        this.f5253a = optJSONArray;
                        return true;
                    }
                    JSONObject optJSONObject = jSONObject.optJSONObject(string);
                    if (optJSONObject != null) {
                        this.f5253a.put(optJSONObject);
                        return true;
                    }
                }
                this.f5253a.put(jSONObject);
                return true;
            } catch (JSONException e10) {
                g0.f34465j.a("readJson", e10);
                m(6, e10.getMessage());
                return false;
            }
        }
    }

    private void l(int i10, String str) {
        m(i10, g0.f34473r.n(w.f29160a, str));
    }

    private void m(int i10, String str) {
        this.f5256d = i10;
        this.f5257e = str;
    }

    @Override // y3.o0
    public String a() {
        return this.f5257e;
    }

    @Override // y3.o0
    public int b() {
        return this.f5256d;
    }

    @Override // y3.o0
    public boolean c() {
        return this.f5256d == 0;
    }

    @Override // y3.o0
    public boolean d() {
        return this.f5254b == 304;
    }

    @Override // y3.o0
    public Date e() {
        return this.f5255c;
    }

    @Override // y3.o0
    public Iterable f() {
        ArrayList arrayList = new ArrayList();
        int length = this.f5253a.length();
        for (int i10 = 0; i10 < length; i10++) {
            try {
                arrayList.add(this.f5253a.getJSONObject(i10));
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    @Override // y3.o0
    public JSONArray getData() {
        return this.f5253a;
    }

    public f(b0 b0Var, d0 d0Var, boolean z10) {
        this();
        int e10 = d0Var.e();
        this.f5254b = e10;
        if (e10 == 404 || e10 >= 500) {
            l(2, String.valueOf(this.f5254b) + " - " + d0Var.n());
            return;
        }
        if (e10 == 401 || e10 == 403 || e10 == 202) {
            Pair c10 = g.c(b0Var, d0Var);
            m(((Integer) c10.first).intValue(), (String) c10.second);
            return;
        }
        if (e10 != 304) {
            j(d0Var, z10);
        }
        String h10 = d0Var.h(HttpHeaders.LAST_MODIFIED);
        if (h10 == null || h10.length() == 0) {
            return;
        }
        this.f5255c = m0.f(h10);
    }
}
