package p174kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.z0;
import p394yd.AbstractC3377o;
import p394yd.InterfaceC3364b;
import p394yd.f0;
import p409zd.g;

/* JADX INFO: compiled from: FunctionDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface e extends CallableMemberDescriptor {

    /* JADX INFO: compiled from: FunctionDescriptor.java */
    public interface a<D extends e> {
        @NotNull
        a a(@NotNull EmptyList emptyList);

        @Nullable
        D b();

        @NotNull
        a<D> c(@NotNull List<f0> list);

        @NotNull
        a d(@Nullable b bVar);

        @NotNull
        a e(@NotNull InterfaceC3364b interfaceC3364b);

        @NotNull
        a<D> f(@NotNull g gVar);

        @NotNull
        a<D> g(@NotNull Modality modality);

        @NotNull
        a<D> h();

        @NotNull
        a<D> i(@NotNull P p10);

        @NotNull
        a<D> j(@Nullable p394yd.P p10);

        @NotNull
        a<D> k(@NotNull AbstractC3377o abstractC3377o);

        @NotNull
        a<D> l();

        @NotNull
        a m();

        @NotNull
        a<D> n(@NotNull z0 z0Var);

        @NotNull
        a<D> o();

        @NotNull
        a<D> p(@NotNull CallableMemberDescriptor.Kind kind);

        @NotNull
        a q(@NotNull JavaMethodDescriptor.b bVar);

        @NotNull
        a<D> r(@NotNull f fVar);

        @NotNull
        a<D> s();
    }

    boolean C0();

    @NotNull
    a<? extends e> D0();

    boolean P();

    @Override // p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, p174kotlin.reflect.jvm.internal.impl.descriptors.a, p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    e a();

    @Nullable
    e b(@NotNull TypeSubstitutor typeSubstitutor);

    @Nullable
    e e0();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();

    boolean w0();
}
