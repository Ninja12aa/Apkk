package Je;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.SynchronizedLazyImpl;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LJe/n;", "LGe/f;", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n implements Ge.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SynchronizedLazyImpl f4092a;

    public n(Function0<? extends Ge.f> function0) {
        this.f4092a = kotlin.m.b(function0);
    }

    public final Ge.f a() {
        return (Ge.f) this.f4092a.getValue();
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: f */
    public final Ge.k getF2488b() {
        return a().getF2488b();
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: g */
    public final String getF3296a() {
        return a().getF3296a();
    }

    @Override // Ge.f
    public final int i(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return a().i(name);
    }

    @Override // Ge.f
    /* JADX INFO: renamed from: j */
    public final int getF2489c() {
        return a().getF2489c();
    }

    @Override // Ge.f
    public final String k(int i10) {
        return a().k(i10);
    }

    @Override // Ge.f
    public final List<Annotation> l(int i10) {
        return a().l(i10);
    }

    @Override // Ge.f
    public final Ge.f m(int i10) {
        return a().m(i10);
    }

    @Override // Ge.f
    public final boolean n(int i10) {
        return a().n(i10);
    }
}
