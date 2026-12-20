package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.c7;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class l {

    /* renamed from: j, reason: collision with root package name */
    private static final String f23791j = "events";

    /* renamed from: k, reason: collision with root package name */
    private static final String f23792k = "userJourney";

    /* renamed from: a, reason: collision with root package name */
    private final long f23793a;

    /* renamed from: b, reason: collision with root package name */
    private m6<m> f23794b;

    /* renamed from: c, reason: collision with root package name */
    private final m6<m> f23795c;

    /* renamed from: d, reason: collision with root package name */
    private final long f23796d;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f23797e;

    /* renamed from: f, reason: collision with root package name */
    private Boolean f23798f;

    /* renamed from: g, reason: collision with root package name */
    private int f23799g;

    /* renamed from: h, reason: collision with root package name */
    private int f23800h;

    /* renamed from: i, reason: collision with root package name */
    private int f23801i;

    class a implements m6<m> {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            l.this.f23795c.a(f4Var);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(m mVar) {
            l.c(l.this);
            mVar.b(l.this.f23799g);
            z3.e("Analytics V2 submitted successfully " + l.this.f23799g + o2.f23978c + q4.h().e());
            if (l.this.f23799g >= l.this.f23800h || mVar.b() != l.this.f23801i) {
                mVar.a(true);
                l.this.f23795c.a((m6) mVar);
            } else {
                l.this.f23795c.a((m6) mVar);
                l lVar = l.this;
                lVar.a(lVar.f23797e, l.this.f23798f, l.this.f23796d, Long.valueOf(mVar.a()), (m6<m>) l.this.f23794b, l.this.f23799g);
            }
        }
    }

    l(long j10, long j11, m6<m> m6Var) {
        this.f23797e = null;
        this.f23798f = null;
        this.f23799g = 0;
        this.f23793a = j10;
        this.f23795c = m6Var;
        this.f23796d = j11;
        a();
    }

    static /* synthetic */ int c(l lVar) {
        int i10 = lVar.f23799g;
        lVar.f23799g = i10 + 1;
        return i10;
    }

    class b implements m6<Void> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ m6 f23803a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f23804b;

        b(m6 m6Var, m mVar) {
            this.f23803a = m6Var;
            this.f23804b = mVar;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            z3.c(f4Var.getMessage());
            this.f23803a.a(f4Var);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(Void r22) {
            z3.e("Analytics v2 sent successfully");
            this.f23803a.a((m6) this.f23804b);
        }
    }

    class c implements m6<Void> {
        c() {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            z3.c(f4Var.getMessage());
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(Void r12) {
            z3.e("Analytics sent successfully");
        }
    }

    l(long j10, Boolean bool, Boolean bool2, long j11, m6<m> m6Var) {
        this.f23799g = 0;
        this.f23793a = j10;
        this.f23797e = bool;
        this.f23798f = bool2;
        this.f23795c = m6Var;
        this.f23796d = j11;
        a();
    }

    private void a() {
        this.f23800h = q4.h().f();
        this.f23801i = q4.h().e();
        b();
    }

    private void b() {
        this.f23794b = new a();
    }

    void c() {
        a(this.f23797e, this.f23798f, this.f23796d, (Long) null, this.f23794b, this.f23799g);
    }

    protected void d() {
        long h10 = q8.g().h();
        long j10 = this.f23793a;
        q8 g10 = q8.g();
        JSONObject a10 = h10 > j10 ? g10.a(true) : g10.a(false);
        String a11 = c7.b().a(c7.a.MISSING_EVENTS, (String) null);
        if (a11 != null) {
            try {
                JSONArray jSONArray = a10.getJSONArray(f23792k);
                JSONArray jSONArray2 = new JSONArray(a11);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    jSONArray2.put(jSONArray.get(i10));
                }
                a10.put(f23792k, jSONArray2);
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        if (a10 != null) {
            try {
                if (!a10.has(f23792k) || !(a10.get(f23792k) instanceof JSONArray) || a10.getJSONArray(f23792k).length() != 0) {
                    q4.h().a(new c(), a10);
                    return;
                }
            } catch (JSONException e11) {
                z3.c(e11.getMessage());
                return;
            }
        }
        z3.e("Can't submit Analytics - Json is null or empty");
    }

    l(long j10, Boolean bool, Boolean bool2, long j11, m6<m> m6Var, int i10, int i11) {
        this.f23799g = 0;
        this.f23793a = j10;
        this.f23797e = bool;
        this.f23798f = bool2;
        this.f23795c = m6Var;
        this.f23796d = j11;
        this.f23800h = i10;
        this.f23801i = i11;
        b();
    }

    protected void a(long j10, Long l10, Boolean bool, Boolean bool2, m6<m> m6Var, int i10) {
        if ((bool != null && bool.booleanValue()) || (bool == null && q4.h().d() != null && q4.h().d().e())) {
            a(m6Var, j10, l10, q4.h().e());
            if (i10 != 0) {
                return;
            }
            if ((bool2 == null || !bool2.booleanValue()) && (bool2 != null || !q4.h().d().g())) {
                return;
            }
        }
        d();
    }

    protected void a(m6<m> m6Var, long j10, Long l10, int i10) {
        ArrayList<i> a10 = q8.g().a(j10, l10, i10);
        JSONObject b10 = q8.g().b(a10);
        String a11 = c7.b().a(c7.a.MISSING_EVENTS_V2, (String) null);
        if (a11 != null) {
            try {
                JSONArray jSONArray = b10.getJSONArray(f23791j);
                JSONArray jSONArray2 = new JSONArray(a11);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    jSONArray2.put(jSONArray.get(i11));
                }
                b10.put(f23791j, jSONArray2);
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        if (b10 != null) {
            try {
                if (!b10.has(f23791j) || !(b10.get(f23791j) instanceof JSONArray) || b10.getJSONArray(f23791j).length() != 0) {
                    m mVar = new m();
                    mVar.a(a10.get(a10.size() - 1).f());
                    mVar.b(a10.get(0).f());
                    mVar.a(a10.size());
                    q4.h().b(new b(m6Var, mVar), b10);
                    return;
                }
            } catch (JSONException e11) {
                z3.c(e11.getMessage());
                return;
            }
        }
        z3.e("Can't submit Analytics V2 - Json is null or empty");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Boolean bool, Boolean bool2, long j10, Long l10, m6<m> m6Var, int i10) {
        a(j10, l10, bool, bool2, m6Var, i10);
    }
}
