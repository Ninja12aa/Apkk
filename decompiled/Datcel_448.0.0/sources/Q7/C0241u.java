package Q7;

import java.util.concurrent.CancellationException;

/* renamed from: Q7.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0241u {

    /* renamed from: a, reason: collision with root package name */
    public final Object f5608a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0232k f5609b;

    /* renamed from: c, reason: collision with root package name */
    public final I7.l f5610c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f5611d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f5612e;

    public C0241u(Object obj, InterfaceC0232k interfaceC0232k, I7.l lVar, Object obj2, Throwable th) {
        this.f5608a = obj;
        this.f5609b = interfaceC0232k;
        this.f5610c = lVar;
        this.f5611d = obj2;
        this.f5612e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static C0241u a(C0241u c0241u, InterfaceC0232k interfaceC0232k, CancellationException cancellationException, int i9) {
        Object obj = c0241u.f5608a;
        if ((i9 & 2) != 0) {
            interfaceC0232k = c0241u.f5609b;
        }
        InterfaceC0232k interfaceC0232k2 = interfaceC0232k;
        I7.l lVar = c0241u.f5610c;
        Object obj2 = c0241u.f5611d;
        CancellationException cancellationException2 = cancellationException;
        if ((i9 & 16) != 0) {
            cancellationException2 = c0241u.f5612e;
        }
        c0241u.getClass();
        return new C0241u(obj, interfaceC0232k2, lVar, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0241u)) {
            return false;
        }
        C0241u c0241u = (C0241u) obj;
        return kotlin.jvm.internal.k.a(this.f5608a, c0241u.f5608a) && kotlin.jvm.internal.k.a(this.f5609b, c0241u.f5609b) && kotlin.jvm.internal.k.a(this.f5610c, c0241u.f5610c) && kotlin.jvm.internal.k.a(this.f5611d, c0241u.f5611d) && kotlin.jvm.internal.k.a(this.f5612e, c0241u.f5612e);
    }

    public final int hashCode() {
        Object obj = this.f5608a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC0232k interfaceC0232k = this.f5609b;
        int hashCode2 = (hashCode + (interfaceC0232k == null ? 0 : interfaceC0232k.hashCode())) * 31;
        I7.l lVar = this.f5610c;
        int hashCode3 = (hashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.f5611d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f5612e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f5608a + ", cancelHandler=" + this.f5609b + ", onCancellation=" + this.f5610c + ", idempotentResume=" + this.f5611d + ", cancelCause=" + this.f5612e + ')';
    }

    public /* synthetic */ C0241u(Object obj, InterfaceC0232k interfaceC0232k, I7.l lVar, CancellationException cancellationException, int i9) {
        this(obj, (i9 & 2) != 0 ? null : interfaceC0232k, (i9 & 4) != 0 ? null : lVar, (Object) null, (i9 & 16) != 0 ? null : cancellationException);
    }
}
