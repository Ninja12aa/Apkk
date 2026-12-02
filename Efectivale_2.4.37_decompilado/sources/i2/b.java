package i2;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.b;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    static final b f11984a = new b();

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11985b;

    static {
        b.C0120b a7 = com.google.firebase.encoders.b.a("messagingClientEvent");
        n nVar = new n();
        nVar.a(1);
        f11985b = a7.b(nVar.b()).a();
    }

    private b() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        ((ObjectEncoderContext) obj2).f(f11985b, ((g4.b) obj).a());
    }
}
