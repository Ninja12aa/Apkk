package io.flutter.plugins.googlesignin;

import O2.P6;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import b3.j;
import b3.o;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import g5.InterfaceC1008b;
import io.flutter.plugins.googlemaps.A;
import io.sentry.SentryEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import n2.AbstractC1479b;
import o2.AbstractC1496a;
import p2.C1539a;
import p2.C1541c;
import p2.C1544f;
import q2.AbstractC1566j;
import q2.C1563g;
import q2.C1567k;
import t2.AbstractC1711g;
import t2.C1710f;
import t2.q;
import u2.n;
import u2.w;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements b3.d, InterfaceC1008b {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f8323H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ c f8324L;

    public /* synthetic */ b(c cVar, int i6) {
        this.f8323H = i6;
        this.f8324L = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0301  */
    /* JADX WARN: Type inference failed for: r0v56, types: [u2.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [t2.g, p2.a] */
    @Override // g5.InterfaceC1008b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void K(Object obj, V0.a aVar) {
        boolean z3;
        GoogleSignInOptions googleSignInOptions;
        GoogleSignInAccount googleSignInAccount;
        C1541c c1541c;
        n nVar;
        o oVar;
        GoogleSignInAccount googleSignInAccount2;
        boolean z4;
        GoogleSignInAccount googleSignInAccount3;
        switch (this.f8323H) {
            case 3:
                c cVar = this.f8324L;
                ArrayList arrayList = new ArrayList();
                try {
                    cVar.d((f) ((ArrayList) obj).get(0));
                    arrayList.add(0, null);
                } catch (Throwable th) {
                    arrayList = P6.a(th);
                }
                aVar.K(arrayList);
                return;
            case 4:
                c cVar2 = this.f8324L;
                cVar2.a("signInSilently", new A(new ArrayList(), aVar, 3), null, null, null, null);
                C1539a c1539a = cVar2.f8327M;
                w wVar = c1539a.f13031h;
                Context context = c1539a.f13024a;
                GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) c1539a.f13027d;
                if (c1539a.h() == 3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                s4.f fVar = AbstractC1566j.f12434a;
                fVar.a("silentSignIn()", new Object[0]);
                fVar.a("getEligibleSavedSignInResult()", new Object[0]);
                v.g(googleSignInOptions2);
                C1567k J6 = C1567k.J(context);
                synchronized (J6) {
                    googleSignInOptions = (GoogleSignInOptions) J6.f12440Q;
                }
                if (googleSignInOptions != null) {
                    Account account = googleSignInOptions.f6509M;
                    Account account2 = googleSignInOptions2.f6509M;
                    if (account != null ? account.equals(account2) : account2 == null) {
                        if (!googleSignInOptions2.f6511X && ((!googleSignInOptions2.f6510Q || (googleSignInOptions.f6510Q && v.k(googleSignInOptions2.f6513Z, googleSignInOptions.f6513Z))) && new HashSet(new ArrayList(googleSignInOptions.f6508L)).containsAll(new HashSet(new ArrayList(googleSignInOptions2.f6508L))))) {
                            C1567k J7 = C1567k.J(context);
                            synchronized (J7) {
                                googleSignInAccount = (GoogleSignInAccount) J7.f12439M;
                            }
                            if (googleSignInAccount != null && System.currentTimeMillis() / 1000 < googleSignInAccount.f6495a0 - 300) {
                                c1541c = new C1541c(googleSignInAccount, Status.f6531X);
                                if (c1541c == null) {
                                    fVar.a("Eligible saved sign in result found", new Object[0]);
                                    q qVar = new q(wVar, 0);
                                    qVar.f(c1541c);
                                    nVar = new n(qVar);
                                } else if (z3) {
                                    C1541c c1541c2 = new C1541c(null, new Status(4, null, null, null));
                                    q qVar2 = new q(wVar, 0);
                                    qVar2.f(c1541c2);
                                    nVar = new n(qVar2);
                                } else {
                                    fVar.a("trySilentSignIn()", new Object[0]);
                                    C1563g c1563g = new C1563g(wVar, context, googleSignInOptions2);
                                    wVar.f13575b.c(0, c1563g);
                                    nVar = new n(c1563g);
                                }
                                C1544f c1544f = C1539a.f12348k;
                                j jVar = new j();
                                nVar.f13539a.b(new v2.q(nVar, jVar, c1544f));
                                oVar = jVar.f6233a;
                                if (!oVar.f()) {
                                    cVar2.g(oVar);
                                    return;
                                } else {
                                    oVar.h(new b(cVar2, 2));
                                    return;
                                }
                            }
                        }
                    }
                }
                c1541c = null;
                if (c1541c == null) {
                }
                C1544f c1544f2 = C1539a.f12348k;
                j jVar2 = new j();
                nVar.f13539a.b(new v2.q(nVar, jVar2, c1544f2));
                oVar = jVar2.f6233a;
                if (!oVar.f()) {
                }
                break;
            case 5:
                c cVar3 = this.f8324L;
                A a6 = new A(new ArrayList(), aVar, 4);
                if (cVar3.f8326L != null) {
                    cVar3.a("signIn", a6, null, null, null, null);
                    cVar3.f8326L.startActivityForResult(cVar3.f8327M.e(), 53293);
                    return;
                }
                throw new IllegalStateException("signIn needs a foreground activity");
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ArrayList arrayList2 = (ArrayList) obj;
                this.f8324L.c((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new A(new ArrayList(), aVar, 5));
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                c cVar4 = this.f8324L;
                cVar4.a("signOut", null, new A(new ArrayList(), aVar, 6), null, null, null);
                cVar4.f8327M.g().h(new b(cVar4, 0));
                return;
            case 8:
                c cVar5 = this.f8324L;
                cVar5.a("disconnect", null, new A(new ArrayList(), aVar, 7), null, null, null);
                cVar5.f8327M.f().h(new b(cVar5, 1));
                return;
            case 9:
                c cVar6 = this.f8324L;
                ArrayList arrayList3 = new ArrayList();
                try {
                    C1567k J8 = C1567k.J(cVar6.f8325H);
                    synchronized (J8) {
                        googleSignInAccount2 = (GoogleSignInAccount) J8.f12439M;
                    }
                    if (googleSignInAccount2 != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    arrayList3.add(0, Boolean.valueOf(z4));
                } catch (Throwable th2) {
                    arrayList3 = P6.a(th2);
                }
                aVar.K(arrayList3);
                return;
            case 10:
                c cVar7 = this.f8324L;
                ArrayList arrayList4 = new ArrayList();
                String str = (String) ((ArrayList) obj).get(0);
                try {
                    cVar7.getClass();
                    try {
                        AbstractC1479b.a(cVar7.f8325H, str);
                        arrayList4.add(0, null);
                    } catch (Exception e5) {
                        throw new e(SentryEvent.JsonKeys.EXCEPTION, e5.getMessage());
                    }
                } catch (Throwable th3) {
                    arrayList4 = P6.a(th3);
                }
                aVar.K(arrayList4);
                return;
            default:
                c cVar8 = this.f8324L;
                ArrayList arrayList5 = new ArrayList();
                List list = (List) ((ArrayList) obj).get(0);
                cVar8.a("requestScopes", null, null, new A(arrayList5, aVar, 8), null, null);
                C1567k J9 = C1567k.J(cVar8.f8325H);
                synchronized (J9) {
                    googleSignInAccount3 = (GoogleSignInAccount) J9.f12439M;
                }
                if (googleSignInAccount3 == null) {
                    cVar8.b("sign_in_required", "No account to grant scopes.");
                    return;
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Scope scope = new Scope(1, (String) it.next());
                    HashSet hashSet = new HashSet();
                    Collections.addAll(hashSet, scope);
                    if (!new HashSet(googleSignInAccount3.f6497c0).containsAll(hashSet)) {
                        arrayList6.add(scope);
                    }
                }
                Account account3 = null;
                if (arrayList6.isEmpty()) {
                    Boolean bool = Boolean.TRUE;
                    A a7 = (A) cVar8.f8329X.f11527Q;
                    Objects.requireNonNull(a7);
                    a7.a(bool);
                    cVar8.f8329X = null;
                    return;
                }
                Activity activity = cVar8.f8326L;
                Scope[] scopeArr = (Scope[]) arrayList6.toArray(new Scope[0]);
                v.h("Please provide a non-null Activity", activity);
                v.h("Please provide at least one scope", scopeArr);
                HashSet hashSet2 = new HashSet();
                HashMap hashMap = new HashMap();
                if (scopeArr.length > 0) {
                    hashSet2.add(scopeArr[0]);
                    hashSet2.addAll(Arrays.asList(scopeArr));
                }
                String str2 = googleSignInAccount3.f6491Q;
                if (!TextUtils.isEmpty(str2)) {
                    v.g(str2);
                    v.d(str2);
                    account3 = new Account(str2, "com.google");
                }
                Account account4 = account3;
                if (hashSet2.contains(GoogleSignInOptions.f6505i0)) {
                    Scope scope2 = GoogleSignInOptions.h0;
                    if (hashSet2.contains(scope2)) {
                        hashSet2.remove(scope2);
                    }
                }
                GoogleSignInOptions googleSignInOptions3 = new GoogleSignInOptions(3, new ArrayList(hashSet2), account4, false, false, false, null, null, hashMap, null);
                io.sentry.util.q qVar3 = AbstractC1496a.f12184a;
                ?? obj2 = new Object();
                Looper mainLooper = activity.getMainLooper();
                v.h("Looper must not be null.", mainLooper);
                activity.startActivityForResult(new AbstractC1711g(activity, activity, qVar3, googleSignInOptions3, new C1710f(obj2, mainLooper)).e(), 53295);
                return;
        }
    }

    @Override // b3.d
    public void h(b3.i iVar) {
        switch (this.f8323H) {
            case 0:
                c cVar = this.f8324L;
                cVar.getClass();
                if (iVar.g()) {
                    A a6 = (A) cVar.f8329X.f11526M;
                    Objects.requireNonNull(a6);
                    a6.e();
                    cVar.f8329X = null;
                    return;
                }
                cVar.b("status", "Failed to signout.");
                return;
            case 1:
                c cVar2 = this.f8324L;
                cVar2.getClass();
                if (iVar.g()) {
                    A a7 = (A) cVar2.f8329X.f11526M;
                    Objects.requireNonNull(a7);
                    a7.e();
                    cVar2.f8329X = null;
                    return;
                }
                cVar2.b("status", "Failed to disconnect.");
                return;
            default:
                this.f8324L.g(iVar);
                return;
        }
    }
}
