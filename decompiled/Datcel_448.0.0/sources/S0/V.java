package S0;

/* loaded from: classes.dex */
public final /* synthetic */ class V implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5941a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f5942b;

    public /* synthetic */ V(a0 a0Var, int i9) {
        this.f5941a = i9;
        this.f5942b = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5941a) {
            case 0:
                this.f5942b.f5989V = true;
                break;
            case 1:
                this.f5942b.A();
                break;
            default:
                a0 a0Var = this.f5942b;
                if (!a0Var.f5997b0) {
                    G g2 = a0Var.f5973E;
                    g2.getClass();
                    g2.i(a0Var);
                    break;
                }
                break;
        }
    }
}
