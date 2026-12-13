package Q7;

/* renamed from: Q7.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0219d implements InterfaceC0232k {

    /* renamed from: a, reason: collision with root package name */
    public final C0217c[] f5557a;

    public C0219d(C0217c[] c0217cArr) {
        this.f5557a = c0217cArr;
    }

    public final void a() {
        for (C0217c c0217c : this.f5557a) {
            O o8 = c0217c.f5554f;
            if (o8 == null) {
                kotlin.jvm.internal.k.k("handle");
                throw null;
            }
            o8.a();
        }
    }

    @Override // Q7.InterfaceC0232k
    public final void b(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f5557a + ']';
    }
}
