package P5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0593m {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3802a;

    /* renamed from: b, reason: collision with root package name */
    public final G f3803b;

    /* renamed from: c, reason: collision with root package name */
    public final F5.n f3804c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f3805d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f3806e;

    public C0593m(Object obj, G g6, F5.n nVar, Object obj2, Throwable th) {
        this.f3802a = obj;
        this.f3803b = g6;
        this.f3804c = nVar;
        this.f3805d = obj2;
        this.f3806e = th;
    }

    public static C0593m a(C0593m c0593m, G g6, Throwable th, int i6) {
        Object obj = c0593m.f3802a;
        if ((i6 & 2) != 0) {
            g6 = c0593m.f3803b;
        }
        G g7 = g6;
        F5.n nVar = c0593m.f3804c;
        Object obj2 = c0593m.f3805d;
        if ((i6 & 16) != 0) {
            th = c0593m.f3806e;
        }
        return new C0593m(obj, g7, nVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0593m)) {
            return false;
        }
        C0593m c0593m = (C0593m) obj;
        if (G5.i.a(this.f3802a, c0593m.f3802a) && G5.i.a(this.f3803b, c0593m.f3803b) && G5.i.a(this.f3804c, c0593m.f3804c) && G5.i.a(this.f3805d, c0593m.f3805d) && G5.i.a(this.f3806e, c0593m.f3806e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i6 = 0;
        Object obj = this.f3802a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i7 = hashCode * 31;
        G g6 = this.f3803b;
        if (g6 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = g6.hashCode();
        }
        int i8 = (i7 + hashCode2) * 31;
        F5.n nVar = this.f3804c;
        if (nVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = nVar.hashCode();
        }
        int i9 = (i8 + hashCode3) * 31;
        Object obj2 = this.f3805d;
        if (obj2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj2.hashCode();
        }
        int i10 = (i9 + hashCode4) * 31;
        Throwable th = this.f3806e;
        if (th != null) {
            i6 = th.hashCode();
        }
        return i10 + i6;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f3802a + ", cancelHandler=" + this.f3803b + ", onCancellation=" + this.f3804c + ", idempotentResume=" + this.f3805d + ", cancelCause=" + this.f3806e + ')';
    }

    public /* synthetic */ C0593m(Object obj, G g6, F5.n nVar, Throwable th, int i6) {
        this(obj, (i6 & 2) != 0 ? null : g6, (i6 & 4) != 0 ? null : nVar, (Object) null, (i6 & 16) != 0 ? null : th);
    }
}
