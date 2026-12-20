package com.onesignal;

import com.onesignal.j4;
import com.onesignal.w3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class r {

    /* renamed from: a, reason: collision with root package name */
    private Long f25530a;

    /* renamed from: b, reason: collision with root package name */
    private m1 f25531b;

    /* renamed from: c, reason: collision with root package name */
    private e2 f25532c;

    private enum a {
        BACKGROUND,
        END_SESSION
    }

    static class b extends c {
        b() {
            this.f25536a = 1L;
            this.f25537b = "OS_UNSENT_ATTRIBUTED_ACTIVE_TIME";
        }

        @Override // com.onesignal.r.c
        protected void h(JSONObject jSONObject) {
            w3.v0().b(jSONObject, j());
        }

        @Override // com.onesignal.r.c
        protected List j() {
            ArrayList arrayList = new ArrayList();
            Iterator it = h4.g(h4.f25168a, "PREFS_OS_ATTRIBUTED_INFLUENCES", new HashSet()).iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(new f7.a((String) it.next()));
                } catch (JSONException e10) {
                    w3.a(w3.w.ERROR, getClass().getSimpleName() + ": error generation OSInfluence from json object: " + e10);
                }
            }
            return arrayList;
        }

        @Override // com.onesignal.r.c
        protected void m(List list) {
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    hashSet.add(((f7.a) it.next()).g());
                } catch (JSONException e10) {
                    w3.a(w3.w.ERROR, getClass().getSimpleName() + ": error generation json object OSInfluence: " + e10);
                }
            }
            h4.n(h4.f25168a, "PREFS_OS_ATTRIBUTED_INFLUENCES", hashSet);
        }

        @Override // com.onesignal.r.c
        protected void r(a aVar) {
            w3.g1(w3.w.DEBUG, getClass().getSimpleName() + " sendTime with: " + aVar);
            if (aVar.equals(a.END_SESSION)) {
                u();
            } else {
                e3.q().s(w3.f25638b);
            }
        }
    }

    static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        protected long f25536a;

        /* renamed from: b, reason: collision with root package name */
        protected String f25537b;

        /* renamed from: c, reason: collision with root package name */
        private Long f25538c = null;

        /* renamed from: d, reason: collision with root package name */
        private final AtomicBoolean f25539d = new AtomicBoolean();

        class a extends j4.g {
            a() {
            }

            @Override // com.onesignal.j4.g
            void a(int i10, String str, Throwable th) {
                w3.X0("sending on_focus Failed", i10, th, str);
            }

            @Override // com.onesignal.j4.g
            void b(String str) {
                c.this.o(0L);
            }
        }

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(long j10, List list, a aVar) {
            n(j10, list);
            t(aVar);
        }

        private JSONObject i(long j10) {
            JSONObject put = new JSONObject().put("app_id", w3.r0()).put("type", 1).put("state", "ping").put("active_time", j10).put("device_type", new OSUtils().e());
            w3.y(put);
            return put;
        }

        private long k() {
            if (this.f25538c == null) {
                this.f25538c = Long.valueOf(h4.d(h4.f25168a, this.f25537b, 0L));
            }
            w3.a(w3.w.DEBUG, getClass().getSimpleName() + ":getUnsentActiveTime: " + this.f25538c);
            return this.f25538c.longValue();
        }

        private boolean l() {
            return k() >= this.f25536a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(long j10, List list) {
            w3.a(w3.w.DEBUG, getClass().getSimpleName() + ":saveUnsentActiveData with lastFocusTimeInfluences: " + list.toString());
            long k10 = k() + j10;
            m(list);
            o(k10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j10) {
            this.f25538c = Long.valueOf(j10);
            w3.a(w3.w.DEBUG, getClass().getSimpleName() + ":saveUnsentActiveTime: " + this.f25538c);
            h4.l(h4.f25168a, this.f25537b, j10);
        }

        private void p(long j10) {
            try {
                w3.a(w3.w.DEBUG, getClass().getSimpleName() + ":sendOnFocus with totalTimeActive: " + j10);
                JSONObject i10 = i(j10);
                h(i10);
                q(w3.C0(), i10);
                if (w3.K0()) {
                    q(w3.a0(), i(j10));
                }
                if (w3.L0()) {
                    q(w3.p0(), i(j10));
                }
                m(new ArrayList());
            } catch (JSONException e10) {
                w3.b(w3.w.ERROR, "Generating on_focus:JSON Failed.", e10);
            }
        }

        private void q(String str, JSONObject jSONObject) {
            j4.k("players/" + str + "/on_focus", jSONObject, new a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s() {
            List j10 = j();
            long k10 = k();
            w3.a(w3.w.DEBUG, getClass().getSimpleName() + ":sendUnsentTimeNow with time: " + k10 + " and influences: " + j10.toString());
            t(a.BACKGROUND);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(a aVar) {
            if (w3.M0()) {
                r(aVar);
                return;
            }
            w3.a(w3.w.WARN, getClass().getSimpleName() + ":sendUnsentTimeNow not possible due to user id null");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v() {
            if (l()) {
                u();
            }
        }

        protected void h(JSONObject jSONObject) {
        }

        protected abstract List j();

        protected abstract void m(List list);

        protected abstract void r(a aVar);

        protected void u() {
            if (this.f25539d.get()) {
                return;
            }
            synchronized (this.f25539d) {
                try {
                    this.f25539d.set(true);
                    if (l()) {
                        p(k());
                    }
                    this.f25539d.set(false);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        protected void w() {
            if (l()) {
                e3.q().s(w3.f25638b);
            }
        }
    }

    static class d extends c {
        d() {
            this.f25536a = 60L;
            this.f25537b = "GT_UNSENT_ACTIVE_TIME";
        }

        @Override // com.onesignal.r.c
        protected List j() {
            return new ArrayList();
        }

        @Override // com.onesignal.r.c
        protected void m(List list) {
        }

        @Override // com.onesignal.r.c
        protected void r(a aVar) {
            w3.g1(w3.w.DEBUG, getClass().getSimpleName() + " sendTime with: " + aVar);
            if (aVar.equals(a.END_SESSION)) {
                return;
            }
            w();
        }
    }

    r(m1 m1Var, e2 e2Var) {
        this.f25531b = m1Var;
        this.f25532c = e2Var;
    }

    private Long e() {
        if (this.f25530a == null) {
            return null;
        }
        long a10 = (long) (((w3.z0().a() - this.f25530a.longValue()) / 1000.0d) + 0.5d);
        if (a10 < 1 || a10 > 86400) {
            return null;
        }
        return Long.valueOf(a10);
    }

    private boolean f(List list, a aVar) {
        Long e10 = e();
        if (e10 == null) {
            return false;
        }
        this.f25531b.c(list).g(e10.longValue(), list, aVar);
        return true;
    }

    void a() {
        this.f25532c.b("Application backgrounded focus time: " + this.f25530a);
        this.f25531b.b().s();
        this.f25530a = null;
    }

    void b() {
        this.f25530a = Long.valueOf(w3.z0().a());
        this.f25532c.b("Application foregrounded focus time: " + this.f25530a);
    }

    void c() {
        Long e10 = e();
        this.f25532c.b("Application stopped focus time: " + this.f25530a + " timeElapsed: " + e10);
        if (e10 == null) {
            return;
        }
        List f10 = w3.v0().f();
        this.f25531b.c(f10).n(e10.longValue(), f10);
    }

    void d() {
        if (w3.R0()) {
            return;
        }
        this.f25531b.b().v();
    }

    void g(List list) {
        a aVar = a.END_SESSION;
        if (f(list, aVar)) {
            return;
        }
        this.f25531b.c(list).t(aVar);
    }
}
