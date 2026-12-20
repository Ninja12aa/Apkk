package Wc;

import Fc.r;
import Rc.l;
import Rc.m;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f9168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f9169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f9170c;

    /* JADX INFO: renamed from: Wc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Schedulers.java */
    public static final class C0123a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Rc.b f9171a = new Rc.b();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class b implements Callable<r> {
        @Override // java.util.concurrent.Callable
        public final r call() {
            return C0123a.f9171a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class c implements Callable<r> {
        @Override // java.util.concurrent.Callable
        public final r call() {
            return d.f9172a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Rc.d f9172a = new Rc.d();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Rc.e f9173a = new Rc.e();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class f implements Callable<r> {
        @Override // java.util.concurrent.Callable
        public final r call() {
            return e.f9173a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f9174a = new l();
    }

    /* JADX INFO: compiled from: Schedulers.java */
    public static final class h implements Callable<r> {
        @Override // java.util.concurrent.Callable
        public final r call() {
            return g.f9174a;
        }
    }

    static {
        h hVar = new h();
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        Vc.a.a(hVar);
        f9168a = Vc.a.a(new b());
        f9169b = Vc.a.a(new c());
        f9170c = m.f6603b;
        Vc.a.a(new f());
    }

    private a() {
        throw new IllegalStateException("No instances!");
    }
}
