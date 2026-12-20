package com.onesignal;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.common.Scopes;
import com.onesignal.f0;
import com.onesignal.j4;
import com.onesignal.m4;
import com.onesignal.w3;
import java.util.HashMap;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class j5 {

    /* renamed from: b, reason: collision with root package name */
    private m4.c f25268b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f25269c;

    /* renamed from: k, reason: collision with root package name */
    private b5 f25277k;

    /* renamed from: l, reason: collision with root package name */
    private b5 f25278l;

    /* renamed from: a, reason: collision with root package name */
    protected final Object f25267a = new Object();

    /* renamed from: d, reason: collision with root package name */
    private AtomicBoolean f25270d = new AtomicBoolean();

    /* renamed from: e, reason: collision with root package name */
    private final Queue f25271e = new ConcurrentLinkedQueue();

    /* renamed from: f, reason: collision with root package name */
    private final Queue f25272f = new ConcurrentLinkedQueue();

    /* renamed from: g, reason: collision with root package name */
    private final Queue f25273g = new ConcurrentLinkedQueue();

    /* renamed from: h, reason: collision with root package name */
    HashMap f25274h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    private final Object f25275i = new a();

    /* renamed from: j, reason: collision with root package name */
    protected boolean f25276j = false;

    class a {
        a() {
        }
    }

    class b extends j4.g {
        b() {
        }

        @Override // com.onesignal.j4.g
        void a(int i10, String str, Throwable th) {
            w3.a(w3.w.WARN, "Failed last request. statusCode: " + i10 + "\nresponse: " + str);
            if (j5.this.S(i10, str, "already logged out of email")) {
                j5.this.M();
            } else if (j5.this.S(i10, str, "not a valid device_type")) {
                j5.this.I();
            } else {
                j5.this.H(i10);
            }
        }

        @Override // com.onesignal.j4.g
        void b(String str) {
            j5.this.M();
        }
    }

    class c extends j4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f25281a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f25282b;

        c(JSONObject jSONObject, JSONObject jSONObject2) {
            this.f25281a = jSONObject;
            this.f25282b = jSONObject2;
        }

        @Override // com.onesignal.j4.g
        void a(int i10, String str, Throwable th) {
            w3.w wVar = w3.w.ERROR;
            w3.a(wVar, "Failed PUT sync request with status code: " + i10 + " and response: " + str);
            synchronized (j5.this.f25267a) {
                try {
                    if (j5.this.S(i10, str, "No user with this id found")) {
                        j5.this.I();
                    } else {
                        j5.this.H(i10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f25281a.has("tags")) {
                j5.this.W(new w3.e0(i10, str));
            }
            if (this.f25281a.has("external_user_id")) {
                w3.g1(wVar, "Error setting external user id for push with status code: " + i10 + " and message: " + str);
                j5.this.u();
            }
            if (this.f25281a.has("language")) {
                j5.this.p(new m4.b(i10, str));
            }
        }

        @Override // com.onesignal.j4.g
        void b(String str) {
            synchronized (j5.this.f25267a) {
                j5.this.z().r(this.f25282b, this.f25281a);
                j5.this.O(this.f25281a);
            }
            if (this.f25281a.has("tags")) {
                j5.this.X();
            }
            if (this.f25281a.has("external_user_id")) {
                j5.this.v();
            }
            if (this.f25281a.has("language")) {
                j5.this.q();
            }
        }
    }

    class d extends j4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f25284a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f25285b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25286c;

        d(JSONObject jSONObject, JSONObject jSONObject2, String str) {
            this.f25284a = jSONObject;
            this.f25285b = jSONObject2;
            this.f25286c = str;
        }

        @Override // com.onesignal.j4.g
        void a(int i10, String str, Throwable th) {
            synchronized (j5.this.f25267a) {
                try {
                    j5.this.f25276j = false;
                    w3.a(w3.w.WARN, "Failed last request. statusCode: " + i10 + "\nresponse: " + str);
                    if (j5.this.S(i10, str, "not a valid device_type")) {
                        j5.this.I();
                    } else {
                        j5.this.H(i10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.onesignal.j4.g
        void b(String str) {
            synchronized (j5.this.f25267a) {
                try {
                    j5 j5Var = j5.this;
                    j5Var.f25276j = false;
                    j5Var.z().r(this.f25284a, this.f25285b);
                    try {
                        w3.g1(w3.w.DEBUG, "doCreateOrNewSession:response: " + str);
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("id")) {
                            String optString = jSONObject.optString("id");
                            j5.this.c0(optString);
                            w3.a(w3.w.INFO, "Device registered, UserId = " + optString);
                        } else {
                            w3.a(w3.w.INFO, "session sent, UserId = " + this.f25286c);
                        }
                        j5.this.G().s("session", Boolean.FALSE);
                        j5.this.G().q();
                        if (jSONObject.has("in_app_messages")) {
                            w3.e0().l0(jSONObject.getJSONArray("in_app_messages"));
                        }
                        j5.this.O(this.f25285b);
                    } catch (JSONException e10) {
                        w3.b(w3.w.ERROR, "ERROR parsing on_session or create JSON Response.", e10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static class e {

        /* renamed from: a, reason: collision with root package name */
        boolean f25288a;

        /* renamed from: b, reason: collision with root package name */
        JSONObject f25289b;

        e(boolean z10, JSONObject jSONObject) {
            this.f25288a = z10;
            this.f25289b = jSONObject;
        }
    }

    class f extends HandlerThread {

        /* renamed from: a, reason: collision with root package name */
        int f25290a;

        /* renamed from: b, reason: collision with root package name */
        Handler f25291b;

        /* renamed from: c, reason: collision with root package name */
        int f25292c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!j5.this.f25270d.get()) {
                    j5.this.a0(false);
                }
            }
        }

        f(int i10) {
            super("OSH_NetworkHandlerThread_" + j5.this.f25268b);
            this.f25290a = i10;
            start();
            this.f25291b = new Handler(getLooper());
        }

        private Runnable b() {
            if (this.f25290a != 0) {
                return null;
            }
            return new a();
        }

        boolean a() {
            boolean hasMessages;
            synchronized (this.f25291b) {
                try {
                    boolean z10 = this.f25292c < 3;
                    boolean hasMessages2 = this.f25291b.hasMessages(0);
                    if (z10 && !hasMessages2) {
                        this.f25292c++;
                        this.f25291b.postDelayed(b(), this.f25292c * 15000);
                    }
                    hasMessages = this.f25291b.hasMessages(0);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return hasMessages;
        }

        void c() {
            if (j5.this.f25269c) {
                synchronized (this.f25291b) {
                    this.f25292c = 0;
                    this.f25291b.removeCallbacksAndMessages(null);
                    this.f25291b.postDelayed(b(), 5000L);
                }
            }
        }
    }

    j5(m4.c cVar) {
        this.f25268b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(int i10) {
        if (i10 == 403) {
            w3.a(w3.w.FATAL, "403 error updating player, omitting further retries!");
            x();
        } else {
            if (C(0).a()) {
                return;
            }
            x();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        w3.a(w3.w.WARN, "Creating new player based on missing player_id noted above.");
        w3.J0();
        R();
        c0(null);
        T();
    }

    private void K(boolean z10) {
        String A = A();
        if (Z() && A != null) {
            s(A);
            return;
        }
        if (this.f25277k == null) {
            J();
        }
        boolean z11 = !z10 && L();
        synchronized (this.f25267a) {
            try {
                JSONObject d10 = z().d(F(), z11);
                JSONObject f10 = z().f(F(), null);
                w3.g1(w3.w.DEBUG, "UserStateSynchronizer internalSyncUserState from session call: " + z11 + " jsonBody: " + d10);
                if (d10 == null) {
                    z().r(f10, null);
                    X();
                    v();
                    q();
                    return;
                }
                F().q();
                if (z11) {
                    r(A, d10, f10);
                } else {
                    t(A, d10, f10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean L() {
        return (F().i().b("session") || A() == null) && !this.f25276j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        F().v("logoutEmail");
        this.f25278l.v("email_auth_hash");
        this.f25278l.w("parent_player_id");
        this.f25278l.w(Scopes.EMAIL);
        this.f25278l.q();
        z().v("email_auth_hash");
        z().w("parent_player_id");
        String f10 = z().l().f(Scopes.EMAIL);
        z().w(Scopes.EMAIL);
        m4.s();
        w3.a(w3.w.INFO, "Device successfully logged out of email: " + f10);
        w3.J0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean S(int i10, String str, String str2) {
        if (i10 == 400 && str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("errors")) {
                    return jSONObject.optString("errors").contains(str2);
                }
                return false;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(w3.e0 e0Var) {
        android.support.v4.media.session.b.a(this.f25271e.poll());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        JSONObject jSONObject = m4.h(false).f25289b;
        android.support.v4.media.session.b.a(this.f25271e.poll());
    }

    private boolean Z() {
        return F().i().c("logoutEmail", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(m4.b bVar) {
        android.support.v4.media.session.b.a(this.f25273g.poll());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        m4.c();
        android.support.v4.media.session.b.a(this.f25273g.poll());
    }

    private void r(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        String str2;
        if (str == null) {
            str2 = "players";
        } else {
            str2 = "players/" + str + "/on_session";
        }
        this.f25276j = true;
        n(jSONObject);
        j4.k(str2, jSONObject, new d(jSONObject2, jSONObject, str));
    }

    private void s(String str) {
        String str2 = "players/" + str + "/email_logout";
        JSONObject jSONObject = new JSONObject();
        try {
            a0 i10 = z().i();
            if (i10.a("email_auth_hash")) {
                jSONObject.put("email_auth_hash", i10.f("email_auth_hash"));
            }
            a0 l10 = z().l();
            if (l10.a("parent_player_id")) {
                jSONObject.put("parent_player_id", l10.f("parent_player_id"));
            }
            jSONObject.put("app_id", l10.f("app_id"));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        j4.k(str2, jSONObject, new b());
    }

    private void t(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (str == null) {
            w3.g1(B(), "Error updating the user record because of the null user id");
            W(new w3.e0(-1, "Unable to update tags: the current user is not registered with OneSignal"));
            u();
            p(new m4.b(-1, "Unable to set Language: the current user is not registered with OneSignal"));
            return;
        }
        j4.m("players/" + str, jSONObject, new c(jSONObject, jSONObject2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        android.support.v4.media.session.b.a(this.f25272f.poll());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        android.support.v4.media.session.b.a(this.f25272f.poll());
    }

    private void x() {
        JSONObject d10 = z().d(this.f25278l, false);
        if (d10 != null) {
            w(d10);
        }
        if (F().i().c("logoutEmail", false)) {
            w3.G0();
        }
    }

    protected abstract String A();

    protected abstract w3.w B();

    protected f C(Integer num) {
        f fVar;
        synchronized (this.f25275i) {
            try {
                if (!this.f25274h.containsKey(num)) {
                    this.f25274h.put(num, new f(num.intValue()));
                }
                fVar = (f) this.f25274h.get(num);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    String D() {
        return F().l().g("identifier", null);
    }

    boolean E() {
        return G().i().b("session");
    }

    protected b5 F() {
        if (this.f25278l == null) {
            synchronized (this.f25267a) {
                try {
                    if (this.f25278l == null) {
                        this.f25278l = N("TOSYNC_STATE", true);
                    }
                } finally {
                }
            }
        }
        return this.f25278l;
    }

    protected b5 G() {
        if (this.f25278l == null) {
            this.f25278l = z().c("TOSYNC_STATE");
        }
        T();
        return this.f25278l;
    }

    void J() {
        if (this.f25277k == null) {
            synchronized (this.f25267a) {
                try {
                    if (this.f25277k == null) {
                        this.f25277k = N("CURRENT_STATE", true);
                    }
                } finally {
                }
            }
        }
        F();
    }

    protected abstract b5 N(String str, boolean z10);

    protected abstract void O(JSONObject jSONObject);

    boolean P() {
        boolean z10;
        if (this.f25278l == null) {
            return false;
        }
        synchronized (this.f25267a) {
            z10 = z().d(this.f25278l, L()) != null;
            this.f25278l.q();
        }
        return z10;
    }

    void Q(boolean z10) {
        boolean z11 = this.f25269c != z10;
        this.f25269c = z10;
        if (z11 && z10) {
            T();
        }
    }

    void R() {
        z().z(new JSONObject());
        z().q();
    }

    protected abstract void T();

    void U(JSONObject jSONObject, j4.g gVar) {
        j4.j("players/" + A() + "/on_purchase", jSONObject, gVar);
    }

    void V(JSONObject jSONObject, w3.t tVar) {
        if (tVar != null) {
            this.f25271e.add(tVar);
        }
        G().h(jSONObject, null);
    }

    void Y() {
        try {
            synchronized (this.f25267a) {
                G().s("session", Boolean.TRUE);
                G().q();
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    void a0(boolean z10) {
        this.f25270d.set(true);
        K(z10);
        this.f25270d.set(false);
    }

    void b0(JSONObject jSONObject, m4.a aVar) {
        if (aVar != null) {
            this.f25273g.add(aVar);
        }
        G().h(jSONObject, null);
    }

    abstract void c0(String str);

    void d0(f0.d dVar) {
        G().y(dVar);
    }

    protected abstract void n(JSONObject jSONObject);

    void o() {
        F().b();
        F().q();
    }

    protected abstract void w(JSONObject jSONObject);

    protected JSONObject y(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, Set set) {
        JSONObject b10;
        synchronized (this.f25267a) {
            b10 = d0.b(jSONObject, jSONObject2, jSONObject3, set);
        }
        return b10;
    }

    protected b5 z() {
        if (this.f25277k == null) {
            synchronized (this.f25267a) {
                try {
                    if (this.f25277k == null) {
                        this.f25277k = N("CURRENT_STATE", true);
                    }
                } finally {
                }
            }
        }
        return this.f25277k;
    }
}
