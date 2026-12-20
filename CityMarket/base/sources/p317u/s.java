package p317u;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.Q;
import androidx.lifecycle.z;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.medallia.digital.mobilesdk.C2606t1;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: BiometricViewModel.java */
/* JADX INFO: loaded from: classes.dex */
public class s extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Executor f36433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q.a f36434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q.d f36435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q.c f36436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3319b f36437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t f36438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f36439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f36440i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f36442k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f36443l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f36444m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f36445n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f36446o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public z<q.b> f36447p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public z<d> f36448q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public z<CharSequence> f36449r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public z<Boolean> f36450s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public z<Boolean> f36451t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public z<Boolean> f36453v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public z<Integer> f36455x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public z<CharSequence> f36456y;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f36441j = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f36452u = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f36454w = 0;

    /* JADX INFO: compiled from: BiometricViewModel.java */
    public static final class a extends C3319b.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<s> f36457a;

        public a(s sVar) {
            this.f36457a = new WeakReference<>(sVar);
        }

        @Override // p317u.C3319b.c
        public final void a(int i10, CharSequence charSequence) {
            WeakReference<s> weakReference = this.f36457a;
            if (weakReference.get() == null || weakReference.get().f36444m || !weakReference.get().f36443l) {
                return;
            }
            weakReference.get().f(new d(i10, charSequence));
        }

        @Override // p317u.C3319b.c
        public final void b() {
            WeakReference<s> weakReference = this.f36457a;
            if (weakReference.get() == null || !weakReference.get().f36443l) {
                return;
            }
            s sVar = weakReference.get();
            if (sVar.f36450s == null) {
                sVar.f36450s = new z<>();
            }
            s.j(sVar.f36450s, Boolean.TRUE);
        }

        @Override // p317u.C3319b.c
        public final void c(CharSequence charSequence) {
            WeakReference<s> weakReference = this.f36457a;
            if (weakReference.get() != null) {
                s sVar = weakReference.get();
                if (sVar.f36449r == null) {
                    sVar.f36449r = new z<>();
                }
                s.j(sVar.f36449r, charSequence);
            }
        }

        @Override // p317u.C3319b.c
        public final void d(@NonNull q.b bVar) {
            WeakReference<s> weakReference = this.f36457a;
            if (weakReference.get() == null || !weakReference.get().f36443l) {
                return;
            }
            int i10 = -1;
            if (bVar.f36414b == -1) {
                int iD = weakReference.get().d();
                if ((iD & 32767) != 0 && !p317u.c.a(iD)) {
                    i10 = 2;
                }
                bVar = new q.b(bVar.f36413a, i10);
            }
            s sVar = weakReference.get();
            if (sVar.f36447p == null) {
                sVar.f36447p = new z<>();
            }
            s.j(sVar.f36447p, bVar);
        }
    }

    /* JADX INFO: compiled from: BiometricViewModel.java */
    public static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f36458a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f36458a.post(runnable);
        }
    }

    /* JADX INFO: compiled from: BiometricViewModel.java */
    public static class c implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<s> f36459a;

        public c(s sVar) {
            this.f36459a = new WeakReference<>(sVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            WeakReference<s> weakReference = this.f36459a;
            if (weakReference.get() != null) {
                weakReference.get().i(true);
            }
        }
    }

    public static <T> void j(z<T> zVar, T t10) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            zVar.k(t10);
        } else {
            zVar.l(t10);
        }
    }

    public final int d() {
        q.d dVar = this.f36435d;
        if (dVar == null) {
            return 0;
        }
        q.c cVar = this.f36436e;
        int i10 = dVar.f36425g;
        if (i10 != 0) {
            return i10;
        }
        int i11 = cVar != null ? 15 : C2606t1.f25309c;
        return dVar.f36424f ? i11 | RecognitionOptions.TEZ_CODE : i11;
    }

    public final CharSequence e() {
        String str = this.f36440i;
        if (str != null) {
            return str;
        }
        q.d dVar = this.f36435d;
        if (dVar == null) {
            return null;
        }
        CharSequence charSequence = dVar.f36422d;
        return charSequence != null ? charSequence : "";
    }

    public final void f(d dVar) {
        if (this.f36448q == null) {
            this.f36448q = new z<>();
        }
        j(this.f36448q, dVar);
    }

    public final void g(@NonNull CharSequence charSequence) {
        if (this.f36456y == null) {
            this.f36456y = new z<>();
        }
        j(this.f36456y, charSequence);
    }

    public final void h(int i10) {
        if (this.f36455x == null) {
            this.f36455x = new z<>();
        }
        j(this.f36455x, Integer.valueOf(i10));
    }

    public final void i(boolean z10) {
        if (this.f36451t == null) {
            this.f36451t = new z<>();
        }
        j(this.f36451t, Boolean.valueOf(z10));
    }
}
