package p174kotlin.reflect.jvm.internal.impl.renderer;

import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p251pd.b;

/* JADX INFO: compiled from: Delegates.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class x extends b<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f32564b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Object obj, y yVar) {
        super(obj);
        this.f32564b = yVar;
    }

    @Override // p251pd.b
    public final void b(j property) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.f32564b.f32590a) {
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
    }
}
