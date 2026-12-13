package e7;

import S0.f0;
import Y4.C0327e;
import Y4.C0333k;
import android.app.Activity;
import com.google.firebase.auth.FirebaseAuth;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import l0.AbstractActivityC0918A;

/* loaded from: classes.dex */
public final class V implements Z6.i {

    /* renamed from: x, reason: collision with root package name */
    public static final HashMap f11756x = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f11757a;

    /* renamed from: b, reason: collision with root package name */
    public final FirebaseAuth f11758b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11759c;

    /* renamed from: d, reason: collision with root package name */
    public final X4.z f11760d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11761e;

    /* renamed from: f, reason: collision with root package name */
    public final f0 f11762f;

    /* renamed from: t, reason: collision with root package name */
    public final C0333k f11763t;

    /* renamed from: u, reason: collision with root package name */
    public final String f11764u;

    /* renamed from: v, reason: collision with root package name */
    public final Integer f11765v;

    /* renamed from: w, reason: collision with root package name */
    public Z6.h f11766w;

    public V(AbstractActivityC0918A abstractActivityC0918A, C0702n c0702n, S s5, C0333k c0333k, X4.z zVar, f0 f0Var) {
        AtomicReference atomicReference = new AtomicReference(null);
        this.f11757a = atomicReference;
        atomicReference.set(abstractActivityC0918A);
        this.f11763t = c0333k;
        this.f11760d = zVar;
        this.f11758b = C0692d.b(c0702n);
        this.f11759c = s5.f11746a;
        this.f11761e = Math.toIntExact(s5.f11747b.longValue());
        String str = s5.f11749d;
        if (str != null) {
            this.f11764u = str;
        }
        Long l = s5.f11748c;
        if (l != null) {
            this.f11765v = Integer.valueOf(Math.toIntExact(l.longValue()));
        }
        this.f11762f = f0Var;
    }

    @Override // Z6.i
    public final void a() {
        this.f11766w = null;
        this.f11757a.set(null);
    }

    @Override // Z6.i
    public final void b(Object obj, Z6.h hVar) {
        X4.w wVar;
        this.f11766w = hVar;
        U u6 = new U(this);
        String str = this.f11764u;
        String str2 = this.f11759c;
        FirebaseAuth firebaseAuth = this.f11758b;
        if (str != null) {
            C0327e c0327e = firebaseAuth.f10928g;
            c0327e.f7963c = str2;
            c0327e.f7964d = str;
        }
        com.google.android.gms.common.internal.D.g(firebaseAuth);
        Activity activity = (Activity) this.f11757a.get();
        String str3 = str2 != null ? str2 : null;
        C0333k c0333k = this.f11763t;
        C0333k c0333k2 = c0333k != null ? c0333k : null;
        X4.z zVar = this.f11760d;
        X4.z zVar2 = zVar != null ? zVar : null;
        long convert = TimeUnit.SECONDS.convert(this.f11761e, TimeUnit.MILLISECONDS);
        Long valueOf = Long.valueOf(convert);
        Integer num = this.f11765v;
        X4.w wVar2 = (num == null || (wVar = (X4.w) f11756x.get(num)) == null) ? null : wVar;
        if (convert < 0 || convert > 120) {
            throw new IllegalArgumentException("We only support 0-120 seconds for sms-auto-retrieval timeout");
        }
        if (c0333k2 == null) {
            com.google.android.gms.common.internal.D.e(str3, "The given phoneNumber is empty. Please set a non-empty phone number with #setPhoneNumber()");
            com.google.android.gms.common.internal.D.a("A phoneMultiFactorInfo must be set for second factor sign-in.", zVar2 == null);
        } else if (c0333k2.f7987a != null) {
            com.google.android.gms.common.internal.D.d(str3);
            com.google.android.gms.common.internal.D.a("Invalid MultiFactorSession - use the getSession method in MultiFactorResolver to get a valid sign-in session.", zVar2 == null);
        } else {
            com.google.android.gms.common.internal.D.a("A phoneMultiFactorInfo must be set for second factor sign-in.", zVar2 != null);
            com.google.android.gms.common.internal.D.a("A phone number must not be set for MFA sign-in. A PhoneMultiFactorInfo should be set instead.", str3 == null);
        }
        FirebaseAuth.k(new X4.v(firebaseAuth, valueOf, u6, firebaseAuth.f10920A, str3, activity, wVar2, c0333k2, zVar2));
    }
}
