package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2558l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f25026g = "events";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f25027h = "md_android_";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f25028i = "md_android_name";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f25029j = "eventName";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f25030k = "value";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC2532g3<C2564m> f25031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2532g3<C2564m> f25032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f25033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25034d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25035e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f25036f = 512;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l$a */
    public class a implements InterfaceC2532g3<C2564m> {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            C2558l.this.f25032b.a(r10);
            J1.c("Failed to submit analytics");
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C2564m c2564m) {
            C2558l c2558l = C2558l.this;
            int i10 = c2558l.f25034d + 1;
            c2558l.f25034d = i10;
            c2564m.b(i10);
            J1.b("Submitting analytics records - part #" + C2558l.this.f25034d + ". max submissions:" + C2558l.this.f25035e);
            C2558l c2558l2 = C2558l.this;
            if (c2558l2.f25034d < c2558l2.f25035e) {
                int iB = c2564m.b();
                C2558l c2558l3 = C2558l.this;
                if (iB == c2558l3.f25036f) {
                    c2558l3.f25032b.onSuccess(c2564m);
                    C2558l c2558l4 = C2558l.this;
                    c2558l4.a(c2558l4.f25033c, Long.valueOf(c2564m.a()), (InterfaceC2532g3<C2564m>) C2558l.this.f25031a);
                    return;
                }
            }
            c2564m.a(true);
            C2558l.this.f25032b.onSuccess(c2564m);
            J1.b("Analytics submission is done successfully");
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l$b */
    public class b implements InterfaceC2532g3<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2532g3 f25038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2564m f25039b;

        public b(InterfaceC2532g3 interfaceC2532g3, C2564m c2564m) {
            this.f25038a = interfaceC2532g3;
            this.f25039b = c2564m;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            this.f25038a.a(r10);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            J1.e("Digital Analytics was submitted successfully");
            this.f25038a.onSuccess(this.f25039b);
        }
    }

    public C2558l(long j10, InterfaceC2532g3<C2564m> interfaceC2532g3) {
        this.f25032b = interfaceC2532g3;
        this.f25033c = j10;
        a();
    }

    private String a(Object obj) {
        try {
            return ((JSONObject) obj).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    private void a() {
        C2615v0 c2615v0E = C2555k2.f().e();
        if (c2615v0E != null) {
            if (c2615v0E.b() != null) {
                this.f25035e = c2615v0E.b().intValue();
            }
            if (c2615v0E.a() != null) {
                this.f25036f = c2615v0E.a().intValue();
            }
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j10, Long l9, InterfaceC2532g3<C2564m> interfaceC2532g3) {
        b(j10, l9, interfaceC2532g3);
    }

    private void b() {
        this.f25031a = new a();
    }

    public JSONObject a(JSONObject jSONObject) {
        J1.b("Converting analytics payload to digital analytics format");
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(f25026g);
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray2 = new JSONArray();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                JSONObject jSONObject4 = new JSONObject();
                Iterator<String> itKeys = jSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next.equals(f25028i)) {
                        jSONObject4.put("eventName", jSONObject3.get(next));
                    } else if (next.startsWith(f25027h)) {
                        String strSubstring = next.substring(11);
                        if (strSubstring.equals("value")) {
                            jSONObject4.put(strSubstring, a(jSONObject3.get(next)));
                        } else {
                            jSONObject4.put(strSubstring, jSONObject3.get(next));
                        }
                    } else {
                        jSONObject4.put(next, jSONObject3.get(next));
                    }
                }
                jSONArray2.put(jSONObject4);
            }
            jSONObject2.put(f25026g, jSONArray2);
            J1.e("Analytics payload converted to digital analytics format");
            return jSONObject2;
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
            return null;
        }
    }

    public void a(InterfaceC2532g3<C2564m> interfaceC2532g3, long j10, Long l9, int i10) {
        J1.b("Exporting analytics records from DB");
        ArrayList<C2552k> arrayListA = C2575n4.g().a(j10, l9, i10);
        if (arrayListA != null && !arrayListA.isEmpty()) {
            J1.b("Exported successfully " + arrayListA.size() + " analytics records from DB");
        }
        JSONObject jSONObjectB = C2575n4.g().b(arrayListA);
        String strA = C2638z3.b().a(C2638z3.a.MISSING_EVENTS_V2, (String) null);
        if (strA != null) {
            try {
                JSONArray jSONArray = jSONObjectB.getJSONArray(f25026g);
                JSONArray jSONArray2 = new JSONArray(strA);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    jSONArray2.put(jSONArray.get(i11));
                }
                jSONObjectB.put(f25026g, jSONArray2);
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        if (jSONObjectB != null) {
            try {
                if (!jSONObjectB.has(f25026g) || !(jSONObjectB.get(f25026g) instanceof JSONArray) || jSONObjectB.getJSONArray(f25026g).length() != 0) {
                    C2564m c2564m = new C2564m();
                    if (arrayListA != null) {
                        c2564m.a(arrayListA.get(arrayListA.size() - 1).f());
                        c2564m.b(arrayListA.get(0).f());
                        c2564m.a(arrayListA.size());
                    }
                    a(jSONObjectB, c2564m, interfaceC2532g3);
                    return;
                }
            } catch (JSONException e11) {
                J1.c(e11.getMessage());
                return;
            }
        }
        J1.e("Can't submit analytics - Json is null or empty");
    }

    public void a(JSONObject jSONObject, C2564m c2564m, InterfaceC2532g3<C2564m> interfaceC2532g3) {
        JSONObject jSONObjectA = a(jSONObject);
        if (jSONObjectA != null) {
            C2555k2.f().a(new b(interfaceC2532g3, c2564m), jSONObjectA);
        }
    }

    public void b(long j10, Long l9, InterfaceC2532g3<C2564m> interfaceC2532g3) {
        J1.b("Starting analytics submission");
        if (!C2555k2.f().n()) {
            J1.e("Analytics disabled. Skipping submission");
        } else {
            J1.e("Submitting Analytics");
            a(interfaceC2532g3, j10, l9, this.f25036f);
        }
    }

    public void c() {
        a(this.f25033c, (Long) null, this.f25031a);
    }
}
