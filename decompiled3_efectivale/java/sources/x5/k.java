package x5;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Object f15483a;

    /* renamed from: b, reason: collision with root package name */
    public final f f15484b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f15485c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f15486d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f15487e;

    public k(Object obj, f fVar, Function1 function1, Object obj2, Throwable th) {
        this.f15483a = obj;
        this.f15484b = fVar;
        this.f15485c = function1;
        this.f15486d = obj2;
        this.f15487e = th;
    }

    public static /* synthetic */ k b(k kVar, Object obj, f fVar, Function1 function1, Object obj2, Throwable th, int i6, Object obj3) {
        if ((i6 & 1) != 0) {
            obj = kVar.f15483a;
        }
        if ((i6 & 2) != 0) {
            fVar = kVar.f15484b;
        }
        if ((i6 & 4) != 0) {
            function1 = kVar.f15485c;
        }
        if ((i6 & 8) != 0) {
            obj2 = kVar.f15486d;
        }
        if ((i6 & 16) != 0) {
            th = kVar.f15487e;
        }
        Throwable th2 = th;
        Function1 function12 = function1;
        return kVar.a(obj, fVar, function12, obj2, th2);
    }

    public final k a(Object obj, f fVar, Function1 function1, Object obj2, Throwable th) {
        return new k(obj, fVar, function1, obj2, th);
    }

    public final boolean c() {
        if (this.f15487e != null) {
            return true;
        }
        return false;
    }

    public final void d(h hVar, Throwable th) {
        f fVar = this.f15484b;
        if (fVar != null) {
            hVar.j(fVar, th);
        }
        Function1 function1 = this.f15485c;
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
        if (s5.h.a(this.f15483a, kVar.f15483a) && s5.h.a(this.f15484b, kVar.f15484b) && s5.h.a(this.f15485c, kVar.f15485c) && s5.h.a(this.f15486d, kVar.f15486d) && s5.h.a(this.f15487e, kVar.f15487e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        Object obj = this.f15483a;
        int i6 = 0;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i7 = hashCode * 31;
        f fVar = this.f15484b;
        if (fVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = fVar.hashCode();
        }
        int i8 = (i7 + hashCode2) * 31;
        Function1 function1 = this.f15485c;
        if (function1 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = function1.hashCode();
        }
        int i9 = (i8 + hashCode3) * 31;
        Object obj2 = this.f15486d;
        if (obj2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj2.hashCode();
        }
        int i10 = (i9 + hashCode4) * 31;
        Throwable th = this.f15487e;
        if (th != null) {
            i6 = th.hashCode();
        }
        return i10 + i6;
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f15483a + ", cancelHandler=" + this.f15484b + ", onCancellation=" + this.f15485c + ", idempotentResume=" + this.f15486d + ", cancelCause=" + this.f15487e + ')';
    }

    public /* synthetic */ k(Object obj, f fVar, Function1 function1, Object obj2, Throwable th, int i6, s5.f fVar2) {
        this(obj, (i6 & 2) != 0 ? null : fVar, (i6 & 4) != 0 ? null : function1, (i6 & 8) != 0 ? null : obj2, (i6 & 16) != 0 ? null : th);
    }
}
