package Ie;

import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"LIe/B;", "LIe/z;", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B implements InterfaceC0682z<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ee.b<Object> f3249a;

    public B(Ee.b<Object> bVar) {
        this.f3249a = bVar;
    }

    @Override // Ee.h, Ee.a
    public final Ge.f a() {
        throw new IllegalStateException("unsupported");
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        throw new IllegalStateException("unsupported");
    }

    @Override // Ie.InterfaceC0682z
    public final Ee.b<?>[] c() {
        return new Ee.b[]{this.f3249a};
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        throw new IllegalStateException("unsupported");
    }
}
