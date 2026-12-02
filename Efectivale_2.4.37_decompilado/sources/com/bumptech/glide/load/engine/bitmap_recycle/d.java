package com.bumptech.glide.load.engine.bitmap_recycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class d {

    /* renamed from: a, reason: collision with root package name */
    private final a f6143a = new a();

    /* renamed from: b, reason: collision with root package name */
    private final Map f6144b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final Object f6145a;

        /* renamed from: b, reason: collision with root package name */
        private List f6146b;

        /* renamed from: c, reason: collision with root package name */
        a f6147c;

        /* renamed from: d, reason: collision with root package name */
        a f6148d;

        a() {
            this(null);
        }

        public void a(Object obj) {
            if (this.f6146b == null) {
                this.f6146b = new ArrayList();
            }
            this.f6146b.add(obj);
        }

        public Object b() {
            int c7 = c();
            if (c7 > 0) {
                return this.f6146b.remove(c7 - 1);
            }
            return null;
        }

        public int c() {
            List list = this.f6146b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(Object obj) {
            this.f6148d = this;
            this.f6147c = this;
            this.f6145a = obj;
        }
    }

    private void b(a aVar) {
        e(aVar);
        a aVar2 = this.f6143a;
        aVar.f6148d = aVar2;
        aVar.f6147c = aVar2.f6147c;
        g(aVar);
    }

    private void c(a aVar) {
        e(aVar);
        a aVar2 = this.f6143a;
        aVar.f6148d = aVar2.f6148d;
        aVar.f6147c = aVar2;
        g(aVar);
    }

    private static void e(a aVar) {
        a aVar2 = aVar.f6148d;
        aVar2.f6147c = aVar.f6147c;
        aVar.f6147c.f6148d = aVar2;
    }

    private static void g(a aVar) {
        aVar.f6147c.f6148d = aVar;
        aVar.f6148d.f6147c = aVar;
    }

    public Object a(Poolable poolable) {
        a aVar = (a) this.f6144b.get(poolable);
        if (aVar == null) {
            aVar = new a(poolable);
            this.f6144b.put(poolable, aVar);
        } else {
            poolable.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(Poolable poolable, Object obj) {
        a aVar = (a) this.f6144b.get(poolable);
        if (aVar == null) {
            aVar = new a(poolable);
            c(aVar);
            this.f6144b.put(poolable, aVar);
        } else {
            poolable.a();
        }
        aVar.a(obj);
    }

    public Object f() {
        for (a aVar = this.f6143a.f6148d; !aVar.equals(this.f6143a); aVar = aVar.f6148d) {
            Object b7 = aVar.b();
            if (b7 != null) {
                return b7;
            }
            e(aVar);
            this.f6144b.remove(aVar.f6145a);
            ((Poolable) aVar.f6145a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f6143a.f6147c;
        boolean z6 = false;
        while (!aVar.equals(this.f6143a)) {
            sb.append('{');
            sb.append(aVar.f6145a);
            sb.append(':');
            sb.append(aVar.c());
            sb.append("}, ");
            aVar = aVar.f6147c;
            z6 = true;
        }
        if (z6) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
