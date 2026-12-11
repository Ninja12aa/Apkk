package c5;

import java.util.concurrent.CancellationException;

/* renamed from: c5.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0761o {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6624a;

    /* renamed from: b, reason: collision with root package name */
    public final C0751e f6625b;

    /* renamed from: c, reason: collision with root package name */
    public final R4.q f6626c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f6627d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f6628e;

    public C0761o(Object obj, C0751e c0751e, R4.q qVar, Object obj2, Throwable th) {
        this.f6624a = obj;
        this.f6625b = c0751e;
        this.f6626c = qVar;
        this.f6627d = obj2;
        this.f6628e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static C0761o a(C0761o c0761o, C0751e c0751e, CancellationException cancellationException, int i5) {
        Object obj = c0761o.f6624a;
        if ((i5 & 2) != 0) {
            c0751e = c0761o.f6625b;
        }
        C0751e c0751e2 = c0751e;
        R4.q qVar = c0761o.f6626c;
        Object obj2 = c0761o.f6627d;
        CancellationException cancellationException2 = cancellationException;
        if ((i5 & 16) != 0) {
            cancellationException2 = c0761o.f6628e;
        }
        c0761o.getClass();
        return new C0761o(obj, c0751e2, qVar, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0761o)) {
            return false;
        }
        C0761o c0761o = (C0761o) obj;
        return kotlin.jvm.internal.l.a(this.f6624a, c0761o.f6624a) && kotlin.jvm.internal.l.a(this.f6625b, c0761o.f6625b) && kotlin.jvm.internal.l.a(this.f6626c, c0761o.f6626c) && kotlin.jvm.internal.l.a(this.f6627d, c0761o.f6627d) && kotlin.jvm.internal.l.a(this.f6628e, c0761o.f6628e);
    }

    public final int hashCode() {
        Object obj = this.f6624a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        C0751e c0751e = this.f6625b;
        int hashCode2 = (hashCode + (c0751e == null ? 0 : c0751e.hashCode())) * 31;
        R4.q qVar = this.f6626c;
        int hashCode3 = (hashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        Object obj2 = this.f6627d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f6628e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f6624a + ", cancelHandler=" + this.f6625b + ", onCancellation=" + this.f6626c + ", idempotentResume=" + this.f6627d + ", cancelCause=" + this.f6628e + ')';
    }

    public /* synthetic */ C0761o(Object obj, C0751e c0751e, R4.q qVar, CancellationException cancellationException, int i5) {
        this(obj, (i5 & 2) != 0 ? null : c0751e, (i5 & 4) != 0 ? null : qVar, (Object) null, (i5 & 16) != 0 ? null : cancellationException);
    }
}
