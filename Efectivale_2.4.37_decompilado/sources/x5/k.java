package x5;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Object f15497a;

    /* renamed from: b, reason: collision with root package name */
    public final f f15498b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f15499c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f15500d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f15501e;

    public k(Object obj, f fVar, Function1 function1, Object obj2, Throwable th) {
        this.f15497a = obj;
        this.f15498b = fVar;
        this.f15499c = function1;
        this.f15500d = obj2;
        this.f15501e = th;
    }

    public static /* synthetic */ k b(k kVar, Object obj, f fVar, Function1 function1, Object obj2, Throwable th, int i6, Object obj3) {
        if ((i6 & 1) != 0) {
            obj = kVar.f15497a;
        }
        if ((i6 & 2) != 0) {
            fVar = kVar.f15498b;
        }
        if ((i6 & 4) != 0) {
            function1 = kVar.f15499c;
        }
        if ((i6 & 8) != 0) {
            obj2 = kVar.f15500d;
        }
        if ((i6 & 16) != 0) {
            th = kVar.f15501e;
        }
        Throwable th2 = th;
        Function1 function12 = function1;
        return kVar.a(obj, fVar, function12, obj2, th2);
    }

    public final k a(Object obj, f fVar, Function1 function1, Object obj2, Throwable th) {
        return new k(obj, fVar, function1, obj2, th);
    }

    public final boolean c() {
        if (this.f15501e != null) {
            return true;
        }
        return false;
    }

    public final void d(h hVar, Throwable th) {
        f fVar = this.f15498b;
        if (fVar != null) {
            hVar.j(fVar, th);
        }
        Function1 function1 = this.f15499c;
        if (function1 != null) {
            hVar.k(function1, th);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (s5.h.a(this.f15497a, kVar.f15497a) && s5.h.a(this.f15498b, kVar.f15498b) && s5.h.a(this.f15499c, kVar.f15499c) && s5.h.a(this.f15500d, kVar.f15500d) && s5.h.a(this.f15501e, kVar.f15501e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        Object obj = this.f15497a;
        int i6 = 0;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i7 = hashCode * 31;
        f fVar = this.f15498b;
        if (fVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = fVar.hashCode();
        }
        int i8 = (i7 + hashCode2) * 31;
        Function1 function1 = this.f15499c;
        if (function1 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = function1.hashCode();
        }
        int i9 = (i8 + hashCode3) * 31;
        Object obj2 = this.f15500d;
        if (obj2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj2.hashCode();
        }
        int i10 = (i9 + hashCode4) * 31;
        Throwable th = this.f15501e;
        if (th != null) {
            i6 = th.hashCode();
        }
        return i10 + i6;
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f15497a + ", cancelHandler=" + this.f15498b + ", onCancellation=" + this.f15499c + ", idempotentResume=" + this.f15500d + ", cancelCause=" + this.f15501e + ')';
    }

    public /* synthetic */ k(Object obj, f fVar, Function1 function1, Object obj2, Throwable th, int i6, s5.f fVar2) {
        this(obj, (i6 & 2) != 0 ? null : fVar, (i6 & 4) != 0 ? null : function1, (i6 & 8) != 0 ? null : obj2, (i6 & 16) != 0 ? null : th);
    }
}
