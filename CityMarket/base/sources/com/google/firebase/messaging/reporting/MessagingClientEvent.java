package com.google.firebase.messaging.reporting;

import J7.b;

/* JADX INFO: loaded from: classes.dex */
public final class MessagingClientEvent {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f22364p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MessageType f22368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SDKPlatform f22369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f22370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f22371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f22373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f22374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f22375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Event f22376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f22377m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f22378n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f22379o;

    public enum Event implements b {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);

        private final int number_;

        Event(int i10) {
            this.number_ = i10;
        }

        @Override // J7.b
        public int getNumber() {
            return this.number_;
        }
    }

    public enum MessageType implements b {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int number_;

        MessageType(int i10) {
            this.number_ = i10;
        }

        @Override // J7.b
        public int getNumber() {
            return this.number_;
        }
    }

    public enum SDKPlatform implements b {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int number_;

        SDKPlatform(int i10) {
            this.number_ = i10;
        }

        @Override // J7.b
        public int getNumber() {
            return this.number_;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f22380a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f22381b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f22382c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public MessageType f22383d = MessageType.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public SDKPlatform f22384e = SDKPlatform.UNKNOWN_OS;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f22385f = "";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f22386g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f22387h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f22388i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f22389j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Event f22390k = Event.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f22391l = "";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f22392m = "";

        public final MessagingClientEvent a() {
            return new MessagingClientEvent(this.f22380a, this.f22381b, this.f22382c, this.f22383d, this.f22384e, this.f22385f, this.f22386g, this.f22387h, this.f22388i, this.f22389j, 0L, this.f22390k, this.f22391l, 0L, this.f22392m);
        }
    }

    static {
        new a().a();
    }

    public MessagingClientEvent(long j10, String str, String str2, MessageType messageType, SDKPlatform sDKPlatform, String str3, String str4, int i10, int i11, String str5, long j11, Event event, String str6, long j12, String str7) {
        this.f22365a = j10;
        this.f22366b = str;
        this.f22367c = str2;
        this.f22368d = messageType;
        this.f22369e = sDKPlatform;
        this.f22370f = str3;
        this.f22371g = str4;
        this.f22372h = i10;
        this.f22373i = i11;
        this.f22374j = str5;
        this.f22375k = j11;
        this.f22376l = event;
        this.f22377m = str6;
        this.f22378n = j12;
        this.f22379o = str7;
    }
}
