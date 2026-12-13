package Q7;

/* renamed from: Q7.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0220d0 implements InterfaceC0222e0 {

    /* renamed from: a, reason: collision with root package name */
    public final I7.l f5558a;

    public C0220d0(I7.l lVar) {
        this.f5558a = lVar;
    }

    @Override // Q7.InterfaceC0222e0
    public final void b(Throwable th) {
        this.f5558a.invoke(th);
    }

    public final String toString() {
        return "InternalCompletionHandler.UserSupplied[" + this.f5558a.getClass().getSimpleName() + '@' + E.j(this) + ']';
    }
}
