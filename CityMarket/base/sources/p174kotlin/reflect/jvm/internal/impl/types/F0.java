package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class F0 extends P {
    private F0() {
        super(null);
    }

    public /* synthetic */ F0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final F0 P0() {
        return this;
    }

    @NotNull
    public abstract F0 Q0(boolean z10);

    @NotNull
    public abstract F0 R0(@NotNull g gVar);

    @NotNull
    public abstract F0 S0(@NotNull o0 o0Var);
}
