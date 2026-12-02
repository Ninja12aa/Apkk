package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class j extends CrashlyticsReport.e.c {

    /* renamed from: a, reason: collision with root package name */
    private final int f10761a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10762b;

    /* renamed from: c, reason: collision with root package name */
    private final int f10763c;

    /* renamed from: d, reason: collision with root package name */
    private final long f10764d;

    /* renamed from: e, reason: collision with root package name */
    private final long f10765e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f10766f;

    /* renamed from: g, reason: collision with root package name */
    private final int f10767g;

    /* renamed from: h, reason: collision with root package name */
    private final String f10768h;

    /* renamed from: i, reason: collision with root package name */
    private final String f10769i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.e.c.a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f10770a;

        /* renamed from: b, reason: collision with root package name */
        private String f10771b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f10772c;

        /* renamed from: d, reason: collision with root package name */
        private Long f10773d;

        /* renamed from: e, reason: collision with root package name */
        private Long f10774e;

        /* renamed from: f, reason: collision with root package name */
        private Boolean f10775f;

        /* renamed from: g, reason: collision with root package name */
        private Integer f10776g;

        /* renamed from: h, reason: collision with root package name */
        private String f10777h;

        /* renamed from: i, reason: collision with root package name */
        private String f10778i;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c.a
        public CrashlyticsReport.e.c a() {
            String str = "";
            if (this.f10770a == null) {
                str = " arch";
            }
            if (this.f10771b == null) {
                str = str + " model";
            }
            if (this.f10772c == null) {
                str = str + " cores";
            }
            if (this.f10773d == null) {
                str = str + " ram";
            }
            if (this.f10774e == null) {
                str = str + " diskSpace";
            }
            if (this.f10775f == null) {
                str = str + " simulator";
            }
            if (this.f10776g == null) {
                str = str + " state";
            }
            if (this.f10777h == null) {
                str = str + " manufacturer";
            }
            if (this.f10778i == null) {
                str = str + " modelClass";
            }
            if (str.isEmpty()) {
                return new j(this.f10770a.intValue(), this.f10771b, this.f10772c.intValue(), this.f10773d.longValue(), this.f10774e.longValue(), this.f10775f.booleanValue(), this.f10776g.intValue(), this.f10777h, this.f10778i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c.a
        public CrashlyticsReport.e.c.a b(int i6) {
            this.f10770a = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c.a
        public CrashlyticsReport.e.c.a c(int i6) {
            this.f10772c = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c.a
        public CrashlyticsReport.e.c.a d(long j6) {
            this.f10774e = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c.a
        public CrashlyticsReport.e.c.a e(String str) {
            if (str != null) {
                this.f10777h = str;
                return this;
            }
            throw new NullPointerException("Null manufacturer");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c.a
        public CrashlyticsReport.e.c.a f(String str) {
            if (str != null) {
                this.f10771b = str;
                return this;
            }
            throw new NullPointerException("Null model");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c.a
        public CrashlyticsReport.e.c.a g(String str) {
            if (str != null) {
                this.f10778i = str;
                return this;
            }
            throw new NullPointerException("Null modelClass");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c.a
        public CrashlyticsReport.e.c.a h(long j6) {
            this.f10773d = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c.a
        public CrashlyticsReport.e.c.a i(boolean z6) {
            this.f10775f = Boolean.valueOf(z6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c.a
        public CrashlyticsReport.e.c.a j(int i6) {
            this.f10776g = Integer.valueOf(i6);
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c
    public int b() {
        return this.f10761a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c
    public int c() {
        return this.f10763c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c
    public long d() {
        return this.f10765e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c
    public String e() {
        return this.f10768h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.c) {
            CrashlyticsReport.e.c cVar = (CrashlyticsReport.e.c) obj;
            if (this.f10761a == cVar.b() && this.f10762b.equals(cVar.f()) && this.f10763c == cVar.c() && this.f10764d == cVar.h() && this.f10765e == cVar.d() && this.f10766f == cVar.j() && this.f10767g == cVar.i() && this.f10768h.equals(cVar.e()) && this.f10769i.equals(cVar.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c
    public String f() {
        return this.f10762b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c
    public String g() {
        return this.f10769i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c
    public long h() {
        return this.f10764d;
    }

    public int hashCode() {
        int i6;
        int hashCode = (((((this.f10761a ^ 1000003) * 1000003) ^ this.f10762b.hashCode()) * 1000003) ^ this.f10763c) * 1000003;
        long j6 = this.f10764d;
        int i7 = (hashCode ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f10765e;
        int i8 = (i7 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        if (this.f10766f) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return ((((((i8 ^ i6) * 1000003) ^ this.f10767g) * 1000003) ^ this.f10768h.hashCode()) * 1000003) ^ this.f10769i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c
    public int i() {
        return this.f10767g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.c
    public boolean j() {
        return this.f10766f;
    }

    public String toString() {
        return "Device{arch=" + this.f10761a + ", model=" + this.f10762b + ", cores=" + this.f10763c + ", ram=" + this.f10764d + ", diskSpace=" + this.f10765e + ", simulator=" + this.f10766f + ", state=" + this.f10767g + ", manufacturer=" + this.f10768h + ", modelClass=" + this.f10769i + "}";
    }

    private j(int i6, String str, int i7, long j6, long j7, boolean z6, int i8, String str2, String str3) {
        this.f10761a = i6;
        this.f10762b = str;
        this.f10763c = i7;
        this.f10764d = j6;
        this.f10765e = j7;
        this.f10766f = z6;
        this.f10767g = i8;
        this.f10768h = str2;
        this.f10769i = str3;
    }
}
