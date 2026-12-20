package p174kotlin.reflect.jvm.internal.impl.types;

import Zd.l;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p125he.c;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.renderer.m;
import p174kotlin.reflect.jvm.internal.impl.renderer.t;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class G extends F0 implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y f32697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Y f32698c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(@NotNull Y lowerBound, @NotNull Y upperBound) {
        super(null);
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        this.f32697b = lowerBound;
        this.f32698c = upperBound;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final List<w0> K0() {
        return T0().K0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public o0 L0() {
        return T0().L0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public final p0 M0() {
        return T0().M0();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    public boolean N0() {
        return T0().N0();
    }

    @NotNull
    public abstract Y T0();

    @NotNull
    public abstract String U0(@NotNull t tVar, @NotNull t tVar2);

    @Override // p174kotlin.reflect.jvm.internal.impl.types.P
    @NotNull
    public l s() {
        return T0().s();
    }

    @NotNull
    public String toString() {
        return m.f32546d.X(this);
    }
}
