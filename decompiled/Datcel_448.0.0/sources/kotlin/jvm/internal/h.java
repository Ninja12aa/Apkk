package kotlin.jvm.internal;

/* loaded from: classes.dex */
public abstract class h extends c implements g, N7.e {
    private final int arity;
    private final int flags;

    public h(int i9, Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.arity = i9;
        this.flags = 0;
    }

    @Override // kotlin.jvm.internal.c
    public N7.b computeReflected() {
        s.f13731a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return getName().equals(hVar.getName()) && getSignature().equals(hVar.getSignature()) && this.flags == hVar.flags && this.arity == hVar.arity && k.a(getBoundReceiver(), hVar.getBoundReceiver()) && k.a(getOwner(), hVar.getOwner());
        }
        if (obj instanceof N7.e) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.g
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // N7.e
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // N7.e
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // N7.e
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // N7.e
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // N7.e
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        N7.b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.c
    public N7.e getReflected() {
        N7.b compute = compute();
        if (compute != this) {
            return (N7.e) compute;
        }
        throw new H7.a("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}
