package com.google.firebase.crashlytics.internal.settings;

/* JADX INFO: compiled from: Settings.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f22066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f22067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f22069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f22070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f22072g;

    /* JADX INFO: compiled from: Settings.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f22073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f22074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f22075c;

        public a(boolean z10, boolean z11, boolean z12) {
            this.f22073a = z10;
            this.f22074b = z11;
            this.f22075c = z12;
        }
    }

    /* JADX INFO: compiled from: Settings.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f22076a;

        public b(boolean z10) {
            this.f22076a = z10;
        }
    }

    /* JADX INFO: compiled from: Settings.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f22078b;

        public c(int i10, int i11) {
            this.f22077a = i10;
            this.f22078b = i11;
        }
    }

    public d(long j10, c cVar, a aVar, int i10, int i11, double d10, double d11, int i12) {
        this(j10, cVar, aVar, i10, i11, d10, d11, i12, new b(false));
    }

    public d(long j10, c cVar, a aVar, int i10, int i11, double d10, double d11, int i12, b bVar) {
        this.f22068c = j10;
        this.f22066a = cVar;
        this.f22067b = aVar;
        this.f22069d = d10;
        this.f22070e = d11;
        this.f22071f = i12;
        this.f22072g = bVar;
    }
}
