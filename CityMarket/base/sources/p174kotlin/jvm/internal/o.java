package p174kotlin.jvm.internal;

import p174kotlin.reflect.b;
import p174kotlin.reflect.g;

/* JADX INFO: compiled from: FunctionReference.java */
/* JADX INFO: loaded from: classes3.dex */
public class o extends AbstractC2982f implements InterfaceC2985n, g {
    private final int arity;

    public o(int i10) {
        this(i10, AbstractC2982f.NO_RECEIVER, null, null, null, 0);
    }

    public o(int i10, Object obj) {
        this(i10, obj, null, null, null, 0);
    }

    public o(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
    }

    @Override // p174kotlin.jvm.internal.AbstractC2982f
    public b computeReflected() {
        return J.f31221a.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            return getF31306h().equals(oVar.getF31306h()) && getSignature().equals(oVar.getSignature()) && Intrinsics.a(getBoundReceiver(), oVar.getBoundReceiver()) && Intrinsics.a(getOwner(), oVar.getOwner());
        }
        if (obj instanceof g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // p174kotlin.jvm.internal.InterfaceC2985n
    public int getArity() {
        return this.arity;
    }

    @Override // p174kotlin.jvm.internal.AbstractC2982f
    public g getReflected() {
        return (g) super.getReflected();
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getF31306h().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // p174kotlin.reflect.g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p174kotlin.reflect.g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p174kotlin.reflect.g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p174kotlin.reflect.g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // p174kotlin.jvm.internal.AbstractC2982f, p174kotlin.reflect.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        if ("<init>".equals(getF31306h())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getF31306h() + " (Kotlin reflection is not available)";
    }
}
