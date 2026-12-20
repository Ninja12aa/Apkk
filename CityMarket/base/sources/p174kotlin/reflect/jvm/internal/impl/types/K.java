package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3366d;
import p394yd.Y;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class K extends z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y[] f32701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final w0[] f32702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32703d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public K(@NotNull List<? extends Y> parameters, @NotNull List<? extends w0> argumentsList) {
        this((Y[]) parameters.toArray(new Y[0]), (w0[]) argumentsList.toArray(new w0[0]), false, 4, null);
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(argumentsList, "argumentsList");
    }

    public K(@NotNull Y[] parameters, @NotNull w0[] arguments, boolean z10) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f32701b = parameters;
        this.f32702c = arguments;
        this.f32703d = z10;
        int length = parameters.length;
        int length2 = arguments.length;
    }

    public /* synthetic */ K(Y[] yArr, w0[] w0VarArr, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(yArr, w0VarArr, (i10 & 4) != 0 ? false : z10);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final boolean b() {
        return this.f32703d;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    @Nullable
    public final w0 e(@NotNull P key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC3366d interfaceC3366dQ = key.M0().q();
        Y y10 = interfaceC3366dQ instanceof Y ? (Y) interfaceC3366dQ : null;
        if (y10 == null) {
            return null;
        }
        int i10 = y10.i();
        Y[] yArr = this.f32701b;
        if (i10 >= yArr.length || !Intrinsics.a(yArr[i10].k(), y10.k())) {
            return null;
        }
        return this.f32702c[i10];
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final boolean f() {
        return this.f32702c.length == 0;
    }
}
