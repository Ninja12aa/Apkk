package p394yd;

import Zd.l;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.descriptors.b;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.z0;

/* JADX INFO: renamed from: yd.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC3364b extends InterfaceC3365c, InterfaceC3367e {
    boolean D();

    @NotNull
    l E0();

    @NotNull
    List<P> H0();

    boolean I0();

    @NotNull
    Collection<InterfaceC3364b> J();

    @NotNull
    P J0();

    @Nullable
    b R();

    @NotNull
    l S();

    @Nullable
    InterfaceC3364b V();

    @Override // p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    InterfaceC3364b a();

    @NotNull
    l b0(@NotNull z0 z0Var);

    @NotNull
    ClassKind f();

    @NotNull
    AbstractC3377o getVisibility();

    boolean isInline();

    @NotNull
    Modality l();

    @NotNull
    Collection<b> m();

    boolean n();

    @NotNull
    Y u();

    @NotNull
    List<Y> v();

    @NotNull
    l y0();

    boolean z();

    @Nullable
    d0<Y> z0();
}
