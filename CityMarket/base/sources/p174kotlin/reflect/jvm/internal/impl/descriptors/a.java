package p174kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p394yd.InterfaceC3370h;
import p394yd.InterfaceC3373k;
import p394yd.P;
import p394yd.V;
import p394yd.Y;
import p394yd.f0;

/* JADX INFO: compiled from: CallableDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a extends InterfaceC3370h, InterfaceC3373k, V<a> {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallableDescriptor.java */
    public interface InterfaceC0393a<V> {
    }

    boolean G();

    @Override // p394yd.InterfaceC3369g, p394yd.InterfaceC3366d
    @NotNull
    a a();

    @Nullable
    P f0();

    @Nullable
    p174kotlin.reflect.jvm.internal.impl.types.P getReturnType();

    @NotNull
    List<Y> getTypeParameters();

    @NotNull
    List<f0> h();

    @Nullable
    <V> V i0(InterfaceC0393a<V> interfaceC0393a);

    @Nullable
    P l0();

    @NotNull
    Collection<? extends a> q();

    @NotNull
    List<P> r0();
}
