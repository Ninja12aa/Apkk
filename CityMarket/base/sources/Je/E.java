package Je;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LJe/E;", "LEe/b;", "LJe/D;", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E implements Ee.b<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final E f4041a = new E();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Ge.g f4042b = Ge.j.a("kotlinx.serialization.json.JsonPrimitive", Ge.e.i.f2486a, new Ge.f[0], new A3.a(4));

    private E() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f4042b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        h hVarN = o.b(decoder).n();
        if (hVarN instanceof D) {
            return (D) hVarN;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected JSON element, expected JsonPrimitive, had ");
        throw Ke.s.e(-1, androidx.camera.camera2.pipe.internal.j.p(J.f31221a, hVarN.getClass(), sb2), hVarN.toString());
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        D value = (D) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        o.a(encoder);
        if (value instanceof x) {
            encoder.k(y.f4099a, x.INSTANCE);
        } else {
            encoder.k(u.f4096a, (t) value);
        }
    }
}
