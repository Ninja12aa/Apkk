package x3;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class t {

    class a implements s {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f36070a;

        a(Runnable runnable) {
            this.f36070a = runnable;
        }

        @Override // x3.s
        public Object run() {
            this.f36070a.run();
            return null;
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f36071a;

        b(Iterable iterable) {
            this.f36071a = iterable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f36071a.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }

    public static s a(Runnable runnable) {
        return new a(runnable);
    }

    public static Runnable b(Iterable iterable) {
        return new b(iterable);
    }
}
