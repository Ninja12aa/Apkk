package l0;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.security.identity.IdentityCredential;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import g5.C0764g;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import m5.InterfaceC0992a;
import m5.InterfaceC0993b;
import o.AbstractC1019a;
import x.C1432j;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y6.EnumC1541a;
import y6.EnumC1543c;

/* renamed from: l0.V, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0938V implements InterfaceC0993b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13832a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13833b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f13834c;

    /* renamed from: d, reason: collision with root package name */
    public Object f13835d;

    public C0938V(l5.h hVar) {
        o5.q qVar;
        o5.q d4;
        o5.l lVar = hVar.f14187g;
        this.f13832a = new Y6.f(lVar, 20);
        this.f13833b = lVar;
        if (!hVar.e()) {
            qVar = o5.q.f14692c;
        } else {
            if (!hVar.e()) {
                throw new IllegalArgumentException("Cannot get index start name if start has not been set");
            }
            o5.c cVar = hVar.f14184d;
            cVar = cVar == null ? o5.c.f14660b : cVar;
            o5.l lVar2 = hVar.f14187g;
            if (!hVar.e()) {
                throw new IllegalArgumentException("Cannot get index start value if start has not been set");
            }
            qVar = lVar2.c(cVar, hVar.f14183c);
        }
        this.f13834c = qVar;
        if (!hVar.c()) {
            d4 = hVar.f14187g.d();
        } else {
            if (!hVar.c()) {
                throw new IllegalArgumentException("Cannot get index end name if start has not been set");
            }
            o5.c cVar2 = hVar.f14186f;
            cVar2 = cVar2 == null ? o5.c.f14661c : cVar2;
            o5.l lVar3 = hVar.f14187g;
            if (!hVar.c()) {
                throw new IllegalArgumentException("Cannot get index end value if start has not been set");
            }
            d4 = lVar3.c(cVar2, hVar.f14185e);
        }
        this.f13835d = d4;
    }

    public void a(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (((ArrayList) this.f13832a).contains(abstractComponentCallbacksC0965x)) {
            throw new IllegalStateException("Fragment already added: " + abstractComponentCallbacksC0965x);
        }
        synchronized (((ArrayList) this.f13832a)) {
            ((ArrayList) this.f13832a).add(abstractComponentCallbacksC0965x);
        }
        abstractComponentCallbacksC0965x.f14008x = true;
    }

    @Override // m5.InterfaceC0993b
    public o5.m b(o5.m mVar, o5.m mVar2, P6.c cVar) {
        o5.m mVar3;
        if (mVar2.f14685a.o()) {
            mVar3 = new o5.m(o5.k.f14683e, (o5.l) this.f13833b);
        } else {
            o5.m mVar4 = new o5.m(mVar2.f14685a.j(o5.k.f14683e), mVar2.f14687c, mVar2.f14686b);
            Iterator it = mVar2.iterator();
            mVar3 = mVar4;
            while (it.hasNext()) {
                o5.q qVar = (o5.q) it.next();
                if (!p(qVar)) {
                    mVar3 = mVar3.v(qVar.f14694a, o5.k.f14683e);
                }
            }
        }
        ((Y6.f) this.f13832a).b(mVar, mVar3, cVar);
        return mVar3;
    }

    @Override // m5.InterfaceC0993b
    public Y6.f c() {
        return (Y6.f) this.f13832a;
    }

    @Override // m5.InterfaceC0993b
    public boolean d() {
        return true;
    }

    public AbstractComponentCallbacksC0965x e(String str) {
        C0937U c0937u = (C0937U) ((HashMap) this.f13833b).get(str);
        if (c0937u != null) {
            return c0937u.f13829c;
        }
        return null;
    }

    @Override // m5.InterfaceC0993b
    public o5.l f() {
        return (o5.l) this.f13833b;
    }

    @Override // m5.InterfaceC0993b
    public o5.m g(o5.m mVar, o5.c cVar, o5.s sVar, C0764g c0764g, InterfaceC0992a interfaceC0992a, P6.c cVar2) {
        if (!p(new o5.q(cVar, sVar))) {
            sVar = o5.k.f14683e;
        }
        return ((Y6.f) this.f13832a).g(mVar, cVar, sVar, c0764g, interfaceC0992a, cVar2);
    }

    public AbstractComponentCallbacksC0965x i(String str) {
        for (C0937U c0937u : ((HashMap) this.f13833b).values()) {
            if (c0937u != null) {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0937u.f13829c;
                if (!str.equals(abstractComponentCallbacksC0965x.f13997e)) {
                    abstractComponentCallbacksC0965x = abstractComponentCallbacksC0965x.f13973I.f13772c.i(str);
                }
                if (abstractComponentCallbacksC0965x != null) {
                    return abstractComponentCallbacksC0965x;
                }
            }
        }
        return null;
    }

    public o.e j(AbstractC1019a abstractC1019a) {
        ArrayList arrayList = (ArrayList) this.f13832a;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            o.e eVar = (o.e) arrayList.get(i9);
            if (eVar != null && eVar.f14450b == abstractC1019a) {
                return eVar;
            }
        }
        o.e eVar2 = new o.e((Context) this.f13834c, abstractC1019a);
        arrayList.add(eVar2);
        return eVar2;
    }

    public ArrayList k() {
        ArrayList arrayList = new ArrayList();
        for (C0937U c0937u : ((HashMap) this.f13833b).values()) {
            if (c0937u != null) {
                arrayList.add(c0937u);
            }
        }
        return arrayList;
    }

    public ArrayList l() {
        ArrayList arrayList = new ArrayList();
        for (C0937U c0937u : ((HashMap) this.f13833b).values()) {
            if (c0937u != null) {
                arrayList.add(c0937u.f13829c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List m() {
        ArrayList arrayList;
        if (((ArrayList) this.f13832a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f13832a)) {
            arrayList = new ArrayList((ArrayList) this.f13832a);
        }
        return arrayList;
    }

    public void n(C0937U c0937u) {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0937u.f13829c;
        String str = abstractComponentCallbacksC0965x.f13997e;
        HashMap hashMap = (HashMap) this.f13833b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(abstractComponentCallbacksC0965x.f13997e, c0937u);
        if (abstractComponentCallbacksC0965x.f13980Q) {
            if (abstractComponentCallbacksC0965x.P) {
                ((C0933P) this.f13835d).c(abstractComponentCallbacksC0965x);
            } else {
                ((C0933P) this.f13835d).g(abstractComponentCallbacksC0965x);
            }
            abstractComponentCallbacksC0965x.f13980Q = false;
        }
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + abstractComponentCallbacksC0965x);
        }
    }

    public void o(C0937U c0937u) {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0937u.f13829c;
        if (abstractComponentCallbacksC0965x.P) {
            ((C0933P) this.f13835d).g(abstractComponentCallbacksC0965x);
        }
        HashMap hashMap = (HashMap) this.f13833b;
        if (hashMap.get(abstractComponentCallbacksC0965x.f13997e) == c0937u && ((C0937U) hashMap.put(abstractComponentCallbacksC0965x.f13997e, null)) != null && C0930M.J(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + abstractComponentCallbacksC0965x);
        }
    }

    public boolean p(o5.q qVar) {
        o5.l lVar = (o5.l) this.f13833b;
        return lVar.compare((o5.q) this.f13834c, qVar) <= 0 && lVar.compare(qVar, (o5.q) this.f13835d) <= 0;
    }

    public boolean q(AbstractC1019a abstractC1019a, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f13833b).onActionItemClicked(j(abstractC1019a), new p.s((Context) this.f13834c, (O.a) menuItem));
    }

    public boolean r(AbstractC1019a abstractC1019a, p.l lVar) {
        o.e j9 = j(abstractC1019a);
        C1432j c1432j = (C1432j) this.f13835d;
        Menu menu = (Menu) c1432j.get(lVar);
        if (menu == null) {
            menu = new p.A((Context) this.f13834c, lVar);
            c1432j.put(lVar, menu);
        }
        return ((ActionMode.Callback) this.f13833b).onCreateActionMode(j9, menu);
    }

    public Bundle s(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.f13834c;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public C0938V() {
        this.f13832a = new ArrayList();
        this.f13833b = new HashMap();
        this.f13834c = new HashMap();
    }

    public C0938V(SharedPreferences sharedPreferences, Map map) {
        this.f13832a = EnumC1541a.valueOf(sharedPreferences.getString("FlutterSecureSAlgorithmKey", "RSA_ECB_PKCS1Padding"));
        this.f13833b = EnumC1543c.valueOf(sharedPreferences.getString("FlutterSecureSAlgorithmStorage", "AES_CBC_PKCS7Padding"));
        Object obj = map.get("keyCipherAlgorithm");
        EnumC1541a valueOf = EnumC1541a.valueOf(obj != null ? obj.toString() : "RSA_ECB_PKCS1Padding");
        int i9 = valueOf.f17843b;
        int i10 = Build.VERSION.SDK_INT;
        this.f13834c = i9 > i10 ? EnumC1541a.RSA_ECB_PKCS1Padding : valueOf;
        Object obj2 = map.get("storageCipherAlgorithm");
        EnumC1543c valueOf2 = EnumC1543c.valueOf(obj2 != null ? obj2.toString() : "AES_CBC_PKCS7Padding");
        this.f13835d = valueOf2.f17847b > i10 ? EnumC1543c.AES_CBC_PKCS7Padding : valueOf2;
    }

    public C0938V(Context context, ActionMode.Callback callback) {
        this.f13834c = context;
        this.f13833b = callback;
        this.f13832a = new ArrayList();
        this.f13835d = new C1432j(0);
    }

    public C0938V(Signature signature) {
        this.f13832a = signature;
        this.f13833b = null;
        this.f13834c = null;
        this.f13835d = null;
    }

    public C0938V(Cipher cipher) {
        this.f13832a = null;
        this.f13833b = cipher;
        this.f13834c = null;
        this.f13835d = null;
    }

    @Override // m5.InterfaceC0993b
    public o5.m h(o5.m mVar, o5.s sVar) {
        return mVar;
    }

    public C0938V(Mac mac) {
        this.f13832a = null;
        this.f13833b = null;
        this.f13834c = mac;
        this.f13835d = null;
    }

    public C0938V(IdentityCredential identityCredential) {
        this.f13832a = null;
        this.f13833b = null;
        this.f13834c = null;
        this.f13835d = identityCredential;
    }

    public C0938V(i0 i0Var, z0.i iVar, z0.i iVar2, z0.i iVar3) {
        Object obj;
        if (i0Var != null) {
            obj = AbstractC1451L.D(i0Var);
        } else {
            C1448I c1448i = AbstractC1451L.f17499b;
            obj = i0.f17552e;
        }
        this.f13832a = obj;
        this.f13833b = iVar;
        this.f13834c = iVar2;
        this.f13835d = iVar3;
    }
}
