package com.onesignal;

import com.onesignal.w3;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class z2 {

    /* renamed from: a, reason: collision with root package name */
    protected e7.f f25735a;

    /* renamed from: b, reason: collision with root package name */
    private b f25736b;

    /* renamed from: c, reason: collision with root package name */
    private e2 f25737c;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f25738a;

        a(List list) {
            this.f25738a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setPriority(10);
            z2.this.f25736b.a(this.f25738a);
        }
    }

    public interface b {
        void a(List list);
    }

    public z2(b bVar, e7.f fVar, e2 e2Var) {
        this.f25736b = bVar;
        this.f25735a = fVar;
        this.f25737c = e2Var;
    }

    private void d(w3.s sVar, String str) {
        boolean z10;
        f7.a aVar;
        this.f25737c.b("OneSignal SessionManager attemptSessionUpgrade with entryAction: " + sVar);
        e7.a b10 = this.f25735a.b(sVar);
        List<e7.a> d10 = this.f25735a.d(sVar);
        ArrayList arrayList = new ArrayList();
        if (b10 != null) {
            aVar = b10.e();
            f7.c cVar = f7.c.DIRECT;
            if (str == null) {
                str = b10.g();
            }
            z10 = o(b10, cVar, str, null);
        } else {
            z10 = false;
            aVar = null;
        }
        if (z10) {
            this.f25737c.b("OneSignal SessionManager attemptSessionUpgrade channel updated, search for ending direct influences on channels: " + d10);
            arrayList.add(aVar);
            for (e7.a aVar2 : d10) {
                if (aVar2.k().b()) {
                    arrayList.add(aVar2.e());
                    aVar2.t();
                }
            }
        }
        this.f25737c.b("OneSignal SessionManager attemptSessionUpgrade try UNATTRIBUTED to INDIRECT upgrade");
        for (e7.a aVar3 : d10) {
            if (aVar3.k().e()) {
                JSONArray n10 = aVar3.n();
                if (n10.length() > 0 && !sVar.a()) {
                    f7.a e10 = aVar3.e();
                    if (o(aVar3, f7.c.INDIRECT, null, n10)) {
                        arrayList.add(e10);
                    }
                }
            }
        }
        w3.a(w3.w.DEBUG, "Trackers after update attempt: " + this.f25735a.c().toString());
        n(arrayList);
    }

    private void n(List list) {
        this.f25737c.b("OneSignal SessionManager sendSessionEndingWithInfluences with influences: " + list);
        if (list.size() > 0) {
            new Thread(new a(list), "OS_END_CURRENT_SESSION").start();
        }
    }

    private boolean o(e7.a aVar, f7.c cVar, String str, JSONArray jSONArray) {
        if (!p(aVar, cVar, str, jSONArray)) {
            return false;
        }
        w3.w wVar = w3.w.DEBUG;
        w3.a(wVar, "OSChannelTracker changed: " + aVar.h() + "\nfrom:\ninfluenceType: " + aVar.k() + ", directNotificationId: " + aVar.g() + ", indirectNotificationIds: " + aVar.j() + "\nto:\ninfluenceType: " + cVar + ", directNotificationId: " + str + ", indirectNotificationIds: " + jSONArray);
        aVar.y(cVar);
        aVar.w(str);
        aVar.x(jSONArray);
        aVar.b();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Trackers changed to: ");
        sb2.append(this.f25735a.c().toString());
        w3.a(wVar, sb2.toString());
        return true;
    }

    private boolean p(e7.a aVar, f7.c cVar, String str, JSONArray jSONArray) {
        if (!cVar.equals(aVar.k())) {
            return true;
        }
        f7.c k10 = aVar.k();
        if (!k10.b() || aVar.g() == null || aVar.g().equals(str)) {
            return k10.d() && aVar.j() != null && aVar.j().length() > 0 && !d0.a(aVar.j(), jSONArray);
        }
        return true;
    }

    void b(JSONObject jSONObject, List list) {
        this.f25737c.b("OneSignal SessionManager addSessionData with influences: " + list.toString());
        this.f25735a.a(jSONObject, list);
        this.f25737c.b("OneSignal SessionManager addSessionIds on jsonObject: " + jSONObject);
    }

    void c(w3.s sVar) {
        d(sVar, null);
    }

    List e() {
        return this.f25735a.f();
    }

    List f() {
        return this.f25735a.h();
    }

    void g() {
        this.f25735a.i();
    }

    void h(String str) {
        this.f25737c.b("OneSignal SessionManager onDirectInfluenceFromIAMClick messageId: " + str);
        o(this.f25735a.e(), f7.c.DIRECT, str, null);
    }

    void i() {
        this.f25737c.b("OneSignal SessionManager onDirectInfluenceFromIAMClickFinished");
        this.f25735a.e().t();
    }

    void j(w3.s sVar, String str) {
        this.f25737c.b("OneSignal SessionManager onDirectInfluenceFromNotificationOpen notificationId: " + str);
        if (str == null || str.isEmpty()) {
            return;
        }
        d(sVar, str);
    }

    void k(String str) {
        this.f25737c.b("OneSignal SessionManager onInAppMessageReceived messageId: " + str);
        e7.a e10 = this.f25735a.e();
        e10.v(str);
        e10.t();
    }

    void l(String str) {
        this.f25737c.b("OneSignal SessionManager onNotificationReceived notificationId: " + str);
        if (str == null || str.isEmpty()) {
            return;
        }
        this.f25735a.g().v(str);
    }

    void m(w3.s sVar) {
        List<e7.a> d10 = this.f25735a.d(sVar);
        ArrayList arrayList = new ArrayList();
        this.f25737c.b("OneSignal SessionManager restartSessionIfNeeded with entryAction: " + sVar + "\n channelTrackers: " + d10.toString());
        for (e7.a aVar : d10) {
            JSONArray n10 = aVar.n();
            this.f25737c.b("OneSignal SessionManager restartSessionIfNeeded lastIds: " + n10);
            f7.a e10 = aVar.e();
            if (n10.length() > 0 ? o(aVar, f7.c.INDIRECT, null, n10) : o(aVar, f7.c.UNATTRIBUTED, null, null)) {
                arrayList.add(e10);
            }
        }
        n(arrayList);
    }
}
