package com.onesignal;

import com.onesignal.r;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
class m1 {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap f25360a;

    public m1() {
        HashMap hashMap = new HashMap();
        this.f25360a = hashMap;
        hashMap.put(r.d.class.getName(), new r.d());
        hashMap.put(r.b.class.getName(), new r.b());
    }

    private r.c a() {
        return (r.c) this.f25360a.get(r.b.class.getName());
    }

    private r.c d() {
        return (r.c) this.f25360a.get(r.d.class.getName());
    }

    r.c b() {
        r.c a10 = a();
        Iterator it = a10.j().iterator();
        while (it.hasNext()) {
            if (((f7.a) it.next()).d().a()) {
                return a10;
            }
        }
        return d();
    }

    r.c c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((f7.a) it.next()).d().a()) {
                return a();
            }
        }
        return d();
    }
}
