package i2;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.b;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class b implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    static final b f11981a = new b();

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11982b;

    static {
        b.C0120b a7 = com.google.firebase.encoders.b.a("messagingClientEvent");
        n nVar = new n();
        nVar.a(1);
        f11982b = a7.b(nVar.b()).a();
    }

    private b() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        ((ObjectEncoderContext) obj2).f(f11982b, ((g4.b) obj).a());
    }
}
