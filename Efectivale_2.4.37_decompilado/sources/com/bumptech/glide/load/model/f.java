package com.bumptech.glide.load.model;

import java.util.Queue;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final a1.g f6437a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends a1.g {
        a(long j6) {
            super(j6);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // a1.g
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(b bVar, Object obj) {
            bVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: d, reason: collision with root package name */
        private static final Queue f6439d = a1.k.f(0);

        /* renamed from: a, reason: collision with root package name */
        private int f6440a;

        /* renamed from: b, reason: collision with root package name */
        private int f6441b;

        /* renamed from: c, reason: collision with root package name */
        private Object f6442c;

        private b() {
        }

        static b a(Object obj, int i6, int i7) {
            b bVar;
            Queue queue = f6439d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b();
            }
            bVar.b(obj, i6, i7);
            return bVar;
        }

        private void b(Object obj, int i6, int i7) {
            this.f6442c = obj;
            this.f6441b = i6;
            this.f6440a = i7;
        }

        public void c() {
            Queue queue = f6439d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f6441b == bVar.f6441b && this.f6440a == bVar.f6440a && this.f6442c.equals(bVar.f6442c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f6440a * 31) + this.f6441b) * 31) + this.f6442c.hashCode();
        }
    }

    public f(long j6) {
        this.f6437a = new a(j6);
    }

    public Object a(Object obj, int i6, int i7) {
        b a7 = b.a(obj, i6, i7);
        Object g6 = this.f6437a.g(a7);
        a7.c();
        return g6;
    }

    public void b(Object obj, int i6, int i7, Object obj2) {
        this.f6437a.k(b.a(obj, i6, i7), obj2);
    }
}
