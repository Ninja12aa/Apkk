package com.bumptech.glide.util.pool;

import android.util.Log;
import androidx.core.util.Pools$Pool;
import androidx.core.util.e;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class FactoryPools {

    /* renamed from: a, reason: collision with root package name */
    private static final Resetter f6714a = new a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Factory<T> {
        Object a();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Poolable {
        com.bumptech.glide.util.pool.a e();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Resetter<T> {
        void a(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Factory {
        b() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public List a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements Resetter {
        c() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Resetter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            list.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d implements Pools$Pool {

        /* renamed from: a, reason: collision with root package name */
        private final Factory f6715a;

        /* renamed from: b, reason: collision with root package name */
        private final Resetter f6716b;

        /* renamed from: c, reason: collision with root package name */
        private final Pools$Pool f6717c;

        d(Pools$Pool pools$Pool, Factory factory, Resetter resetter) {
            this.f6717c = pools$Pool;
            this.f6715a = factory;
            this.f6716b = resetter;
        }

        @Override // androidx.core.util.Pools$Pool
        public boolean a(Object obj) {
            if (obj instanceof Poolable) {
                ((Poolable) obj).e().b(true);
            }
            this.f6716b.a(obj);
            return this.f6717c.a(obj);
        }

        @Override // androidx.core.util.Pools$Pool
        public Object b() {
            Object b7 = this.f6717c.b();
            if (b7 == null) {
                b7 = this.f6715a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    b7.getClass().toString();
                }
            }
            if (b7 instanceof Poolable) {
                ((Poolable) b7).e().b(false);
            }
            return b7;
        }
    }

    private static Pools$Pool a(Pools$Pool pools$Pool, Factory factory) {
        return b(pools$Pool, factory, c());
    }

    private static Pools$Pool b(Pools$Pool pools$Pool, Factory factory, Resetter resetter) {
        return new d(pools$Pool, factory, resetter);
    }

    private static Resetter c() {
        return f6714a;
    }

    public static Pools$Pool d(int i6, Factory factory) {
        return a(new e(i6), factory);
    }

    public static Pools$Pool e() {
        return f(20);
    }

    public static Pools$Pool f(int i6) {
        return b(new e(i6), new b(), new c());
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Resetter {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Resetter
        public void a(Object obj) {
        }
    }
}
