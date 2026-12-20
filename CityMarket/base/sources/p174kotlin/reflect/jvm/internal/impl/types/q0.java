package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.Map;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q0 extends r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<p0, w0> f32828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f32829d;

    /* JADX WARN: Multi-variable type inference failed */
    public q0(Map<p0, ? extends w0> map, boolean z10) {
        this.f32828c = map;
        this.f32829d = z10;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final boolean a() {
        return this.f32829d;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final boolean f() {
        return this.f32828c.isEmpty();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.r0
    public final w0 h(p0 key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f32828c.get(key);
    }
}
