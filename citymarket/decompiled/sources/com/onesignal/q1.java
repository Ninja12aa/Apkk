package com.onesignal;

import android.R;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.onesignal.b2;
import com.onesignal.f3;
import com.onesignal.i1;
import com.onesignal.o1;
import com.onesignal.w3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class q1 extends f1 implements i1.c, f3.c {

    /* renamed from: u, reason: collision with root package name */
    private static final Object f25468u = new Object();

    /* renamed from: v, reason: collision with root package name */
    private static ArrayList f25469v = new g();

    /* renamed from: a, reason: collision with root package name */
    private final e2 f25470a;

    /* renamed from: b, reason: collision with root package name */
    private final g3 f25471b;

    /* renamed from: c, reason: collision with root package name */
    private final g7.a f25472c;

    /* renamed from: d, reason: collision with root package name */
    private f3 f25473d;

    /* renamed from: e, reason: collision with root package name */
    private b2 f25474e;

    /* renamed from: f, reason: collision with root package name */
    n3 f25475f;

    /* renamed from: h, reason: collision with root package name */
    private final Set f25477h;

    /* renamed from: i, reason: collision with root package name */
    private final Set f25478i;

    /* renamed from: j, reason: collision with root package name */
    private final Set f25479j;

    /* renamed from: k, reason: collision with root package name */
    private final Set f25480k;

    /* renamed from: l, reason: collision with root package name */
    private final ArrayList f25481l;

    /* renamed from: t, reason: collision with root package name */
    Date f25489t;

    /* renamed from: m, reason: collision with root package name */
    private List f25482m = null;

    /* renamed from: n, reason: collision with root package name */
    private x1 f25483n = null;

    /* renamed from: o, reason: collision with root package name */
    private boolean f25484o = true;

    /* renamed from: p, reason: collision with root package name */
    private boolean f25485p = false;

    /* renamed from: q, reason: collision with root package name */
    private String f25486q = null;

    /* renamed from: r, reason: collision with root package name */
    private p1 f25487r = null;

    /* renamed from: s, reason: collision with root package name */
    private boolean f25488s = false;

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f25476g = new ArrayList();

    class a implements b2.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25490a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f25491b;

        a(String str, s1 s1Var) {
            this.f25490a = str;
            this.f25491b = s1Var;
        }

        @Override // com.onesignal.b2.i
        public void a(String str) {
            q1.this.f25480k.remove(this.f25490a);
            this.f25491b.m(this.f25490a);
        }

        @Override // com.onesignal.b2.i
        public void onSuccess(String str) {
        }
    }

    class b extends com.onesignal.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ s1 f25493a;

        b(s1 s1Var) {
            this.f25493a = s1Var;
        }

        @Override // com.onesignal.i, java.lang.Runnable
        public void run() {
            super.run();
            q1.this.f25474e.A(this.f25493a);
            q1.this.f25474e.B(q1.this.f25489t);
        }
    }

    class c implements w3.x {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25495a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f25496b;

        c(boolean z10, s1 s1Var) {
            this.f25495a = z10;
            this.f25496b = s1Var;
        }

        @Override // com.onesignal.w3.x
        public void a(JSONObject jSONObject) {
            q1.this.f25488s = false;
            if (jSONObject != null) {
                q1.this.f25486q = jSONObject.toString();
            }
            if (q1.this.f25487r != null) {
                if (!this.f25495a) {
                    w3.v0().k(this.f25496b.f25392a);
                }
                p1 p1Var = q1.this.f25487r;
                q1 q1Var = q1.this;
                p1Var.h(q1Var.t0(q1Var.f25487r.a()));
                k5.I(this.f25496b, q1.this.f25487r);
                q1.this.f25487r = null;
            }
        }
    }

    class d implements b2.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ s1 f25498a;

        d(s1 s1Var) {
            this.f25498a = s1Var;
        }

        @Override // com.onesignal.b2.i
        public void a(String str) {
            q1.this.f25485p = false;
            try {
                if (new JSONObject(str).getBoolean("retry")) {
                    q1.this.k0(this.f25498a);
                } else {
                    q1.this.Y(this.f25498a, true);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }

        @Override // com.onesignal.b2.i
        public void onSuccess(String str) {
            try {
                p1 h02 = q1.this.h0(new JSONObject(str), this.f25498a);
                if (h02.a() == null) {
                    q1.this.f25470a.b("displayMessage:OnSuccess: No HTML retrieved from loadMessageContent");
                    return;
                }
                if (q1.this.f25488s) {
                    q1.this.f25487r = h02;
                    return;
                }
                w3.v0().k(this.f25498a.f25392a);
                q1.this.f0(this.f25498a);
                h02.h(q1.this.t0(h02.a()));
                k5.I(this.f25498a, h02);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    class e implements b2.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ s1 f25500a;

        e(s1 s1Var) {
            this.f25500a = s1Var;
        }

        @Override // com.onesignal.b2.i
        public void a(String str) {
            q1.this.E(null);
        }

        @Override // com.onesignal.b2.i
        public void onSuccess(String str) {
            try {
                p1 h02 = q1.this.h0(new JSONObject(str), this.f25500a);
                if (h02.a() == null) {
                    q1.this.f25470a.b("displayPreviewMessage:OnSuccess: No HTML retrieved from loadMessageContent");
                } else {
                    if (q1.this.f25488s) {
                        q1.this.f25487r = h02;
                        return;
                    }
                    q1.this.f0(this.f25500a);
                    h02.h(q1.this.t0(h02.a()));
                    k5.I(this.f25500a, h02);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    class f extends com.onesignal.i {
        f() {
        }

        @Override // com.onesignal.i, java.lang.Runnable
        public void run() {
            super.run();
            q1.this.f25474e.h();
        }
    }

    class g extends ArrayList {
        g() {
            add("android");
            add("app");
            add("all");
        }
    }

    class h extends com.onesignal.i {
        h() {
        }

        @Override // com.onesignal.i, java.lang.Runnable
        public void run() {
            super.run();
            synchronized (q1.f25468u) {
                q1 q1Var = q1.this;
                q1Var.f25482m = q1Var.f25474e.k();
                q1.this.f25470a.b("Retrieved IAMs from DB redisplayedInAppMessages: " + q1.this.f25482m.toString());
            }
        }
    }

    class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONArray f25504a;

        i(JSONArray jSONArray) {
            this.f25504a = jSONArray;
        }

        @Override // java.lang.Runnable
        public void run() {
            q1.this.m0();
            try {
                q1.this.j0(this.f25504a);
            } catch (JSONException e10) {
                q1.this.f25470a.a("ERROR processing InAppMessageJson JSON Response.", e10);
            }
        }
    }

    class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q1.this.f25470a.b("Delaying evaluateInAppMessages due to redisplay data not retrieved yet");
            q1.this.H();
        }
    }

    class k implements b2.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ s1 f25507a;

        k(s1 s1Var) {
            this.f25507a = s1Var;
        }

        @Override // com.onesignal.b2.i
        public void a(String str) {
            q1.this.f25478i.remove(this.f25507a.f25392a);
        }

        @Override // com.onesignal.b2.i
        public void onSuccess(String str) {
        }
    }

    class l implements w3.z {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ s1 f25509a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f25510b;

        l(s1 s1Var, List list) {
            this.f25509a = s1Var;
            this.f25510b = list;
        }

        @Override // com.onesignal.w3.z
        public void a(w3.c0 c0Var) {
            q1.this.f25483n = null;
            q1.this.f25470a.b("IAM prompt to handle finished with result: " + c0Var);
            s1 s1Var = this.f25509a;
            if (s1Var.f25565k && c0Var == w3.c0.LOCATION_PERMISSIONS_MISSING_MANIFEST) {
                q1.this.r0(s1Var, this.f25510b);
            } else {
                q1.this.s0(s1Var, this.f25510b);
            }
        }
    }

    class m implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ s1 f25512a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f25513b;

        m(s1 s1Var, List list) {
            this.f25512a = s1Var;
            this.f25513b = list;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            q1.this.s0(this.f25512a, this.f25513b);
        }
    }

    class n implements b2.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25515a;

        n(String str) {
            this.f25515a = str;
        }

        @Override // com.onesignal.b2.i
        public void a(String str) {
            q1.this.f25479j.remove(this.f25515a);
        }

        @Override // com.onesignal.b2.i
        public void onSuccess(String str) {
        }
    }

    protected q1(d4 d4Var, g3 g3Var, e2 e2Var, a3 a3Var, g7.a aVar) {
        this.f25489t = null;
        this.f25471b = g3Var;
        Set K = OSUtils.K();
        this.f25477h = K;
        this.f25481l = new ArrayList();
        Set K2 = OSUtils.K();
        this.f25478i = K2;
        Set K3 = OSUtils.K();
        this.f25479j = K3;
        Set K4 = OSUtils.K();
        this.f25480k = K4;
        this.f25475f = new n3(this);
        this.f25473d = new f3(this);
        this.f25472c = aVar;
        this.f25470a = e2Var;
        b2 P = P(d4Var, e2Var, a3Var);
        this.f25474e = P;
        Set m10 = P.m();
        if (m10 != null) {
            K.addAll(m10);
        }
        Set p10 = this.f25474e.p();
        if (p10 != null) {
            K2.addAll(p10);
        }
        Set s10 = this.f25474e.s();
        if (s10 != null) {
            K3.addAll(s10);
        }
        Set l10 = this.f25474e.l();
        if (l10 != null) {
            K4.addAll(l10);
        }
        Date q10 = this.f25474e.q();
        if (q10 != null) {
            this.f25489t = q10;
        }
        S();
    }

    private void B() {
        synchronized (this.f25481l) {
            try {
                if (!this.f25473d.c()) {
                    this.f25470a.d("In app message not showing due to system condition not correct");
                    return;
                }
                this.f25470a.b("displayFirstIAMOnQueue: " + this.f25481l);
                if (this.f25481l.size() > 0 && !U()) {
                    this.f25470a.b("No IAM showing currently, showing first item in the queue!");
                    F((s1) this.f25481l.get(0));
                    return;
                }
                this.f25470a.b("In app message is currently showing or there are no IAMs left in the queue! isInAppMessageShowing: " + U());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void C(s1 s1Var, List list) {
        if (list.size() > 0) {
            this.f25470a.b("IAM showing prompts from IAM: " + s1Var.toString());
            k5.x();
            s0(s1Var, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(s1 s1Var) {
        w3.v0().i();
        if (q0()) {
            this.f25470a.b("Stop evaluateMessageDisplayQueue because prompt is currently displayed");
            return;
        }
        this.f25485p = false;
        synchronized (this.f25481l) {
            if (s1Var != null) {
                try {
                    if (!s1Var.f25565k && this.f25481l.size() > 0) {
                        if (!this.f25481l.contains(s1Var)) {
                            this.f25470a.b("Message already removed from the queue!");
                            return;
                        }
                        String str = ((s1) this.f25481l.remove(0)).f25392a;
                        this.f25470a.b("In app message with id: " + str + ", dismissed (removed) from the queue!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f25481l.size() > 0) {
                this.f25470a.b("In app message on queue available: " + ((s1) this.f25481l.get(0)).f25392a);
                F((s1) this.f25481l.get(0));
            } else {
                this.f25470a.b("In app message dismissed evaluating messages");
                H();
            }
        }
    }

    private void F(s1 s1Var) {
        if (!this.f25484o) {
            this.f25470a.h("In app messaging is currently paused, in app messages will not be shown!");
            return;
        }
        this.f25485p = true;
        Q(s1Var, false);
        this.f25474e.n(w3.f25642d, s1Var.f25392a, u0(s1Var), new d(s1Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        this.f25470a.b("Starting evaluateInAppMessages");
        if (p0()) {
            this.f25471b.c(new j());
            return;
        }
        Iterator it = this.f25476g.iterator();
        while (it.hasNext()) {
            s1 s1Var = (s1) it.next();
            if (this.f25475f.b(s1Var)) {
                o0(s1Var);
                if (!this.f25477h.contains(s1Var.f25392a) && !s1Var.h()) {
                    k0(s1Var);
                }
            }
        }
    }

    private void J(o1 o1Var) {
        if (o1Var.b() == null || o1Var.b().isEmpty()) {
            return;
        }
        if (o1Var.f() == o1.a.BROWSER) {
            OSUtils.N(o1Var.b());
        } else if (o1Var.f() == o1.a.IN_APP_WEBVIEW) {
            b4.b(o1Var.b(), true);
        }
    }

    private void K(String str, List list) {
        w3.v0().h(str);
        w3.A1(list);
    }

    private void L(String str, o1 o1Var) {
        String str2 = w3.K;
    }

    private void M(s1 s1Var, o1 o1Var) {
        String u02 = u0(s1Var);
        if (u02 == null) {
            return;
        }
        String a10 = o1Var.a();
        if (!(s1Var.e().e() && s1Var.f(a10)) && this.f25480k.contains(a10)) {
            return;
        }
        this.f25480k.add(a10);
        s1Var.a(a10);
        this.f25474e.D(w3.f25642d, w3.C0(), u02, new OSUtils().e(), s1Var.f25392a, a10, o1Var.g(), this.f25480k, new a(a10, s1Var));
    }

    private void N(s1 s1Var, v1 v1Var) {
        String u02 = u0(s1Var);
        if (u02 == null) {
            return;
        }
        String a10 = v1Var.a();
        String str = s1Var.f25392a + a10;
        if (!this.f25479j.contains(str)) {
            this.f25479j.add(str);
            this.f25474e.F(w3.f25642d, w3.C0(), u02, new OSUtils().e(), s1Var.f25392a, a10, this.f25479j, new n(str));
            return;
        }
        this.f25470a.h("Already sent page impression for id: " + a10);
    }

    private void O(o1 o1Var) {
        if (o1Var.e() != null) {
            c2 e10 = o1Var.e();
            if (e10.a() != null) {
                w3.C1(e10.a());
            }
            if (e10.b() != null) {
                w3.F(e10.b(), null);
            }
        }
    }

    private void Q(s1 s1Var, boolean z10) {
        this.f25488s = false;
        if (z10 || s1Var.d()) {
            this.f25488s = true;
            w3.y0(new c(z10, s1Var));
        }
    }

    private boolean R(s1 s1Var) {
        if (this.f25475f.e(s1Var)) {
            return !s1Var.g();
        }
        return s1Var.i() || (!s1Var.g() && s1Var.f25557c.isEmpty());
    }

    private void V(o1 o1Var) {
        if (o1Var.e() != null) {
            this.f25470a.b("Tags detected inside of the action click payload, ignoring because action came from IAM preview:: " + o1Var.e().toString());
        }
        if (o1Var.c().size() > 0) {
            this.f25470a.b("Outcomes detected inside of the action click payload, ignoring because action came from IAM preview: " + o1Var.c().toString());
        }
    }

    private void W(Collection collection) {
        Iterator it = this.f25476g.iterator();
        while (it.hasNext()) {
            s1 s1Var = (s1) it.next();
            if (!s1Var.i() && this.f25482m.contains(s1Var) && this.f25475f.d(s1Var, collection)) {
                this.f25470a.b("Trigger changed for message: " + s1Var.toString());
                s1Var.p(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p1 h0(JSONObject jSONObject, s1 s1Var) {
        p1 p1Var = new p1(jSONObject);
        s1Var.n(p1Var.b().doubleValue());
        return p1Var;
    }

    private void i0(s1 s1Var) {
        s1Var.e().h(w3.z0().getCurrentTimeMillis() / 1000);
        s1Var.e().c();
        s1Var.p(false);
        s1Var.o(true);
        d(new b(s1Var), "OS_IAM_DB_ACCESS");
        int indexOf = this.f25482m.indexOf(s1Var);
        if (indexOf != -1) {
            this.f25482m.set(indexOf, s1Var);
        } else {
            this.f25482m.add(s1Var);
        }
        this.f25470a.b("persistInAppMessageForRedisplay: " + s1Var.toString() + " with msg array data: " + this.f25482m.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(JSONArray jSONArray) {
        synchronized (f25468u) {
            try {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    s1 s1Var = new s1(jSONArray.getJSONObject(i10));
                    if (s1Var.f25392a != null) {
                        arrayList.add(s1Var);
                    }
                }
                this.f25476g = arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(s1 s1Var) {
        synchronized (this.f25481l) {
            try {
                if (!this.f25481l.contains(s1Var)) {
                    this.f25481l.add(s1Var);
                    this.f25470a.b("In app message with id: " + s1Var.f25392a + ", added to the queue");
                }
                B();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        Iterator it = this.f25482m.iterator();
        while (it.hasNext()) {
            ((s1) it.next()).o(false);
        }
    }

    private void o0(s1 s1Var) {
        boolean contains = this.f25477h.contains(s1Var.f25392a);
        int indexOf = this.f25482m.indexOf(s1Var);
        if (!contains || indexOf == -1) {
            return;
        }
        s1 s1Var2 = (s1) this.f25482m.get(indexOf);
        s1Var.e().g(s1Var2.e());
        s1Var.o(s1Var2.g());
        boolean R = R(s1Var);
        this.f25470a.b("setDataForRedisplay: " + s1Var.toString() + " triggerHasChanged: " + R);
        if (R && s1Var.e().d() && s1Var.e().i()) {
            this.f25470a.b("setDataForRedisplay message available for redisplay: " + s1Var.f25392a);
            this.f25477h.remove(s1Var.f25392a);
            this.f25478i.remove(s1Var.f25392a);
            this.f25479j.clear();
            this.f25474e.C(this.f25479j);
            s1Var.b();
        }
    }

    private boolean q0() {
        return this.f25483n != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0(s1 s1Var, List list) {
        String string = w3.f25638b.getString(v4.f25625b);
        new AlertDialog.Builder(w3.R()).setTitle(string).setMessage(w3.f25638b.getString(v4.f25624a)).setPositiveButton(R.string.ok, new m(s1Var, list)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0(s1 s1Var, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            x1 x1Var = (x1) it.next();
            if (!x1Var.c()) {
                this.f25483n = x1Var;
                break;
            }
        }
        if (this.f25483n == null) {
            this.f25470a.b("No IAM prompt to handle, dismiss message: " + s1Var.f25392a);
            X(s1Var);
            return;
        }
        this.f25470a.b("IAM prompt to handle: " + this.f25483n.toString());
        this.f25483n.d(true);
        this.f25483n.b(new l(s1Var, list));
    }

    private String u0(s1 s1Var) {
        String b10 = this.f25472c.b();
        Iterator it = f25469v.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (s1Var.f25556b.containsKey(str)) {
                HashMap hashMap = (HashMap) s1Var.f25556b.get(str);
                if (!hashMap.containsKey(b10)) {
                    b10 = "default";
                }
                return (String) hashMap.get(b10);
            }
        }
        return null;
    }

    void D() {
        d(new f(), "OS_IAM_DB_ACCESS");
    }

    void G(String str) {
        this.f25485p = true;
        s1 s1Var = new s1(true);
        Q(s1Var, true);
        this.f25474e.o(w3.f25642d, str, new e(s1Var));
    }

    void I(Runnable runnable) {
        synchronized (f25468u) {
            try {
                if (p0()) {
                    this.f25470a.b("Delaying task due to redisplay data not retrieved yet");
                    this.f25471b.c(runnable);
                } else {
                    runnable.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    b2 P(d4 d4Var, e2 e2Var, a3 a3Var) {
        if (this.f25474e == null) {
            this.f25474e = new b2(d4Var, e2Var, a3Var);
        }
        return this.f25474e;
    }

    protected void S() {
        this.f25471b.c(new h());
        this.f25471b.f();
    }

    void T() {
        if (!this.f25476g.isEmpty()) {
            this.f25470a.b("initWithCachedInAppMessages with already in memory messages: " + this.f25476g);
            return;
        }
        String r10 = this.f25474e.r();
        this.f25470a.b("initWithCachedInAppMessages: " + r10);
        if (r10 == null || r10.isEmpty()) {
            return;
        }
        synchronized (f25468u) {
            try {
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            if (this.f25476g.isEmpty()) {
                j0(new JSONArray(r10));
            }
        }
    }

    boolean U() {
        return this.f25485p;
    }

    void X(s1 s1Var) {
        Y(s1Var, false);
    }

    void Y(s1 s1Var, boolean z10) {
        if (!s1Var.f25565k) {
            this.f25477h.add(s1Var.f25392a);
            if (!z10) {
                this.f25474e.x(this.f25477h);
                this.f25489t = new Date();
                i0(s1Var);
            }
            this.f25470a.b("OSInAppMessageController messageWasDismissed dismissedMessages: " + this.f25477h.toString());
        }
        if (!q0()) {
            b0(s1Var);
        }
        E(s1Var);
    }

    void Z(s1 s1Var, JSONObject jSONObject) {
        o1 o1Var = new o1(jSONObject);
        o1Var.j(s1Var.q());
        L(s1Var.f25392a, o1Var);
        C(s1Var, o1Var.d());
        J(o1Var);
        M(s1Var, o1Var);
        O(o1Var);
        K(s1Var.f25392a, o1Var.c());
    }

    @Override // com.onesignal.i1.c
    public void a() {
        this.f25470a.b("messageTriggerConditionChanged called");
        H();
    }

    void a0(s1 s1Var, JSONObject jSONObject) {
        o1 o1Var = new o1(jSONObject);
        o1Var.j(s1Var.q());
        L(s1Var.f25392a, o1Var);
        C(s1Var, o1Var.d());
        J(o1Var);
        V(o1Var);
    }

    @Override // com.onesignal.i1.c
    public void b(String str) {
        this.f25470a.b("messageDynamicTriggerCompleted called with triggerId: " + str);
        HashSet hashSet = new HashSet();
        hashSet.add(str);
        W(hashSet);
    }

    void b0(s1 s1Var) {
        this.f25470a.h("OSInAppMessageController onMessageDidDismiss: inAppMessageLifecycleHandler is null");
    }

    @Override // com.onesignal.f3.c
    public void c() {
        B();
    }

    void c0(s1 s1Var) {
        this.f25470a.h("OSInAppMessageController onMessageDidDisplay: inAppMessageLifecycleHandler is null");
    }

    void d0(s1 s1Var) {
        c0(s1Var);
        if (s1Var.f25565k || this.f25478i.contains(s1Var.f25392a)) {
            return;
        }
        this.f25478i.add(s1Var.f25392a);
        String u02 = u0(s1Var);
        if (u02 == null) {
            return;
        }
        this.f25474e.E(w3.f25642d, w3.C0(), u02, new OSUtils().e(), s1Var.f25392a, this.f25478i, new k(s1Var));
    }

    void e0(s1 s1Var) {
        this.f25470a.h("OSInAppMessageController onMessageWillDismiss: inAppMessageLifecycleHandler is null");
    }

    void f0(s1 s1Var) {
        this.f25470a.h("OSInAppMessageController onMessageWillDisplay: inAppMessageLifecycleHandler is null");
    }

    void g0(s1 s1Var, JSONObject jSONObject) {
        v1 v1Var = new v1(jSONObject);
        if (s1Var.f25565k) {
            return;
        }
        N(s1Var, v1Var);
    }

    void l0(JSONArray jSONArray) {
        this.f25474e.y(jSONArray.toString());
        I(new i(jSONArray));
    }

    void n0() {
        i1.e();
    }

    boolean p0() {
        boolean z10;
        synchronized (f25468u) {
            try {
                z10 = this.f25482m == null && this.f25471b.e();
            } finally {
            }
        }
        return z10;
    }

    String t0(String str) {
        return str + String.format("\n\n<script>\n    setPlayerTags(%s);\n</script>", this.f25486q);
    }
}
