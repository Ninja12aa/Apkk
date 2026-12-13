package P6;

import J2.AbstractC0082i;
import J2.C0076c;
import android.content.Context;
import g5.C0764g;
import j5.AbstractC0876n;
import j5.InterfaceC0868f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.k;
import l5.C0980c;
import o5.m;
import q2.s;
import r2.C1188b;
import r2.C1191e;
import r2.C1203q;
import r2.C1204r;

/* loaded from: classes.dex */
public final class c implements InterfaceC0868f {

    /* renamed from: b, reason: collision with root package name */
    public static c f5340b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f5341a;

    public c(int i9) {
        switch (i9) {
            case 2:
                this.f5341a = new HashMap();
                break;
            case 3:
                this.f5341a = new HashMap();
                break;
            default:
                this.f5341a = new HashMap();
                break;
        }
    }

    public synchronized void a(C1203q c1203q) {
        Set<Map.Entry> set = null;
        if (!O2.a.b(c1203q)) {
            try {
                Set entrySet = c1203q.f15707a.entrySet();
                k.e(entrySet, "events.entries");
                set = entrySet;
            } catch (Throwable th) {
                O2.a.a(th, c1203q);
            }
        }
        for (Map.Entry entry : set) {
            C1204r d4 = d((C1188b) entry.getKey());
            if (d4 != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    d4.a((C1191e) it.next());
                }
            }
        }
    }

    public synchronized C1204r b(C1188b accessTokenAppIdPair) {
        k.f(accessTokenAppIdPair, "accessTokenAppIdPair");
        return (C1204r) this.f5341a.get(accessTokenAppIdPair);
    }

    public synchronized int c() {
        int i9;
        int size;
        i9 = 0;
        for (C1204r c1204r : this.f5341a.values()) {
            synchronized (c1204r) {
                if (!O2.a.b(c1204r)) {
                    try {
                        size = c1204r.f15710c.size();
                    } catch (Throwable th) {
                        O2.a.a(th, c1204r);
                    }
                }
                size = 0;
            }
            i9 += size;
        }
        return i9;
    }

    public synchronized C1204r d(C1188b c1188b) {
        Context a2;
        C0076c b9;
        C1204r c1204r = (C1204r) this.f5341a.get(c1188b);
        if (c1204r == null && (b9 = AbstractC0082i.b((a2 = s.a()))) != null) {
            c1204r = new C1204r(b9, s8.k.h(a2));
        }
        if (c1204r == null) {
            return null;
        }
        this.f5341a.put(c1188b, c1204r);
        return c1204r;
    }

    @Override // j5.InterfaceC0868f
    public Object e(C0764g c0764g, Object obj, Object obj2) {
        this.f5341a.put(c0764g.D(), ((o5.s) obj).s(true));
        return null;
    }

    public synchronized Set f() {
        Set keySet;
        keySet = this.f5341a.keySet();
        k.e(keySet, "stateMap.keys");
        return keySet;
    }

    public void g(C0980c c0980c) {
        int i9 = c0980c.f14167a;
        AbstractC0876n.b("Only child changes supported for tracking", i9 == 2 || i9 == 4 || i9 == 1);
        o5.c cVar = o5.c.f14662d;
        o5.c cVar2 = c0980c.f14170d;
        AbstractC0876n.c(!cVar2.equals(cVar));
        HashMap hashMap = this.f5341a;
        if (!hashMap.containsKey(cVar2)) {
            hashMap.put(cVar2, c0980c);
            return;
        }
        C0980c c0980c2 = (C0980c) hashMap.get(cVar2);
        int i10 = c0980c2.f14167a;
        m mVar = c0980c.f14168b;
        if (i9 == 2 && i10 == 1) {
            hashMap.put(cVar2, new C0980c(4, mVar, cVar2, null, c0980c2.f14168b));
            return;
        }
        if (i9 == 1 && i10 == 2) {
            hashMap.remove(cVar2);
            return;
        }
        m mVar2 = c0980c2.f14169c;
        if (i9 == 1 && i10 == 4) {
            hashMap.put(cVar2, new C0980c(1, mVar2, cVar2, null, null));
            return;
        }
        if (i9 == 4 && i10 == 2) {
            hashMap.put(cVar2, new C0980c(2, mVar, cVar2, null, null));
            return;
        }
        if (i9 == 4 && i10 == 4) {
            hashMap.put(cVar2, new C0980c(4, mVar, cVar2, null, mVar2));
            return;
        }
        throw new IllegalStateException("Illegal combination of changes: " + c0980c + " occurred after " + c0980c2);
    }

    public c(HashMap hashMap) {
        this.f5341a = hashMap;
    }
}
