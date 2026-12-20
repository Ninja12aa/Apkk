package p357w7;

import A7.i;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import okio.Segment;
import p341v7.f;

/* JADX INFO: compiled from: UserMetadata.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f36858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f36859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f36860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f36861d = new a(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f36862e = new a(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f36863f = new m(128);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicMarkableReference<String> f36864g = new AtomicMarkableReference<>(null, false);

    /* JADX INFO: compiled from: UserMetadata.java */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicMarkableReference<e> f36865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<Runnable> f36866b = new AtomicReference<>(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f36867c;

        public a(boolean z10) {
            this.f36867c = z10;
            this.f36865a = new AtomicMarkableReference<>(new e(64, z10 ? Segment.SIZE : 1024), false);
        }

        public final void a() {
            n nVar = new n(this, 0);
            AtomicReference<Runnable> atomicReference = this.f36866b;
            while (!atomicReference.compareAndSet(null, nVar)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            o.this.f36859b.f36691b.a(nVar);
        }

        public final boolean b(String str, String str2) {
            synchronized (this) {
                try {
                    if (!this.f36865a.getReference().b(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference<e> atomicMarkableReference = this.f36865a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                    a();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public o(String str, i iVar, f fVar) {
        this.f36860c = str;
        this.f36858a = new h(iVar);
        this.f36859b = fVar;
    }
}
