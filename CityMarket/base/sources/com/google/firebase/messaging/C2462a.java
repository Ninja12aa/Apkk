package com.google.firebase.messaging;

import com.google.firebase.messaging.reporting.MessagingClientEvent;

/* JADX INFO: renamed from: com.google.firebase.messaging.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2462a implements H7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2462a f22300a = new C2462a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    public static final class C0275a implements G7.d<MessagingClientEvent> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0275a f22301a = new C0275a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f22302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G7.c f22303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final G7.c f22304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final G7.c f22305e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final G7.c f22306f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final G7.c f22307g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final G7.c f22308h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final G7.c f22309i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final G7.c f22310j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final G7.c f22311k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final G7.c f22312l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final G7.c f22313m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final G7.c f22314n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final G7.c f22315o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final G7.c f22316p;

        static {
            G7.c.b bVar = new G7.c.b("projectNumber");
            com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a();
            aVar.f22133a = 1;
            f22302b = E.z.i(aVar, bVar);
            G7.c.b bVar2 = new G7.c.b("messageId");
            com.google.firebase.encoders.proto.a aVar2 = new com.google.firebase.encoders.proto.a();
            aVar2.f22133a = 2;
            f22303c = E.z.i(aVar2, bVar2);
            G7.c.b bVar3 = new G7.c.b("instanceId");
            com.google.firebase.encoders.proto.a aVar3 = new com.google.firebase.encoders.proto.a();
            aVar3.f22133a = 3;
            f22304d = E.z.i(aVar3, bVar3);
            G7.c.b bVar4 = new G7.c.b("messageType");
            com.google.firebase.encoders.proto.a aVar4 = new com.google.firebase.encoders.proto.a();
            aVar4.f22133a = 4;
            f22305e = E.z.i(aVar4, bVar4);
            G7.c.b bVar5 = new G7.c.b("sdkPlatform");
            com.google.firebase.encoders.proto.a aVar5 = new com.google.firebase.encoders.proto.a();
            aVar5.f22133a = 5;
            f22306f = E.z.i(aVar5, bVar5);
            G7.c.b bVar6 = new G7.c.b("packageName");
            com.google.firebase.encoders.proto.a aVar6 = new com.google.firebase.encoders.proto.a();
            aVar6.f22133a = 6;
            f22307g = E.z.i(aVar6, bVar6);
            G7.c.b bVar7 = new G7.c.b("collapseKey");
            com.google.firebase.encoders.proto.a aVar7 = new com.google.firebase.encoders.proto.a();
            aVar7.f22133a = 7;
            f22308h = E.z.i(aVar7, bVar7);
            G7.c.b bVar8 = new G7.c.b("priority");
            com.google.firebase.encoders.proto.a aVar8 = new com.google.firebase.encoders.proto.a();
            aVar8.f22133a = 8;
            f22309i = E.z.i(aVar8, bVar8);
            G7.c.b bVar9 = new G7.c.b("ttl");
            com.google.firebase.encoders.proto.a aVar9 = new com.google.firebase.encoders.proto.a();
            aVar9.f22133a = 9;
            f22310j = E.z.i(aVar9, bVar9);
            G7.c.b bVar10 = new G7.c.b("topic");
            com.google.firebase.encoders.proto.a aVar10 = new com.google.firebase.encoders.proto.a();
            aVar10.f22133a = 10;
            f22311k = E.z.i(aVar10, bVar10);
            G7.c.b bVar11 = new G7.c.b("bulkId");
            com.google.firebase.encoders.proto.a aVar11 = new com.google.firebase.encoders.proto.a();
            aVar11.f22133a = 11;
            f22312l = E.z.i(aVar11, bVar11);
            G7.c.b bVar12 = new G7.c.b("event");
            com.google.firebase.encoders.proto.a aVar12 = new com.google.firebase.encoders.proto.a();
            aVar12.f22133a = 12;
            f22313m = E.z.i(aVar12, bVar12);
            G7.c.b bVar13 = new G7.c.b("analyticsLabel");
            com.google.firebase.encoders.proto.a aVar13 = new com.google.firebase.encoders.proto.a();
            aVar13.f22133a = 13;
            f22314n = E.z.i(aVar13, bVar13);
            G7.c.b bVar14 = new G7.c.b("campaignId");
            com.google.firebase.encoders.proto.a aVar14 = new com.google.firebase.encoders.proto.a();
            aVar14.f22133a = 14;
            f22315o = E.z.i(aVar14, bVar14);
            G7.c.b bVar15 = new G7.c.b("composerLabel");
            com.google.firebase.encoders.proto.a aVar15 = new com.google.firebase.encoders.proto.a();
            aVar15.f22133a = 15;
            f22316p = E.z.i(aVar15, bVar15);
        }

        private C0275a() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            MessagingClientEvent messagingClientEvent = (MessagingClientEvent) obj;
            G7.e eVar2 = eVar;
            eVar2.add(f22302b, messagingClientEvent.f22365a);
            eVar2.add(f22303c, messagingClientEvent.f22366b);
            eVar2.add(f22304d, messagingClientEvent.f22367c);
            eVar2.add(f22305e, messagingClientEvent.f22368d);
            eVar2.add(f22306f, messagingClientEvent.f22369e);
            eVar2.add(f22307g, messagingClientEvent.f22370f);
            eVar2.add(f22308h, messagingClientEvent.f22371g);
            eVar2.add(f22309i, messagingClientEvent.f22372h);
            eVar2.add(f22310j, messagingClientEvent.f22373i);
            eVar2.add(f22311k, messagingClientEvent.f22374j);
            eVar2.add(f22312l, messagingClientEvent.f22375k);
            eVar2.add(f22313m, messagingClientEvent.f22376l);
            eVar2.add(f22314n, messagingClientEvent.f22377m);
            eVar2.add(f22315o, messagingClientEvent.f22378n);
            eVar2.add(f22316p, messagingClientEvent.f22379o);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$b */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    public static final class b implements G7.d<U7.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f22317a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f22318b;

        static {
            G7.c.b bVar = new G7.c.b("messagingClientEvent");
            com.google.firebase.encoders.proto.a aVar = new com.google.firebase.encoders.proto.a();
            aVar.f22133a = 1;
            f22318b = E.z.i(aVar, bVar);
        }

        private b() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f22318b, ((U7.a) obj).f8332a);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$c */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    public static final class c implements G7.d<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f22319a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G7.c f22320b = G7.c.c("messagingClientEventExtension");

        private c() {
        }

        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            eVar.add(f22320b, ((u) obj).a());
        }
    }

    private C2462a() {
    }

    @Override // H7.a
    public final void configure(H7.b<?> bVar) {
        bVar.registerEncoder(u.class, c.f22319a);
        bVar.registerEncoder(U7.a.class, b.f22317a);
        bVar.registerEncoder(MessagingClientEvent.class, C0275a.f22301a);
    }
}
