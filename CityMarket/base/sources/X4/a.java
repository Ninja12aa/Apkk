package X4;

import E.z;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements H7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9334a = new a();

    /* JADX INFO: renamed from: X4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    public static final class C0126a implements G7.d<p005a5.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0126a f9335a = new C0126a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f9336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f9337c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f9338d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f9339e;

        static {
            G7.c.b bVar = new G7.c.b("window");
            com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a();
            aVar.f22133a = 1;
            f9336b = z.i(aVar, bVar);
            G7.c.b bVar2 = new G7.c.b("logSourceMetrics");
            com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a();
            aVar2.f22133a = 2;
            f9337c = z.i(aVar2, bVar2);
            G7.c.b bVar3 = new G7.c.b("globalMetrics");
            com.google.firebase.encoders.proto.a aVar3 = new com.google.firebase.encoders.proto.a();
            aVar3.f22133a = 3;
            f9338d = z.i(aVar3, bVar3);
            G7.c.b bVar4 = new G7.c.b("appNamespace");
            com.google.firebase.encoders.proto.a aVar4 = new com.google.firebase.encoders.proto.a();
            aVar4.f22133a = 4;
            f9339e = z.i(aVar4, bVar4);
        }

        private C0126a() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            p005a5.a aVar = (p005a5.a) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f9336b, aVar.f10511a);
            eVar2.add(f9337c, aVar.f10512b);
            eVar2.add(f9338d, aVar.f10513c);
            eVar2.add(f9339e, aVar.f10514d);
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    public static final class b implements G7.d<p005a5.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9340a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f9341b;

        static {
            G7.c.b bVar = new G7.c.b("storageMetrics");
            com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a();
            aVar.f22133a = 1;
            f9341b = z.i(aVar, bVar);
        }

        private b() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f9341b, ((p005a5.b) obj).f10520a);
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    public static final class c implements G7.d<LogEventDropped> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f9342a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f9343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f9344c;

        static {
            G7.c.b bVar = new G7.c.b("eventsDroppedCount");
            com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a();
            aVar.f22133a = 1;
            f9343b = z.i(aVar, bVar);
            G7.c.b bVar2 = new G7.c.b(Constants.REASON);
            com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a();
            aVar2.f22133a = 3;
            f9344c = z.i(aVar2, bVar2);
        }

        private c() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            LogEventDropped logEventDropped = (LogEventDropped) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f9343b, logEventDropped.f17086a);
            eVar2.add(f9344c, logEventDropped.f17087b);
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    public static final class d implements G7.d<p005a5.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f9345a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f9346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f9347c;

        static {
            G7.c.b bVar = new G7.c.b("logSource");
            com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a();
            aVar.f22133a = 1;
            f9346b = z.i(aVar, bVar);
            G7.c.b bVar2 = new G7.c.b("logEventDropped");
            com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a();
            aVar2.f22133a = 2;
            f9347c = z.i(aVar2, bVar2);
        }

        private d() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            p005a5.c cVar = (p005a5.c) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f9346b, cVar.f10523a);
            eVar2.add(f9347c, cVar.f10524b);
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    public static final class e implements G7.d<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f9348a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f9349b = G7.c.c("clientMetrics");

        private e() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f9349b, ((k) obj).a());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    public static final class f implements G7.d<p005a5.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f9350a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f9351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f9352c;

        static {
            G7.c.b bVar = new G7.c.b("currentCacheSizeBytes");
            com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a();
            aVar.f22133a = 1;
            f9351b = z.i(aVar, bVar);
            G7.c.b bVar2 = new G7.c.b("maxCacheSizeBytes");
            com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a();
            aVar2.f22133a = 2;
            f9352c = z.i(aVar2, bVar2);
        }

        private f() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            p005a5.d dVar = (p005a5.d) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f9351b, dVar.f10528a);
            eVar2.add(f9352c, dVar.f10529b);
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    public static final class g implements G7.d<p005a5.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f9353a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f9354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f9355c;

        static {
            G7.c.b bVar = new G7.c.b("startMs");
            com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a();
            aVar.f22133a = 1;
            f9354b = z.i(aVar, bVar);
            G7.c.b bVar2 = new G7.c.b("endMs");
            com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a();
            aVar2.f22133a = 2;
            f9355c = z.i(aVar2, bVar2);
        }

        private g() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            p005a5.e eVar2 = (p005a5.e) obj;
            G7.e eVar3 = eVar;
            eVar3.add(f9354b, eVar2.f10533a);
            eVar3.add(f9355c, eVar2.f10534b);
        }
    }

    private a() {
    }

    @Override // H7.a
    public final void configure(H7.b<?> bVar) {
        bVar.registerEncoder(k.class, e.f9348a);
        bVar.registerEncoder(p005a5.a.class, C0126a.f9335a);
        bVar.registerEncoder(p005a5.e.class, g.f9353a);
        bVar.registerEncoder(p005a5.c.class, d.f9345a);
        bVar.registerEncoder(LogEventDropped.class, c.f9342a);
        bVar.registerEncoder(p005a5.b.class, b.f9340a);
        bVar.registerEncoder(p005a5.d.class, f.f9350a);
    }
}
