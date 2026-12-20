package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p093fe.i;
import p394yd.InterfaceC3366d;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassifierBasedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3061t implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32838a;

    public abstract boolean b(@NotNull InterfaceC3366d interfaceC3366d);

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0) || obj.hashCode() != hashCode()) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (p0Var.getParameters().size() != getParameters().size()) {
            return false;
        }
        InterfaceC3366d interfaceC3366dQ = q();
        InterfaceC3366d interfaceC3366dQ2 = p0Var.q();
        if (interfaceC3366dQ2 == null || i.f(interfaceC3366dQ) || Td.i.o(interfaceC3366dQ) || i.f(interfaceC3366dQ2) || Td.i.o(interfaceC3366dQ2)) {
            return false;
        }
        return b(interfaceC3366dQ2);
    }

    public final int hashCode() {
        int i10 = this.f32838a;
        if (i10 != 0) {
            return i10;
        }
        InterfaceC3366d interfaceC3366dQ = q();
        int iIdentityHashCode = (i.f(interfaceC3366dQ) || Td.i.o(interfaceC3366dQ)) ? System.identityHashCode(this) : Td.i.g(interfaceC3366dQ).f32394a.hashCode();
        this.f32838a = iIdentityHashCode;
        return iIdentityHashCode;
    }
}
