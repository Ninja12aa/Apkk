package Q7;

/* loaded from: classes.dex */
public final class E0 extends V7.s implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    public final long f5520e;

    public E0(long j9, B7.c cVar) {
        super(cVar, cVar.getContext());
        this.f5520e = j9;
    }

    @Override // Q7.u0
    public final String E() {
        return super.E() + "(timeMillis=" + this.f5520e + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        E.i(this.f5549c);
        j(new D0(U4.e.j(new StringBuilder("Timed out waiting for "), this.f5520e, " ms"), this));
    }
}
