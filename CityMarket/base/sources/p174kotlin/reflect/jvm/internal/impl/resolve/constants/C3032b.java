package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p378xd.j;
import p378xd.p;
import p394yd.InterfaceC3385x;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public class C3032b extends g<List<? extends g<?>>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<InterfaceC3385x, P> f32639b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3032b(@NotNull List<? extends g<?>> value, @NotNull Function1<? super InterfaceC3385x, ? extends P> computeType) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(computeType, "computeType");
        this.f32639b = computeType;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final P a(@NotNull InterfaceC3385x module) {
        Intrinsics.checkNotNullParameter(module, "module");
        P pInvoke = this.f32639b.invoke(module);
        if (!j.z(pInvoke) && !j.G(pInvoke) && !j.C(pInvoke, p.a.f37485X.f32390a) && !j.C(pInvoke, p.a.f37486Y.f32390a) && !j.C(pInvoke, p.a.f37487Z.f32390a)) {
            j.C(pInvoke, p.a.f37489a0.f32390a);
        }
        return pInvoke;
    }
}
