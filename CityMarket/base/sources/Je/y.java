package Je;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LJe/y;", "LEe/b;", "LJe/x;", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y implements Ee.b<x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final y f4099a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Ge.g f4100b = Ge.j.a("kotlinx.serialization.json.JsonNull", Ge.k.b.f2503a, new Ge.f[0], new A3.a(4));

    private y() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f4100b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        o.b(decoder);
        if (decoder.v()) {
            throw new Ke.o("Expected 'null' literal");
        }
        return x.INSTANCE;
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        x value = (x) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        o.a(encoder);
        encoder.d();
    }
}
