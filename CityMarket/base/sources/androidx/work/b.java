package androidx.work;

import N1.C0916d;
import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: Configuration.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ExecutorService f16044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ExecutorService f16045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final s f16046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final h f16047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final C0916d f16048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16051h;

    /* JADX INFO: compiled from: Configuration.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ExecutorService f16052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s f16053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f16054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ExecutorService f16055d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C0916d f16056e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f16057f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f16058g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f16059h;

        public a() {
            this.f16057f = 4;
            this.f16058g = Integer.MAX_VALUE;
            this.f16059h = 20;
        }

        public a(@NonNull b bVar) {
            this.f16052a = bVar.f16044a;
            this.f16053b = bVar.f16046c;
            this.f16054c = bVar.f16047d;
            this.f16055d = bVar.f16045b;
            this.f16057f = bVar.f16049f;
            this.f16058g = bVar.f16050g;
            this.f16059h = bVar.f16051h;
            this.f16056e = bVar.f16048e;
        }
    }

    /* JADX INFO: renamed from: androidx.work.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Configuration.java */
    public interface InterfaceC0202b {
        @NonNull
        b a();
    }

    public b(@NonNull a aVar) {
        ExecutorService executorService = aVar.f16052a;
        if (executorService == null) {
            this.f16044a = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new androidx.work.a(this, false));
        } else {
            this.f16044a = executorService;
        }
        ExecutorService executorService2 = aVar.f16055d;
        if (executorService2 == null) {
            this.f16045b = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new androidx.work.a(this, true));
        } else {
            this.f16045b = executorService2;
        }
        s sVar = aVar.f16053b;
        if (sVar == null) {
            String str = t.f16178a;
            this.f16046c = new s();
        } else {
            this.f16046c = sVar;
        }
        h hVar = aVar.f16054c;
        if (hVar == null) {
            this.f16047d = new h();
        } else {
            this.f16047d = hVar;
        }
        C0916d c0916d = aVar.f16056e;
        if (c0916d == null) {
            this.f16048e = new C0916d();
        } else {
            this.f16048e = c0916d;
        }
        this.f16049f = aVar.f16057f;
        this.f16050g = aVar.f16058g;
        this.f16051h = aVar.f16059h;
    }
}
