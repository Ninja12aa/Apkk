package kotlin.jvm.internal;

/* loaded from: classes.dex */
public abstract class i extends c implements h, Y4.e {
    private final int arity;

    public i(int i5, Object obj, Class cls, String str, String str2, int i6) {
        super(obj, cls, str, str2, (i6 & 1) == 1);
        this.arity = i5;
    }

    @Override // kotlin.jvm.internal.c
    public Y4.b computeReflected() {
        v.f10559a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            return getName().equals(iVar.getName()) && getSignature().equals(iVar.getSignature()) && l.a(getBoundReceiver(), iVar.getBoundReceiver()) && l.a(getOwner(), iVar.getOwner());
        }
        if (obj instanceof Y4.e) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // Y4.e
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // Y4.e
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // Y4.e
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // Y4.e
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.c, Y4.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        Y4.b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.c
    public Y4.e getReflected() {
        Y4.b compute = compute();
        if (compute != this) {
            return (Y4.e) compute;
        }
        throw new F4.g("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}
