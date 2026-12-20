package W1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.UUID;

/* JADX INFO: compiled from: WorkForegroundRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class u implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f8779g = androidx.work.l.g("WorkForegroundRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.utils.futures.b<Void> f8780a = androidx.work.impl.utils.futures.b.j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V1.r f8782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.k f8783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.f f8784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X1.a f8785f;

    /* JADX INFO: compiled from: WorkForegroundRunnable.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.work.impl.utils.futures.b f8786a;

        public a(androidx.work.impl.utils.futures.b bVar) {
            this.f8786a = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            if (u.this.f8780a.f16131a instanceof androidx.work.impl.utils.futures.a.c) {
                return;
            }
            try {
                androidx.work.e eVar = (androidx.work.e) this.f8786a.get();
                if (eVar == null) {
                    throw new IllegalStateException("Worker was marked important (" + u.this.f8782c.f8451c + ") but did not provide ForegroundInfo");
                }
                androidx.work.l.e().a(u.f8779g, "Updating notification for " + u.this.f8782c.f8451c);
                u uVar = u.this;
                androidx.work.impl.utils.futures.b<Void> bVar = uVar.f8780a;
                androidx.work.f fVar = uVar.f8784e;
                Context context = uVar.f8781b;
                UUID id2 = uVar.f8783d.getId();
                w wVar = (w) fVar;
                wVar.getClass();
                androidx.work.impl.utils.futures.b bVarJ = androidx.work.impl.utils.futures.b.j();
                wVar.f8793a.a(new v(wVar, bVarJ, id2, eVar, context));
                bVar.m(bVarJ);
            } catch (Throwable th) {
                u.this.f8780a.l(th);
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public u(@NonNull Context context, @NonNull V1.r rVar, @NonNull androidx.work.k kVar, @NonNull androidx.work.f fVar, @NonNull X1.a aVar) {
        this.f8781b = context;
        this.f8782c = rVar;
        this.f8783d = kVar;
        this.f8784e = fVar;
        this.f8785f = aVar;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public final void run() {
        if (!this.f8782c.f8465q || Build.VERSION.SDK_INT >= 31) {
            this.f8780a.k(null);
            return;
        }
        androidx.work.impl.utils.futures.b bVarJ = androidx.work.impl.utils.futures.b.j();
        X1.b bVar = (X1.b) this.f8785f;
        bVar.f9329c.execute(new A3.f(15, this, bVarJ));
        bVarJ.c(new a(bVarJ), bVar.f9329c);
    }
}
