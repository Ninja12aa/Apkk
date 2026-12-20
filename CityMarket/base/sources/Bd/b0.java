package Bd;

import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function0;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: VariableDescriptorWithInitializerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b0 extends a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p174kotlin.reflect.jvm.internal.impl.storage.j<p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> f743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0<p174kotlin.reflect.jvm.internal.impl.storage.j<p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>>> f744h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(@NotNull InterfaceC3369g interfaceC3369g, @NotNull p409zd.g gVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @Nullable p174kotlin.reflect.jvm.internal.impl.types.P p10, boolean z10, @NotNull p394yd.T t10) {
        super(interfaceC3369g, gVar, fVar, p10, t10);
        if (interfaceC3369g == null) {
            H(0);
            throw null;
        }
        if (gVar == null) {
            H(1);
            throw null;
        }
        if (fVar == null) {
            H(2);
            throw null;
        }
        if (t10 == null) {
            H(3);
            throw null;
        }
        this.f742f = z10;
    }

    public static /* synthetic */ void H(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "annotations";
        } else if (i10 == 2) {
            objArr[0] = Constants.NAME;
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i10 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i10 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public final void K0(@Nullable p174kotlin.reflect.jvm.internal.impl.storage.j<p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> jVar, @NotNull Function0<p174kotlin.reflect.jvm.internal.impl.storage.j<p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>>> function0) {
        if (function0 == null) {
            H(5);
            throw null;
        }
        this.f744h = function0;
        if (jVar == null) {
            jVar = function0.invoke();
        }
        this.f743g = jVar;
    }

    @Override // p394yd.g0
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> X() {
        p174kotlin.reflect.jvm.internal.impl.storage.j<p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> jVar = this.f743g;
        if (jVar != null) {
            return jVar.invoke();
        }
        return null;
    }

    @Override // p394yd.g0
    public final boolean j0() {
        return this.f742f;
    }
}
