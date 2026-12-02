package u1;

import M1.C0131c;
import M1.C0150w;
import M1.EnumC0147t;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t1.C1693A;
import z1.C1940b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1788w {

    /* renamed from: a, reason: collision with root package name */
    public final C0131c f13468a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13469b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f13470c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f13471d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public int f13472e;

    public C1788w(C0131c c0131c, String str) {
        this.f13468a = c0131c;
        this.f13469b = str;
    }

    public final synchronized void a(C1770e c1770e) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            G5.i.f("event", c1770e);
            if (this.f13470c.size() + this.f13471d.size() >= 1000) {
                this.f13472e++;
            } else {
                this.f13470c.add(c1770e);
            }
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }

    public final synchronized List b() {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = this.f13470c;
            this.f13470c = new ArrayList();
            return arrayList;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public final int c(C1693A c1693a, Context context, boolean z3, boolean z4) {
        Throwable th;
        Throwable th2;
        if (R1.a.b(this)) {
            return 0;
        }
        try {
            try {
                synchronized (this) {
                    try {
                        int i6 = this.f13472e;
                        C1940b.b(this.f13470c);
                        this.f13471d.addAll(this.f13470c);
                        this.f13470c.clear();
                        JSONArray jSONArray = new JSONArray();
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator it = this.f13471d.iterator();
                        while (it.hasNext()) {
                            try {
                                C1770e c1770e = (C1770e) it.next();
                                if (!z3 && c1770e.f13445M) {
                                }
                                jSONArray.put(c1770e.f13443H);
                                jSONArray2.put(c1770e.f13444L);
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        if (jSONArray.length() == 0) {
                            try {
                                return 0;
                            } catch (Throwable th4) {
                                th = th4;
                                R1.a.a(th, this);
                                return 0;
                            }
                        }
                        d(c1693a, context, i6, jSONArray, jSONArray2, z4);
                        return jSONArray.length();
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
                R1.a.a(th, this);
                return 0;
            }
        } catch (Throwable th7) {
            th = th7;
            th = th;
            R1.a.a(th, this);
            return 0;
        }
    }

    public final void d(C1693A c1693a, Context context, int i6, JSONArray jSONArray, JSONArray jSONArray2, boolean z3) {
        JSONObject jSONObject;
        try {
            if (!R1.a.b(this)) {
                try {
                    jSONObject = G1.g.a(G1.f.CUSTOM_APP_EVENTS, this.f13468a, this.f13469b, z3, context);
                    if (this.f13472e > 0) {
                        jSONObject.put("num_skipped_events", i6);
                    }
                } catch (JSONException unused) {
                    jSONObject = new JSONObject();
                }
                c1693a.f12878c = jSONObject;
                Bundle bundle = c1693a.f12879d;
                String jSONArray3 = jSONArray.toString();
                G5.i.e("events.toString()", jSONArray3);
                bundle.putString("custom_events", jSONArray3);
                if (C0150w.b(EnumC0147t.IapLoggingLib5To7)) {
                    bundle.putString("operational_parameters", jSONArray2.toString());
                }
                c1693a.f12880e = jSONArray3;
                c1693a.f12879d = bundle;
            }
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }
}
