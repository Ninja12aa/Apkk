package a0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public Object f5384a;

    /* renamed from: b, reason: collision with root package name */
    public m f5385b;

    /* renamed from: c, reason: collision with root package name */
    public n f5386c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5387d;

    public final boolean a(Object obj) {
        boolean z3 = true;
        this.f5387d = true;
        m mVar = this.f5385b;
        if (mVar == null || !mVar.f5390L.j(obj)) {
            z3 = false;
        }
        if (z3) {
            this.f5384a = null;
            this.f5385b = null;
            this.f5386c = null;
        }
        return z3;
    }

    public final boolean b(Throwable th) {
        boolean z3 = true;
        this.f5387d = true;
        m mVar = this.f5385b;
        if (mVar == null || !mVar.f5390L.k(th)) {
            z3 = false;
        }
        if (z3) {
            this.f5384a = null;
            this.f5385b = null;
            this.f5386c = null;
        }
        return z3;
    }

    public final void finalize() {
        n nVar;
        m mVar = this.f5385b;
        if (mVar != null) {
            l lVar = mVar.f5390L;
            if (!lVar.isDone()) {
                lVar.k(new Throwable("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f5384a));
            }
        }
        if (!this.f5387d && (nVar = this.f5386c) != null) {
            nVar.j(null);
        }
    }
}
