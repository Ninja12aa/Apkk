package com.google.android.gms.common.api;

import a2.m;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.i;
import com.google.android.gms.common.api.internal.k0;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Set;
import r1.l;
import r1.s;
import t1.c;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a implements HasApiKey {

    /* renamed from: a, reason: collision with root package name */
    private final Context f7071a;

    /* renamed from: b, reason: collision with root package name */
    private final String f7072b;

    /* renamed from: c, reason: collision with root package name */
    private final Api f7073c;

    /* renamed from: d, reason: collision with root package name */
    private final Api.ApiOptions f7074d;

    /* renamed from: e, reason: collision with root package name */
    private final r1.b f7075e;

    /* renamed from: f, reason: collision with root package name */
    private final Looper f7076f;

    /* renamed from: g, reason: collision with root package name */
    private final int f7077g;

    /* renamed from: h, reason: collision with root package name */
    private final GoogleApiClient f7078h;

    /* renamed from: i, reason: collision with root package name */
    private final StatusExceptionMapper f7079i;

    /* renamed from: j, reason: collision with root package name */
    protected final com.google.android.gms.common.api.internal.b f7080j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0091a {

        /* renamed from: c, reason: collision with root package name */
        public static final C0091a f7081c = new C0092a().a();

        /* renamed from: a, reason: collision with root package name */
        public final StatusExceptionMapper f7082a;

        /* renamed from: b, reason: collision with root package name */
        public final Looper f7083b;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: com.google.android.gms.common.api.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0092a {

            /* renamed from: a, reason: collision with root package name */
            private StatusExceptionMapper f7084a;

            /* renamed from: b, reason: collision with root package name */
            private Looper f7085b;

            /* JADX WARN: Multi-variable type inference failed */
            public C0091a a() {
                if (this.f7084a == null) {
                    this.f7084a = new r1.a();
                }
                if (this.f7085b == null) {
                    this.f7085b = Looper.getMainLooper();
                }
                return new C0091a(this.f7084a, this.f7085b);
            }
        }

        private C0091a(StatusExceptionMapper statusExceptionMapper, Account account, Looper looper) {
            this.f7082a = statusExceptionMapper;
            this.f7083b = looper;
        }
    }

    private a(Context context, Activity activity, Api api, Api.ApiOptions apiOptions, C0091a c0091a) {
        e.n(context, "Null context is not permitted.");
        e.n(api, "Api must not be null.");
        e.n(c0091a, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f7071a = (Context) e.n(context.getApplicationContext(), "The provided context did not have an application context.");
        String str = null;
        if (m.k()) {
            try {
                str = (String) Context.class.getMethod("getAttributionTag", null).invoke(context, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        this.f7072b = str;
        this.f7073c = api;
        this.f7074d = apiOptions;
        this.f7076f = c0091a.f7083b;
        r1.b a7 = r1.b.a(api, apiOptions, str);
        this.f7075e = a7;
        this.f7078h = new l(this);
        com.google.android.gms.common.api.internal.b t6 = com.google.android.gms.common.api.internal.b.t(this.f7071a);
        this.f7080j = t6;
        this.f7077g = t6.k();
        this.f7079i = c0091a.f7082a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            i.u(activity, t6, a7);
        }
        t6.E(this);
    }

    private final com.google.android.gms.common.api.internal.a k(int i6, com.google.android.gms.common.api.internal.a aVar) {
        aVar.m();
        this.f7080j.z(this, i6, aVar);
        return aVar;
    }

    private final com.google.android.gms.tasks.c l(int i6, d dVar) {
        com.google.android.gms.tasks.d dVar2 = new com.google.android.gms.tasks.d();
        this.f7080j.A(this, i6, dVar, dVar2, this.f7079i);
        return dVar2.a();
    }

    protected c.a b() {
        Account account;
        Set set;
        GoogleSignInAccount y6;
        c.a aVar = new c.a();
        Api.ApiOptions apiOptions = this.f7074d;
        if ((apiOptions instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) && (y6 = ((Api.ApiOptions.HasGoogleSignInAccountOptions) apiOptions).y()) != null) {
            account = y6.R();
        } else {
            Api.ApiOptions apiOptions2 = this.f7074d;
            if (apiOptions2 instanceof Api.ApiOptions.HasAccountOptions) {
                account = ((Api.ApiOptions.HasAccountOptions) apiOptions2).R();
            } else {
                account = null;
            }
        }
        aVar.d(account);
        Api.ApiOptions apiOptions3 = this.f7074d;
        if (apiOptions3 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) {
            GoogleSignInAccount y7 = ((Api.ApiOptions.HasGoogleSignInAccountOptions) apiOptions3).y();
            if (y7 == null) {
                set = Collections.EMPTY_SET;
            } else {
                set = y7.A0();
            }
        } else {
            set = Collections.EMPTY_SET;
        }
        aVar.c(set);
        aVar.e(this.f7071a.getClass().getName());
        aVar.b(this.f7071a.getPackageName());
        return aVar;
    }

    public com.google.android.gms.tasks.c c(d dVar) {
        return l(2, dVar);
    }

    public com.google.android.gms.common.api.internal.a d(com.google.android.gms.common.api.internal.a aVar) {
        k(1, aVar);
        return aVar;
    }

    public final r1.b e() {
        return this.f7075e;
    }

    protected String f() {
        return this.f7072b;
    }

    public Looper g() {
        return this.f7076f;
    }

    public final int h() {
        return this.f7077g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Api.Client i(Looper looper, k0 k0Var) {
        Api.Client c7 = ((Api.a) e.m(this.f7073c.a())).c(this.f7071a, looper, b().a(), this.f7074d, k0Var, k0Var);
        String f6 = f();
        if (f6 != null && (c7 instanceof BaseGmsClient)) {
            ((BaseGmsClient) c7).U(f6);
        }
        if (f6 != null && (c7 instanceof r1.d)) {
            android.support.v4.media.session.a.a(c7);
            throw null;
        }
        return c7;
    }

    public final s j(Context context, Handler handler) {
        return new s(context, handler, b().a());
    }

    public a(Context context, Api api, Api.ApiOptions apiOptions, C0091a c0091a) {
        this(context, null, api, apiOptions, c0091a);
    }
}
