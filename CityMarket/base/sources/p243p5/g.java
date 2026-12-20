package p243p5;

import F5.h;
import W5.C1246k;
import W5.K;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.util.Collection;
import java.util.Collections;
import p080f0.b;
import p227o5.C3128e;
import p259q5.AbstractC3209o;
import p259q5.AbstractC3222v;
import p259q5.C0;
import p259q5.C3181a;
import p259q5.C3183b;
import p259q5.C3191f;
import p259q5.C3195h;
import p259q5.C3197i;
import p259q5.C3200j0;
import p259q5.C3201k;
import p259q5.C3211p;
import p259q5.C3221u0;
import p259q5.C3223v0;
import p259q5.C3226x;
import p259q5.InterfaceC3199j;
import p259q5.InterfaceC3216s;
import p259q5.J0;
import p259q5.K0;
import p259q5.L0;
import p275r5.C3236e;
import p275r5.C3247p;
import p5.a.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g<O extends p5.a.d> implements i<O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p402z5.a f34423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p243p5.a f34424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p5.a.d f34425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3183b f34426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Looper f34427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f34428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC3216s f34429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final C3191f f34430j;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public static final a f34431c = new C0437a().a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final InterfaceC3216s f34432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final Looper f34433b;

        /* JADX INFO: renamed from: p5.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
        public static class C0437a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public InterfaceC3216s f34434a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Looper f34435b;

            /* JADX WARN: Multi-variable type inference failed */
            @NonNull
            public final a a() {
                if (this.f34434a == null) {
                    this.f34434a = new C3181a();
                }
                if (this.f34435b == null) {
                    this.f34435b = Looper.getMainLooper();
                }
                return new a(this.f34434a, null, this.f34435b, 0 == true ? 1 : 0);
            }
        }

        private a(InterfaceC3216s interfaceC3216s, Account account, Looper looper) {
            this.f34432a = interfaceC3216s;
            this.f34433b = looper;
        }

        public /* synthetic */ a(InterfaceC3216s interfaceC3216s, Account account, Looper looper, byte[] bArr) {
            this(interfaceC3216s, null, looper);
        }
    }

    public g(@NonNull Activity activity, @NonNull p243p5.a<O> aVar, @NonNull O o10, @NonNull a aVar2) {
        this(activity, activity, aVar, o10, aVar2);
    }

    @Deprecated
    public g(@NonNull Activity activity, @NonNull p243p5.a<O> aVar, @NonNull O o10, @NonNull InterfaceC3216s interfaceC3216s) {
        a.C0437a c0437a = new a.C0437a();
        C3247p.i(interfaceC3216s, "StatusExceptionMapper must not be null.");
        c0437a.f34434a = interfaceC3216s;
        Looper mainLooper = activity.getMainLooper();
        C3247p.i(mainLooper, "Looper must not be null.");
        c0437a.f34435b = mainLooper;
        this(activity, (p243p5.a) aVar, (p5.a.d) o10, c0437a.a());
    }

    private g(@NonNull Context context, Activity activity, p243p5.a aVar, p5.a.d dVar, a aVar2) {
        C3247p.i(context, "Null context is not permitted.");
        C3247p.i(aVar, "Api must not be null.");
        C3247p.i(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        C3247p.i(applicationContext, "The provided context did not have an application context.");
        this.f34421a = applicationContext;
        int i10 = Build.VERSION.SDK_INT;
        String strB = (i10 < 30 || i10 < 30) ? null : r0.a.f.b(context);
        this.f34422b = strB;
        this.f34423c = i10 >= 31 ? new p402z5.a(context.getAttributionSource()) : null;
        this.f34424d = aVar;
        this.f34425e = dVar;
        this.f34427g = aVar2.f34433b;
        C3183b c3183bA = C3183b.a(aVar, dVar, strB);
        this.f34426f = c3183bA;
        new C3200j0(this);
        C3191f c3191fD = C3191f.d(applicationContext);
        this.f34430j = c3191fD;
        this.f34428h = c3191fD.f35107h.getAndIncrement();
        this.f34429i = aVar2.f34432a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            InterfaceC3199j interfaceC3199jC = C3197i.c(new C3195h(activity));
            C3226x c3226x = (C3226x) interfaceC3199jC.a(C3226x.class, "ConnectionlessLifecycleHelper");
            c3226x = c3226x == null ? new C3226x(interfaceC3199jC, c3191fD, C3128e.f33900e) : c3226x;
            c3226x.f35191f.add(c3183bA);
            c3191fD.e(c3226x);
        }
        h hVar = c3191fD.f35113n;
        hVar.sendMessage(hVar.obtainMessage(7, this));
    }

    public g(@NonNull Context context, @NonNull p243p5.a<O> aVar, @NonNull O o10, @NonNull a aVar2) {
        this(context, null, aVar, o10, aVar2);
    }

    @Deprecated
    public g(@NonNull Context context, @NonNull p243p5.a<O> aVar, @NonNull O o10, @NonNull InterfaceC3216s interfaceC3216s) {
        a.C0437a c0437a = new a.C0437a();
        C3247p.i(interfaceC3216s, "StatusExceptionMapper must not be null.");
        c0437a.f34434a = interfaceC3216s;
        this(context, aVar, o10, c0437a.a());
    }

    @Override // p243p5.i
    @NonNull
    public final C3183b<O> a() {
        return this.f34426f;
    }

    @NonNull
    public final C3236e.a e() {
        GoogleSignInAccount googleSignInAccountA;
        GoogleSignInAccount googleSignInAccountA2;
        C3236e.a aVar = new C3236e.a();
        p5.a.d dVar = this.f34425e;
        boolean z10 = dVar instanceof p5.a.d.b;
        Account account = null;
        if (z10 && (googleSignInAccountA2 = ((p5.a.d.b) dVar).a()) != null) {
            String str = googleSignInAccountA2.f17104c;
            if (str != null) {
                account = new Account(str, "com.google");
            }
        } else if (dVar instanceof p5.a.d.InterfaceC0436a) {
            ((p5.a.d.InterfaceC0436a) dVar).getClass();
        }
        aVar.f35561a = account;
        Collection collectionEmptySet = (!z10 || (googleSignInAccountA = ((p5.a.d.b) dVar).a()) == null) ? Collections.emptySet() : googleSignInAccountA.t();
        if (aVar.f35562b == null) {
            aVar.f35562b = new b();
        }
        aVar.f35562b.addAll(collectionEmptySet);
        Context context = this.f34421a;
        aVar.f35564d = context.getClass().getName();
        aVar.f35563c = context.getPackageName();
        return aVar;
    }

    @NonNull
    public final K f(@NonNull C3211p c3211p) {
        C3247p.i(c3211p.f35152a.f35146a.f35130b, "Listener has already been released.");
        AbstractC3222v abstractC3222v = c3211p.f35153b;
        C3247p.i(abstractC3222v.f35184a, "Listener has already been released.");
        AbstractC3209o<A, L> abstractC3209o = c3211p.f35152a;
        Runnable runnable = c3211p.f35154c;
        C3191f c3191f = this.f34430j;
        c3191f.getClass();
        C1246k c1246k = new C1246k();
        c3191f.b(c1246k, abstractC3209o.f35149d, this);
        C3221u0 c3221u0 = new C3221u0(new J0(new C3223v0(abstractC3209o, abstractC3222v, runnable), c1246k), c3191f.f35108i.get(), this);
        h hVar = c3191f.f35113n;
        hVar.sendMessage(hVar.obtainMessage(8, c3221u0));
        return c1246k.f8920a;
    }

    @NonNull
    public final K g(@NonNull C3201k.a aVar, int i10) {
        C3247p.i(aVar, "Listener key cannot be null.");
        C3191f c3191f = this.f34430j;
        c3191f.getClass();
        C1246k c1246k = new C1246k();
        c3191f.b(c1246k, i10, this);
        C3221u0 c3221u0 = new C3221u0(new L0(aVar, c1246k), c3191f.f35108i.get(), this);
        h hVar = c3191f.f35113n;
        hVar.sendMessage(hVar.obtainMessage(13, c3221u0));
        return c1246k.f8920a;
    }

    public final K h(int i10, @NonNull C0 c10) {
        C1246k c1246k = new C1246k();
        C3191f c3191f = this.f34430j;
        c3191f.getClass();
        c3191f.b(c1246k, c10.f35174c, this);
        C3221u0 c3221u0 = new C3221u0(new K0(i10, c10, c1246k, this.f34429i), c3191f.f35108i.get(), this);
        h hVar = c3191f.f35113n;
        hVar.sendMessage(hVar.obtainMessage(4, c3221u0));
        return c1246k.f8920a;
    }
}
