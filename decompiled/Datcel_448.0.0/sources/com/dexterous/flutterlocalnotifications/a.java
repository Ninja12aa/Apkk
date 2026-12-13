package com.dexterous.flutterlocalnotifications;

import I.RunnableC0054c;
import Z6.i;
import android.content.IntentFilter;
import com.google.firebase.auth.FirebaseAuth;
import e7.C0689a;
import e7.T;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import o2.C1029a;
import v6.k;

/* loaded from: classes.dex */
public final class a implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9886a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9887b;

    /* renamed from: c, reason: collision with root package name */
    public Object f9888c;

    public /* synthetic */ a(Object obj, int i9) {
        this.f9886a = i9;
        this.f9887b = obj;
    }

    @Override // Z6.i
    public final void a() {
        switch (this.f9886a) {
            case 0:
                this.f9888c = null;
                break;
            case 1:
                C0689a c0689a = (C0689a) this.f9888c;
                if (c0689a != null) {
                    ((FirebaseAuth) this.f9887b).f10925d.remove(c0689a);
                    this.f9888c = null;
                    break;
                }
                break;
            case 2:
                T t5 = (T) this.f9888c;
                if (t5 != null) {
                    ((FirebaseAuth) this.f9887b).f10923b.remove(t5);
                    this.f9888c = null;
                    break;
                }
                break;
            case 3:
                if (((h7.c) this.f9888c) != null) {
                    this.f9888c = null;
                    break;
                }
                break;
            default:
                C1029a c1029a = (C1029a) this.f9888c;
                c1029a.f14549u = null;
                c1029a.f14543b.unregisterReceiver((k) this.f9887b);
                break;
        }
    }

    @Override // Z6.i
    public final void b(Object obj, Z6.h hVar) {
        switch (this.f9886a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f9887b;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    hVar.b((Map) it.next());
                }
                arrayList.clear();
                this.f9888c = hVar;
                return;
            case 1:
                HashMap hashMap = new HashMap();
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f9887b;
                Q4.i iVar = firebaseAuth.f10922a;
                iVar.b();
                hashMap.put("appName", iVar.f5449b);
                C0689a c0689a = new C0689a(new AtomicBoolean(true), hashMap, hVar);
                this.f9888c = c0689a;
                firebaseAuth.f10925d.add(c0689a);
                firebaseAuth.f10920A.execute(new RunnableC0054c(11, firebaseAuth, c0689a, false));
                return;
            case 2:
                HashMap hashMap2 = new HashMap();
                FirebaseAuth firebaseAuth2 = (FirebaseAuth) this.f9887b;
                Q4.i iVar2 = firebaseAuth2.f10922a;
                iVar2.b();
                hashMap2.put("appName", iVar2.f5449b);
                T t5 = new T(new AtomicBoolean(true), hashMap2, hVar);
                this.f9888c = t5;
                firebaseAuth2.f10923b.add(t5);
                firebaseAuth2.f10920A.execute(new RunnableC0054c(10, firebaseAuth2, t5, false));
                return;
            case 3:
                h7.c cVar = new h7.c(hVar);
                this.f9888c = cVar;
                C5.e eVar = (C5.e) this.f9887b;
                synchronized (eVar) {
                    eVar.f1135k.add(cVar);
                }
                return;
            default:
                C1029a c1029a = (C1029a) this.f9888c;
                c1029a.f14549u = hVar;
                c1029a.f14543b.registerReceiver((k) this.f9887b, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
                return;
        }
    }

    public a() {
        this.f9886a = 0;
        this.f9887b = new ArrayList();
    }

    public a(C1029a c1029a) {
        this.f9886a = 4;
        this.f9888c = c1029a;
        this.f9887b = new k(this, 3);
    }
}
