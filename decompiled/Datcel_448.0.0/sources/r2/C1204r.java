package r2;

import J2.C0076c;
import J2.C0091s;
import J2.EnumC0090q;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q2.z;
import w2.C1414b;

/* renamed from: r2.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1204r {

    /* renamed from: a, reason: collision with root package name */
    public final C0076c f15708a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15709b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f15710c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f15711d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public int f15712e;

    public C1204r(C0076c c0076c, String str) {
        this.f15708a = c0076c;
        this.f15709b = str;
    }

    public final synchronized void a(C1191e event) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(event, "event");
            if (this.f15710c.size() + this.f15711d.size() >= 1000) {
                this.f15712e++;
            } else {
                this.f15710c.add(event);
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final synchronized List b() {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = this.f15710c;
            this.f15710c = new ArrayList();
            return arrayList;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public final int c(z zVar, Context context, boolean z8, boolean z9) {
        Throwable th;
        Throwable th2;
        if (O2.a.b(this)) {
            return 0;
        }
        try {
            try {
                synchronized (this) {
                    try {
                        int i9 = this.f15712e;
                        C1414b.b(this.f15710c);
                        this.f15711d.addAll(this.f15710c);
                        this.f15710c.clear();
                        JSONArray jSONArray = new JSONArray();
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator it = this.f15711d.iterator();
                        while (it.hasNext()) {
                            try {
                                C1191e c1191e = (C1191e) it.next();
                                if (!z8 && c1191e.f15682c) {
                                }
                                jSONArray.put(c1191e.f15680a);
                                jSONArray2.put(c1191e.f15681b);
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        if (jSONArray.length() != 0) {
                            d(zVar, context, i9, jSONArray, jSONArray2, z9);
                            return jSONArray.length();
                        }
                        try {
                            return 0;
                        } catch (Throwable th4) {
                            th = th4;
                            O2.a.a(th, this);
                            return 0;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
                O2.a.a(th, this);
                return 0;
            }
        } catch (Throwable th7) {
            th = th7;
            th = th;
            O2.a.a(th, this);
            return 0;
        }
    }

    public final void d(z zVar, Context context, int i9, JSONArray jSONArray, JSONArray jSONArray2, boolean z8) {
        JSONObject jSONObject;
        try {
            if (O2.a.b(this)) {
                return;
            }
            try {
                jSONObject = D2.g.a(D2.f.f1399b, this.f15708a, this.f15709b, z8, context);
                if (this.f15712e > 0) {
                    jSONObject.put("num_skipped_events", i9);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            zVar.f15591c = jSONObject;
            Bundle bundle = zVar.f15592d;
            String jSONArray3 = jSONArray.toString();
            kotlin.jvm.internal.k.e(jSONArray3, "events.toString()");
            bundle.putString("custom_events", jSONArray3);
            if (C0091s.b(EnumC0090q.IapLoggingLib5To7)) {
                bundle.putString("operational_parameters", jSONArray2.toString());
            }
            zVar.f15593e = jSONArray3;
            zVar.f15592d = bundle;
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
