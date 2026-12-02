package n4;

import G5.i;
import M1.AbstractC0138j;
import M1.C0131c;
import O2.AbstractC0213f8;
import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import t1.s;
import u1.C1767b;
import u1.C1770e;
import u1.C1787v;
import u1.C1788w;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1488c {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12162a = new HashMap();

    public C1488c(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C1487b c1487b = (C1487b) it.next();
            HashMap hashMap = this.f12162a;
            c1487b.getClass();
            hashMap.put(AbstractC1486a.class, c1487b.f12161a);
        }
    }

    public synchronized void a(C1787v c1787v) {
        Set<Map.Entry> set = null;
        if (!R1.a.b(c1787v)) {
            try {
                Set entrySet = c1787v.f13467H.entrySet();
                i.e("events.entries", entrySet);
                set = entrySet;
            } catch (Throwable th) {
                R1.a.a(th, c1787v);
            }
        }
        for (Map.Entry entry : set) {
            C1788w d6 = d((C1767b) entry.getKey());
            if (d6 != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    d6.a((C1770e) it.next());
                }
            }
        }
    }

    public synchronized C1788w b(C1767b c1767b) {
        i.f("accessTokenAppIdPair", c1767b);
        return (C1788w) this.f12162a.get(c1767b);
    }

    public synchronized int c() {
        int i6;
        int size;
        i6 = 0;
        for (C1788w c1788w : this.f12162a.values()) {
            synchronized (c1788w) {
                if (!R1.a.b(c1788w)) {
                    try {
                        size = c1788w.f13470c.size();
                    } catch (Throwable th) {
                        R1.a.a(th, c1788w);
                    }
                }
                size = 0;
            }
            i6 += size;
        }
        return i6;
    }

    public synchronized C1788w d(C1767b c1767b) {
        Context a6;
        C0131c a7;
        C1788w c1788w = (C1788w) this.f12162a.get(c1767b);
        if (c1788w == null && (a7 = AbstractC0138j.a((a6 = s.a()))) != null) {
            c1788w = new C1788w(a7, AbstractC0213f8.a(a6));
        }
        if (c1788w == null) {
            return null;
        }
        this.f12162a.put(c1767b, c1788w);
        return c1788w;
    }

    public synchronized Set e() {
        Set keySet;
        keySet = this.f12162a.keySet();
        i.e("stateMap.keys", keySet);
        return keySet;
    }

    public C1488c() {
    }
}
