package androidx.work;

import android.os.Build;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private UUID f5348a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.work.impl.model.k f5349b;

    /* renamed from: c, reason: collision with root package name */
    private Set f5350c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: c, reason: collision with root package name */
        androidx.work.impl.model.k f5353c;

        /* renamed from: e, reason: collision with root package name */
        Class f5355e;

        /* renamed from: a, reason: collision with root package name */
        boolean f5351a = false;

        /* renamed from: d, reason: collision with root package name */
        Set f5354d = new HashSet();

        /* renamed from: b, reason: collision with root package name */
        UUID f5352b = UUID.randomUUID();

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Class cls) {
            this.f5355e = cls;
            this.f5353c = new androidx.work.impl.model.k(this.f5352b.toString(), cls.getName());
            a(cls.getName());
        }

        public final a a(String str) {
            this.f5354d.add(str);
            return d();
        }

        public final q b() {
            boolean z6;
            q c7 = c();
            b bVar = this.f5353c.f5179j;
            if ((Build.VERSION.SDK_INT < 24 || !bVar.e()) && !bVar.f() && !bVar.g() && !bVar.h()) {
                z6 = false;
            } else {
                z6 = true;
            }
            androidx.work.impl.model.k kVar = this.f5353c;
            if (kVar.f5186q) {
                if (!z6) {
                    if (kVar.f5176g > 0) {
                        throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                    }
                } else {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
            }
            this.f5352b = UUID.randomUUID();
            androidx.work.impl.model.k kVar2 = new androidx.work.impl.model.k(this.f5353c);
            this.f5353c = kVar2;
            kVar2.f5170a = this.f5352b.toString();
            return c7;
        }

        abstract q c();

        abstract a d();

        public final a e(b bVar) {
            this.f5353c.f5179j = bVar;
            return d();
        }

        public a f(long j6, TimeUnit timeUnit) {
            this.f5353c.f5176g = timeUnit.toMillis(j6);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f5353c.f5176g) {
                return d();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final a g(d dVar) {
            this.f5353c.f5174e = dVar;
            return d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public q(UUID uuid, androidx.work.impl.model.k kVar, Set set) {
        this.f5348a = uuid;
        this.f5349b = kVar;
        this.f5350c = set;
    }

    public String a() {
        return this.f5348a.toString();
    }

    public Set b() {
        return this.f5350c;
    }

    public androidx.work.impl.model.k c() {
        return this.f5349b;
    }
}
