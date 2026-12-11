package Y;

import B.AbstractC0020i;
import D.RunnableC0092l0;
import V.C0207x;
import X2.K3;
import android.content.Context;
import c0.C0730s;
import c0.C0732u;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final G.k f4055a;

    /* renamed from: d, reason: collision with root package name */
    public final m f4058d;

    /* renamed from: e, reason: collision with root package name */
    public final n f4059e;

    /* renamed from: f, reason: collision with root package name */
    public final long f4060f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f4063i;
    public G.k j;

    /* renamed from: k, reason: collision with root package name */
    public U.g f4064k;

    /* renamed from: l, reason: collision with root package name */
    public C0732u f4065l;

    /* renamed from: m, reason: collision with root package name */
    public U.g f4066m;

    /* renamed from: n, reason: collision with root package name */
    public b f4067n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f4068o;

    /* renamed from: p, reason: collision with root package name */
    public long f4069p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4070q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f4071r;

    /* renamed from: s, reason: collision with root package name */
    public byte[] f4072s;

    /* renamed from: t, reason: collision with root package name */
    public double f4073t;

    /* renamed from: v, reason: collision with root package name */
    public final int f4075v;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f4056b = new AtomicReference(null);

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f4057c = new AtomicBoolean(false);

    /* renamed from: g, reason: collision with root package name */
    public int f4061g = 1;

    /* renamed from: h, reason: collision with root package name */
    public X.b f4062h = X.b.f3643T;

    /* renamed from: u, reason: collision with root package name */
    public long f4074u = 0;

    public c(i iVar, G.k kVar, Context context) {
        G.k kVar2 = new G.k(kVar);
        this.f4055a = kVar2;
        this.f4060f = TimeUnit.MILLISECONDS.toNanos(3000L);
        try {
            m mVar = new m(new h(iVar, context), iVar);
            this.f4058d = mVar;
            C0207x c0207x = new C0207x(this);
            v0.e.g(!mVar.f4103a.get(), "AudioStream can not be started when setCallback.");
            mVar.a();
            mVar.f4106d.execute(new RunnableC0092l0(mVar, c0207x, kVar2, 13));
            this.f4059e = new n(iVar);
            this.f4075v = iVar.f4094d;
        } catch (e | IllegalArgumentException e6) {
            throw new d("Unable to create AudioStream", e6);
        }
    }

    public final void a() {
        G.k kVar = this.j;
        U.g gVar = this.f4064k;
        if (kVar == null || gVar == null) {
            return;
        }
        boolean z2 = this.f4071r || this.f4068o || this.f4070q;
        if (Objects.equals(this.f4056b.getAndSet(Boolean.valueOf(z2)), Boolean.valueOf(z2))) {
            return;
        }
        kVar.execute(new A.d(gVar, z2, 1));
    }

    public final void b(C0732u c0732u) {
        C0732u c0732u2 = this.f4065l;
        X.b bVar = null;
        if (c0732u2 != null) {
            b bVar2 = this.f4067n;
            Objects.requireNonNull(bVar2);
            c0732u2.k(bVar2);
            this.f4065l = null;
            this.f4067n = null;
            this.f4066m = null;
            this.f4062h = X.b.f3643T;
            f();
        }
        if (c0732u != null) {
            this.f4065l = c0732u;
            this.f4067n = new b(this, c0732u);
            this.f4066m = new U.g(12, this, c0732u, false);
            try {
                ListenableFuture c6 = c0732u.c();
                if (((androidx.concurrent.futures.n) c6).f5597T.isDone()) {
                    bVar = (X.b) ((androidx.concurrent.futures.n) c6).f5597T.get();
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
            if (bVar != null) {
                this.f4062h = bVar;
                f();
            }
            this.f4065l.a(this.f4055a, this.f4067n);
        }
    }

    public final void c() {
        C0732u c0732u = this.f4065l;
        Objects.requireNonNull(c0732u);
        androidx.concurrent.futures.n a3 = K3.a(new C0730s(c0732u, 1));
        U.g gVar = this.f4066m;
        Objects.requireNonNull(gVar);
        H.l.a(a3, gVar, this.f4055a);
    }

    public final void d(int i5) {
        B5.a.b("AudioSource", "Transitioning internal state: " + AbstractC0020i.x(this.f4061g) + " --> " + AbstractC0020i.x(i5));
        this.f4061g = i5;
    }

    public final void e() {
        if (this.f4063i) {
            this.f4063i = false;
            B5.a.b("AudioSource", "stopSendingAudio");
            m mVar = this.f4058d;
            mVar.a();
            if (mVar.f4103a.getAndSet(false)) {
                mVar.f4106d.execute(new k(mVar, 0));
            }
        }
    }

    public final void f() {
        if (this.f4061g != 2) {
            e();
            return;
        }
        boolean z2 = this.f4062h == X.b.f3642S;
        boolean z6 = !z2;
        G.k kVar = this.j;
        U.g gVar = this.f4064k;
        if (kVar != null && gVar != null && this.f4057c.getAndSet(z6) != z6) {
            kVar.execute(new A.b(gVar, z6));
        }
        if (!z2) {
            e();
            return;
        }
        if (this.f4063i) {
            return;
        }
        try {
            B5.a.b("AudioSource", "startSendingAudio");
            this.f4058d.c();
            this.f4068o = false;
        } catch (e e6) {
            B5.a.i("AudioSource", "Failed to start AudioStream", e6);
            this.f4068o = true;
            n nVar = this.f4059e;
            nVar.a();
            if (!nVar.f4114a.getAndSet(true)) {
                nVar.f4119f = System.nanoTime();
            }
            this.f4069p = System.nanoTime();
            a();
        }
        this.f4063i = true;
        c();
    }
}
