package Je;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LJe/m;", "LEe/b;", "LJe/h;", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m implements Ee.b<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final m f4090a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Ge.g f4091b = Ge.j.a("kotlinx.serialization.json.JsonElement", Ge.d.a.f2477a, new Ge.f[0], new G.r(1));

    private m() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f4091b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return o.b(decoder).n();
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        h value = (h) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        o.a(encoder);
        if (value instanceof D) {
            encoder.k(E.f4041a, value);
        } else if (value instanceof A) {
            encoder.k(C.f4036a, value);
        } else {
            if (!(value instanceof C0875b)) {
                throw new NoWhenBranchMatchedException();
            }
            encoder.k(C0876c.f4048a, value);
        }
    }
}
