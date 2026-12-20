package p174kotlin.jvm.internal;

import p174kotlin.reflect.b;
import p174kotlin.reflect.j;

/* JADX INFO: compiled from: PropertyReference.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class E extends AbstractC2982f implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31216a;

    public E() {
        this.f31216a = false;
    }

    public E(Object obj) {
        super(obj);
        this.f31216a = false;
    }

    public E(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.f31216a = (i10 & 2) == 2;
    }

    @Override // p174kotlin.jvm.internal.AbstractC2982f
    public final b compute() {
        return this.f31216a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof E) {
            E e10 = (E) obj;
            return getOwner().equals(e10.getOwner()) && getName().equals(e10.getName()) && getSignature().equals(e10.getSignature()) && Intrinsics.a(getBoundReceiver(), e10.getBoundReceiver());
        }
        if (obj instanceof j) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // p174kotlin.jvm.internal.AbstractC2982f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final j getReflected() {
        if (this.f31216a) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (j) super.getReflected();
    }

    public final String toString() {
        b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
