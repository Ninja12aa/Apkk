package Je;

import Ie.a0;
import Ie.b0;
import Ie.r0;
import kotlin.ULong;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LJe/u;", "LEe/b;", "LJe/t;", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u implements Ee.b<t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final u f4096a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a0 f4097b;

    static {
        Ge.e.i kind = Ge.e.i.f2486a;
        Intrinsics.checkNotNullParameter("kotlinx.serialization.json.JsonLiteral", "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (StringsKt.G("kotlinx.serialization.json.JsonLiteral")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        p013ad.d dVar = b0.f3298a;
        Intrinsics.checkNotNullParameter("kotlinx.serialization.json.JsonLiteral", "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter("kotlinx.serialization.json.JsonLiteral", "serialName");
        Object it = ((p013ad.g) b0.f3298a.values()).iterator();
        while (((p013ad.d.C0150d) it).hasNext()) {
            Ee.b bVar = (Ee.b) ((ad.d.f) it).next();
            if ("kotlinx.serialization.json.JsonLiteral".equals(bVar.a().getF2487a())) {
                throw new IllegalArgumentException(p174kotlin.text.h.b("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exists " + J.f31221a.b(bVar.getClass()).q() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
        f4097b = new a0("kotlinx.serialization.json.JsonLiteral", kind);
    }

    private u() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f4097b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        h hVarN = o.b(decoder).n();
        if (hVarN instanceof t) {
            return (t) hVarN;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected JSON element, expected JsonLiteral, had ");
        throw Ke.s.e(-1, androidx.camera.camera2.pipe.internal.j.p(J.f31221a, hVarN.getClass(), sb2), hVarN.toString());
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        Boolean bool;
        t value = (t) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        o.a(encoder);
        boolean z10 = value.f4093a;
        String str = value.f4095c;
        if (z10) {
            encoder.C(str);
            return;
        }
        Ge.f fVar = value.f4094b;
        if (fVar != null) {
            encoder.A(fVar).C(str);
            return;
        }
        Long lW = StringsKt.W(str);
        if (lW != null) {
            encoder.z(lW.longValue());
            return;
        }
        ULong uLongE = p174kotlin.text.t.e(str);
        if (uLongE != null) {
            Intrinsics.checkNotNullParameter(ULong.f10373b, "<this>");
            r0.f3343a.getClass();
            encoder.A(r0.f3344b).z(uLongE.f10374a);
            return;
        }
        Double dE = p174kotlin.text.m.e(str);
        if (dE != null) {
            encoder.g(dE.doubleValue());
            return;
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else {
            bool = str.equals("false") ? Boolean.FALSE : null;
        }
        if (bool != null) {
            encoder.j(bool.booleanValue());
        } else {
            encoder.C(str);
        }
    }
}
