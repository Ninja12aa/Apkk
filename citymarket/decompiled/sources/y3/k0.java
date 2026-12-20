package y3;

/* loaded from: classes.dex */
public abstract class k0 implements q1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(k0 k0Var, Object obj) {
        aa.k.f(k0Var, "this$0");
        k0Var.c(obj);
    }

    @Override // y3.q1
    public void a(final Object obj) {
        u3.g0.f34458c.h(new Runnable() { // from class: y3.j0
            @Override // java.lang.Runnable
            public final void run() {
                k0.d(k0.this, obj);
            }
        });
    }

    protected abstract void c(Object obj);
}
