package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.a1;
import com.google.android.gms.common.api.internal.b0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import q2.d;
import r1.w;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Deprecated
/* loaded from: classes.dex */
public abstract class GoogleApiClient {

    /* renamed from: a, reason: collision with root package name */
    private static final Set f7038a = Collections.newSetFromMap(new WeakHashMap());

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Deprecated
    /* loaded from: classes.dex */
    public interface ConnectionCallbacks extends com.google.android.gms.common.api.internal.ConnectionCallbacks {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Deprecated
    /* loaded from: classes.dex */
    public interface OnConnectionFailedListener extends com.google.android.gms.common.api.internal.OnConnectionFailedListener {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Account f7039a;

        /* renamed from: d, reason: collision with root package name */
        private int f7042d;

        /* renamed from: e, reason: collision with root package name */
        private View f7043e;

        /* renamed from: f, reason: collision with root package name */
        private String f7044f;

        /* renamed from: g, reason: collision with root package name */
        private String f7045g;

        /* renamed from: i, reason: collision with root package name */
        private final Context f7047i;

        /* renamed from: k, reason: collision with root package name */
        private r1.c f7049k;

        /* renamed from: m, reason: collision with root package name */
        private OnConnectionFailedListener f7051m;

        /* renamed from: n, reason: collision with root package name */
        private Looper f7052n;

        /* renamed from: b, reason: collision with root package name */
        private final Set f7040b = new HashSet();

        /* renamed from: c, reason: collision with root package name */
        private final Set f7041c = new HashSet();

        /* renamed from: h, reason: collision with root package name */
        private final Map f7046h = new k.a();

        /* renamed from: j, reason: collision with root package name */
        private final Map f7048j = new k.a();

        /* renamed from: l, reason: collision with root package name */
        private int f7050l = -1;

        /* renamed from: o, reason: collision with root package name */
        private com.google.android.gms.common.a f7053o = com.google.android.gms.common.a.p();

        /* renamed from: p, reason: collision with root package name */
        private Api.a f7054p = d.f14380c;

        /* renamed from: q, reason: collision with root package name */
        private final ArrayList f7055q = new ArrayList();

        /* renamed from: r, reason: collision with root package name */
        private final ArrayList f7056r = new ArrayList();

        public a(Context context) {
            this.f7047i = context;
            this.f7052n = context.getMainLooper();
            this.f7044f = context.getPackageName();
            this.f7045g = context.getClass().getName();
        }

        public a a(Api api) {
            e.n(api, "Api must not be null");
            this.f7048j.put(api, null);
            List a7 = ((Api.c) e.n(api.c(), "Base client builder must not be null")).a(null);
            this.f7041c.addAll(a7);
            this.f7040b.addAll(a7);
            return this;
        }

        public a b(ConnectionCallbacks connectionCallbacks) {
            e.n(connectionCallbacks, "Listener must not be null");
            this.f7055q.add(connectionCallbacks);
            return this;
        }

        public a c(OnConnectionFailedListener onConnectionFailedListener) {
            e.n(onConnectionFailedListener, "Listener must not be null");
            this.f7056r.add(onConnectionFailedListener);
            return this;
        }

        public GoogleApiClient d() {
            boolean z6;
            boolean z7;
            e.b(!this.f7048j.isEmpty(), "must call addApi() to add at least one API");
            t1.c f6 = f();
            Map i6 = f6.i();
            k.a aVar = new k.a();
            k.a aVar2 = new k.a();
            ArrayList arrayList = new ArrayList();
            Api api = null;
            boolean z8 = false;
            for (Api api2 : this.f7048j.keySet()) {
                Object obj = this.f7048j.get(api2);
                if (i6.get(api2) != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                aVar.put(api2, Boolean.valueOf(z7));
                w wVar = new w(api2, z7);
                arrayList.add(wVar);
                Api.a aVar3 = (Api.a) e.m(api2.a());
                Api.Client c7 = aVar3.c(this.f7047i, this.f7052n, f6, obj, wVar, wVar);
                aVar2.put(api2.b(), c7);
                if (aVar3.b() == 1) {
                    if (obj != null) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                }
                if (c7.c()) {
                    if (api == null) {
                        api = api2;
                    } else {
                        throw new IllegalStateException(api2.d() + " cannot be used with " + api.d());
                    }
                }
            }
            if (api != null) {
                if (!z8) {
                    if (this.f7039a == null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    e.s(z6, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", api.d());
                    e.s(this.f7040b.equals(this.f7041c), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", api.d());
                } else {
                    throw new IllegalStateException("With using " + api.d() + ", GamesOptions can only be specified within GoogleSignInOptions.Builder");
                }
            }
            b0 b0Var = new b0(this.f7047i, new ReentrantLock(), this.f7052n, f6, this.f7053o, this.f7054p, aVar, this.f7055q, this.f7056r, aVar2, this.f7050l, b0.l(aVar2.values(), true), arrayList);
            synchronized (GoogleApiClient.f7038a) {
                GoogleApiClient.f7038a.add(b0Var);
            }
            if (this.f7050l >= 0) {
                a1.t(this.f7049k).u(this.f7050l, b0Var, this.f7051m);
            }
            return b0Var;
        }

        public a e(Handler handler) {
            e.n(handler, "Handler must not be null");
            this.f7052n = handler.getLooper();
            return this;
        }

        public final t1.c f() {
            q2.a aVar = q2.a.f14368m;
            Map map = this.f7048j;
            Api api = d.f14384g;
            if (map.containsKey(api)) {
                aVar = (q2.a) this.f7048j.get(api);
            }
            return new t1.c(this.f7039a, this.f7040b, this.f7046h, this.f7042d, this.f7043e, this.f7044f, this.f7045g, aVar, false);
        }
    }

    public abstract void connect();

    public abstract void d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract void disconnect();

    public com.google.android.gms.common.api.internal.a e(com.google.android.gms.common.api.internal.a aVar) {
        throw new UnsupportedOperationException();
    }

    public Api.Client f(Api.b bVar) {
        throw new UnsupportedOperationException();
    }

    public Looper g() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean h();

    public abstract void i(OnConnectionFailedListener onConnectionFailedListener);

    public abstract void j(OnConnectionFailedListener onConnectionFailedListener);
}
