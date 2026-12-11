package kotlin.jvm.internal;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a implements h, Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final Object f10548S;

    /* renamed from: T, reason: collision with root package name */
    public final boolean f10549T = false;

    /* renamed from: U, reason: collision with root package name */
    public final int f10550U = 2;

    public a(Object obj) {
        this.f10548S = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f10549T == aVar.f10549T && this.f10550U == aVar.f10550U && l.a(this.f10548S, aVar.f10548S) && AtomicReference.class.equals(AtomicReference.class);
    }

    @Override // kotlin.jvm.internal.h
    public final int getArity() {
        return 2;
    }

    public final int hashCode() {
        return ((((((((((AtomicReference.class.hashCode() + ((this.f10548S != null ? r0.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + (this.f10549T ? 1231 : 1237)) * 31) + 2) * 31) + this.f10550U;
    }

    public final String toString() {
        v.f10559a.getClass();
        return w.a(this);
    }
}
