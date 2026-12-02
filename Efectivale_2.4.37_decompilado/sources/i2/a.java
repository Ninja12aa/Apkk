package i2;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.b;
import com.onesignal.OSInAppMessage;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    static final a f11968a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11969b;

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11970c;

    /* renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11971d;

    /* renamed from: e, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11972e;

    /* renamed from: f, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11973f;

    /* renamed from: g, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11974g;

    /* renamed from: h, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11975h;

    /* renamed from: i, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11976i;

    /* renamed from: j, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11977j;

    /* renamed from: k, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11978k;

    /* renamed from: l, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11979l;

    /* renamed from: m, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11980m;

    /* renamed from: n, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11981n;

    /* renamed from: o, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11982o;

    /* renamed from: p, reason: collision with root package name */
    private static final com.google.firebase.encoders.b f11983p;

    static {
        b.C0120b a7 = com.google.firebase.encoders.b.a("projectNumber");
        n nVar = new n();
        nVar.a(1);
        f11969b = a7.b(nVar.b()).a();
        b.C0120b a8 = com.google.firebase.encoders.b.a(OSInAppMessage.IAM_ID);
        n nVar2 = new n();
        nVar2.a(2);
        f11970c = a8.b(nVar2.b()).a();
        b.C0120b a9 = com.google.firebase.encoders.b.a("instanceId");
        n nVar3 = new n();
        nVar3.a(3);
        f11971d = a9.b(nVar3.b()).a();
        b.C0120b a10 = com.google.firebase.encoders.b.a("messageType");
        n nVar4 = new n();
        nVar4.a(4);
        f11972e = a10.b(nVar4.b()).a();
        b.C0120b a11 = com.google.firebase.encoders.b.a("sdkPlatform");
        n nVar5 = new n();
        nVar5.a(5);
        f11973f = a11.b(nVar5.b()).a();
        b.C0120b a12 = com.google.firebase.encoders.b.a("packageName");
        n nVar6 = new n();
        nVar6.a(6);
        f11974g = a12.b(nVar6.b()).a();
        b.C0120b a13 = com.google.firebase.encoders.b.a("collapseKey");
        n nVar7 = new n();
        nVar7.a(7);
        f11975h = a13.b(nVar7.b()).a();
        b.C0120b a14 = com.google.firebase.encoders.b.a("priority");
        n nVar8 = new n();
        nVar8.a(8);
        f11976i = a14.b(nVar8.b()).a();
        b.C0120b a15 = com.google.firebase.encoders.b.a("ttl");
        n nVar9 = new n();
        nVar9.a(9);
        f11977j = a15.b(nVar9.b()).a();
        b.C0120b a16 = com.google.firebase.encoders.b.a("topic");
        n nVar10 = new n();
        nVar10.a(10);
        f11978k = a16.b(nVar10.b()).a();
        b.C0120b a17 = com.google.firebase.encoders.b.a("bulkId");
        n nVar11 = new n();
        nVar11.a(11);
        f11979l = a17.b(nVar11.b()).a();
        b.C0120b a18 = com.google.firebase.encoders.b.a("event");
        n nVar12 = new n();
        nVar12.a(12);
        f11980m = a18.b(nVar12.b()).a();
        b.C0120b a19 = com.google.firebase.encoders.b.a("analyticsLabel");
        n nVar13 = new n();
        nVar13.a(13);
        f11981n = a19.b(nVar13.b()).a();
        b.C0120b a20 = com.google.firebase.encoders.b.a("campaignId");
        n nVar14 = new n();
        nVar14.a(14);
        f11982o = a20.b(nVar14.b()).a();
        b.C0120b a21 = com.google.firebase.encoders.b.a("composerLabel");
        n nVar15 = new n();
        nVar15.a(15);
        f11983p = a21.b(nVar15.b()).a();
    }

    private a() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        g4.a aVar = (g4.a) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.b(f11969b, aVar.l());
        objectEncoderContext.f(f11970c, aVar.h());
        objectEncoderContext.f(f11971d, aVar.g());
        objectEncoderContext.f(f11972e, aVar.i());
        objectEncoderContext.f(f11973f, aVar.m());
        objectEncoderContext.f(f11974g, aVar.j());
        objectEncoderContext.f(f11975h, aVar.d());
        objectEncoderContext.c(f11976i, aVar.k());
        objectEncoderContext.c(f11977j, aVar.o());
        objectEncoderContext.f(f11978k, aVar.n());
        objectEncoderContext.b(f11979l, aVar.b());
        objectEncoderContext.f(f11980m, aVar.f());
        objectEncoderContext.f(f11981n, aVar.a());
        objectEncoderContext.b(f11982o, aVar.c());
        objectEncoderContext.f(f11983p, aVar.e());
    }
}
