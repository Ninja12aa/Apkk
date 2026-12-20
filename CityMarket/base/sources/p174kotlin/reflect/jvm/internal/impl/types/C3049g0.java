package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3366d;
import p394yd.Y;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3049g0 extends r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<p0> f32802c;

    /* JADX WARN: Multi-variable type inference failed */
    public C3049g0(List<? extends p0> list) {
        this.f32802c = list;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.r0
    public final w0 h(p0 key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f32802c.contains(key)) {
            return null;
        }
        InterfaceC3366d interfaceC3366dQ = key.q();
        Intrinsics.d(interfaceC3366dQ, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
        return D0.l((Y) interfaceC3366dQ);
    }
}
