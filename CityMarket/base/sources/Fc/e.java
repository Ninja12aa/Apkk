package Fc;

/* JADX INFO: compiled from: Flowable.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e<T> implements Ue.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f2291a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public final void a(f<? super T> fVar) {
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        try {
            b(fVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            Hc.b.a(th);
            Vc.a.b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void b(f fVar);
}
