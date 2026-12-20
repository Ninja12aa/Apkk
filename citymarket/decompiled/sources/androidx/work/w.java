package androidx.work;

import android.os.Build;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    private UUID f5208a;

    /* renamed from: b, reason: collision with root package name */
    private h1.p f5209b;

    /* renamed from: c, reason: collision with root package name */
    private Set f5210c;

    public static abstract class a {

        /* renamed from: c, reason: collision with root package name */
        h1.p f5213c;

        /* renamed from: e, reason: collision with root package name */
        Class f5215e;

        /* renamed from: a, reason: collision with root package name */
        boolean f5211a = false;

        /* renamed from: d, reason: collision with root package name */
        Set f5214d = new HashSet();

        /* renamed from: b, reason: collision with root package name */
        UUID f5212b = UUID.randomUUID();

        a(Class cls) {
            this.f5215e = cls;
            this.f5213c = new h1.p(this.f5212b.toString(), cls.getName());
            a(cls.getName());
        }

        public final a a(String str) {
            this.f5214d.add(str);
            return d();
        }

        public final w b() {
            w c10 = c();
            c cVar = this.f5213c.f28368j;
            int i10 = Build.VERSION.SDK_INT;
            boolean z10 = (i10 >= 24 && cVar.e()) || cVar.f() || cVar.g() || (i10 >= 23 && cVar.h());
            h1.p pVar = this.f5213c;
            if (pVar.f28375q) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (pVar.f28365g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            this.f5212b = UUID.randomUUID();
            h1.p pVar2 = new h1.p(this.f5213c);
            this.f5213c = pVar2;
            pVar2.f28359a = this.f5212b.toString();
            return c10;
        }

        abstract w c();

        abstract a d();

        public final a e(androidx.work.a aVar, long j10, TimeUnit timeUnit) {
            this.f5211a = true;
            h1.p pVar = this.f5213c;
            pVar.f28370l = aVar;
            pVar.e(timeUnit.toMillis(j10));
            return d();
        }

        public final a f(c cVar) {
            this.f5213c.f28368j = cVar;
            return d();
        }

        public a g(long j10, TimeUnit timeUnit) {
            this.f5213c.f28365g = timeUnit.toMillis(j10);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f5213c.f28365g) {
                return d();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final a h(e eVar) {
            this.f5213c.f28363e = eVar;
            return d();
        }
    }

    protected w(UUID uuid, h1.p pVar, Set set) {
        this.f5208a = uuid;
        this.f5209b = pVar;
        this.f5210c = set;
    }

    public UUID a() {
        return this.f5208a;
    }

    public String b() {
        return this.f5208a.toString();
    }

    public Set c() {
        return this.f5210c;
    }

    public h1.p d() {
        return this.f5209b;
    }
}
