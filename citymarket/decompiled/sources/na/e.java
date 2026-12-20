package na;

import android.content.Context;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private int f31778a;

    /* renamed from: b, reason: collision with root package name */
    private String f31779b;

    /* renamed from: c, reason: collision with root package name */
    private String f31780c;

    /* renamed from: d, reason: collision with root package name */
    private Context f31781d;

    /* renamed from: e, reason: collision with root package name */
    private qa.a f31782e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f31783f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f31784g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f31785h;

    /* renamed from: i, reason: collision with root package name */
    private na.a f31786i;

    public static class b {

        /* renamed from: b, reason: collision with root package name */
        private String f31788b;

        /* renamed from: c, reason: collision with root package name */
        private String f31789c;

        /* renamed from: e, reason: collision with root package name */
        private boolean f31791e;

        /* renamed from: g, reason: collision with root package name */
        private qa.a f31793g;

        /* renamed from: h, reason: collision with root package name */
        private Context f31794h;

        /* renamed from: a, reason: collision with root package name */
        private int f31787a = -1;

        /* renamed from: d, reason: collision with root package name */
        private boolean f31790d = false;

        /* renamed from: f, reason: collision with root package name */
        private boolean f31792f = false;

        /* renamed from: i, reason: collision with root package name */
        private na.a f31795i = na.a.LIVE;

        public b(Context context) {
            this.f31794h = context;
        }

        public e j() {
            return new e(this);
        }
    }

    private e(b bVar) {
        this.f31778a = -1;
        this.f31784g = false;
        this.f31785h = false;
        this.f31778a = bVar.f31787a;
        this.f31779b = bVar.f31788b;
        this.f31780c = bVar.f31789c;
        this.f31784g = bVar.f31790d;
        this.f31785h = bVar.f31792f;
        this.f31781d = bVar.f31794h;
        this.f31782e = bVar.f31793g;
        this.f31783f = bVar.f31791e;
        this.f31786i = bVar.f31795i;
    }

    public String a() {
        return this.f31779b;
    }

    public Context b() {
        return this.f31781d;
    }

    public na.a c() {
        return this.f31786i;
    }

    public qa.a d() {
        return this.f31782e;
    }

    public int e() {
        return this.f31778a;
    }

    public String f() {
        return this.f31780c;
    }

    public boolean g() {
        return this.f31785h;
    }

    public boolean h() {
        return this.f31784g;
    }

    public boolean i() {
        return this.f31783f;
    }
}
