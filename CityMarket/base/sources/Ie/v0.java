package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LIe/v0;", "LEe/b;", "", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v0 implements Ee.b<Unit> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final v0 f3360b = new v0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T<Unit> f3361a = new T<>("kotlin.Unit", Unit.f31176a);

    private v0() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return this.f3361a.a();
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        this.f3361a.b(decoder);
        return Unit.f31176a;
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        Unit value = (Unit) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f3361a.d(encoder, value);
    }
}
