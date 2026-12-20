package p394yd;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p125he.k;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.p0;

/* JADX INFO: compiled from: TypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface Y extends InterfaceC3366d, k {
    boolean F();

    @Override // p394yd.InterfaceC3366d
    @NotNull
    Y a();

    @NotNull
    List<P> getUpperBounds();

    @NotNull
    n h0();

    int i();

    @Override // p394yd.InterfaceC3366d
    @NotNull
    p0 k();

    @NotNull
    Variance o();

    boolean o0();
}
