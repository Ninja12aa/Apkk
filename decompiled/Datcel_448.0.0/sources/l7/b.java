package l7;

import J5.B;
import R2.C;
import Z6.t;
import a.AbstractC0345a;
import a1.C0355g;
import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C0557p;
import com.google.android.gms.common.api.internal.C0561u;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.y;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.crypto.tink.internal.r;
import e7.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import k3.AbstractC0909d;
import l0.AbstractActivityC0918A;
import m3.AbstractC0987a;
import q.C1124m;
import r3.C1207a;
import r3.C1208b;
import s3.j;
import s3.k;
import x3.C1439a;
import z5.C1563d;

/* loaded from: classes.dex */
public final class b implements t {

    /* renamed from: a, reason: collision with root package name */
    public final Context f14204a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractActivityC0918A f14205b;

    /* renamed from: c, reason: collision with root package name */
    public C1207a f14206c;

    /* renamed from: d, reason: collision with root package name */
    public List f14207d;

    /* renamed from: e, reason: collision with root package name */
    public r f14208e;

    public b(Context context, C0355g c0355g) {
        this.f14204a = context;
    }

    public static boolean e(String str) {
        return str == null || str.isEmpty();
    }

    public static void h(Z6.f fVar, final b bVar) {
        C1563d h9 = fVar.h();
        g gVar = g.f14222d;
        B b9 = new B((Object) fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.init", (Object) gVar, (Object) null, 16);
        if (bVar != null) {
            final int i9 = 0;
            b9.F(new Z6.b(bVar) { // from class: l7.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f14214b;

                {
                    this.f14214b = bVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x02dd  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0343  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x0347  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x02f3  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    GoogleSignInOptions googleSignInOptions;
                    GoogleSignInAccount googleSignInAccount;
                    r3.c cVar;
                    C0557p c0557p;
                    Task task;
                    GoogleSignInAccount googleSignInAccount2;
                    GoogleSignInAccount googleSignInAccount3;
                    switch (i9) {
                        case 0:
                            b bVar2 = this.f14214b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar2.d((f) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = AbstractC0345a.w(th);
                            }
                            c3.h(arrayList);
                            return;
                        case 1:
                            final b bVar3 = this.f14214b;
                            bVar3.a("signInSilently", new w(new ArrayList(), c3, 18), null, null, null, null);
                            C1207a c1207a = bVar3.f14206c;
                            o asGoogleApiClient = c1207a.asGoogleApiClient();
                            Context applicationContext = c1207a.getApplicationContext();
                            GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) c1207a.getApiOptions();
                            boolean z8 = c1207a.e() == 3;
                            C1439a c1439a = j.f16017a;
                            c1439a.a("silentSignIn()", new Object[0]);
                            c1439a.a("getEligibleSavedSignInResult()", new Object[0]);
                            D.g(googleSignInOptions2);
                            k Y3 = k.Y(applicationContext);
                            synchronized (Y3) {
                                googleSignInOptions = (GoogleSignInOptions) Y3.f16023d;
                            }
                            if (googleSignInOptions != null) {
                                Account account = googleSignInOptions.f9952c;
                                Account account2 = googleSignInOptions2.f9952c;
                                if (account != null ? account.equals(account2) : account2 == null) {
                                    if (!googleSignInOptions2.f9954e && ((!googleSignInOptions2.f9953d || (googleSignInOptions.f9953d && D.j(googleSignInOptions2.f9956t, googleSignInOptions.f9956t))) && new HashSet(googleSignInOptions.h()).containsAll(new HashSet(googleSignInOptions2.h())))) {
                                        k Y8 = k.Y(applicationContext);
                                        synchronized (Y8) {
                                            googleSignInAccount = (GoogleSignInAccount) Y8.f16022c;
                                        }
                                        if (googleSignInAccount != null && System.currentTimeMillis() / 1000 < googleSignInAccount.f9937t - 300) {
                                            cVar = new r3.c(googleSignInAccount, Status.f9974e);
                                            if (cVar == null) {
                                                c1439a.a("Eligible saved sign in result found", new Object[0]);
                                                C0561u c0561u = new C0561u(asGoogleApiClient, 1);
                                                c0561u.setResult(cVar);
                                                c0557p = new C0557p(c0561u);
                                            } else if (z8) {
                                                r3.c cVar2 = new r3.c(null, new Status(4, null, null, null));
                                                C0561u c0561u2 = new C0561u(asGoogleApiClient, 1);
                                                c0561u2.setResult(cVar2);
                                                c0557p = new C0557p(c0561u2);
                                            } else {
                                                c1439a.a("trySilentSignIn()", new Object[0]);
                                                c0557p = new C0557p(((com.google.android.gms.common.api.internal.C) asGoogleApiClient).f9999b.doRead((l) new s3.g(asGoogleApiClient, applicationContext, googleSignInOptions2)));
                                            }
                                            C1124m c1124m = C1207a.f15720a;
                                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource, c1124m));
                                            task = taskCompletionSource.getTask();
                                            if (!task.isComplete()) {
                                                bVar3.g(task);
                                                return;
                                            } else {
                                                final int i10 = 2;
                                                task.addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                                    public final void onComplete(Task task2) {
                                                        switch (i10) {
                                                            case 0:
                                                                b bVar4 = bVar3;
                                                                bVar4.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar4.b("status", "Failed to signout.");
                                                                    break;
                                                                } else {
                                                                    w wVar = (w) bVar4.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar);
                                                                    wVar.e();
                                                                    bVar4.f14208e = null;
                                                                    break;
                                                                }
                                                            case 1:
                                                                b bVar5 = bVar3;
                                                                bVar5.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar5.b("status", "Failed to disconnect.");
                                                                    break;
                                                                } else {
                                                                    w wVar2 = (w) bVar5.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar2);
                                                                    wVar2.e();
                                                                    bVar5.f14208e = null;
                                                                    break;
                                                                }
                                                            default:
                                                                bVar3.g(task2);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            cVar = null;
                            if (cVar == null) {
                            }
                            C1124m c1124m2 = C1207a.f15720a;
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource2, c1124m2));
                            task = taskCompletionSource2.getTask();
                            if (!task.isComplete()) {
                            }
                            break;
                        case 2:
                            w wVar = new w(new ArrayList(), c3, 19);
                            b bVar4 = this.f14214b;
                            if (bVar4.f14205b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            bVar4.a("signIn", wVar, null, null, null, null);
                            bVar4.f14205b.startActivityForResult(bVar4.f14206c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj;
                            this.f14214b.c((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new w(new ArrayList(), c3, 20));
                            return;
                        case 4:
                            w wVar2 = new w(new ArrayList(), c3, 21);
                            final b bVar5 = this.f14214b;
                            bVar5.a("signOut", null, wVar2, null, null, null);
                            final int i11 = 0;
                            bVar5.f14206c.signOut().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i11) {
                                        case 0:
                                            b bVar42 = bVar5;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar3 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar3);
                                                wVar3.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar5;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar5.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            w wVar3 = new w(new ArrayList(), c3, 22);
                            final b bVar6 = this.f14214b;
                            bVar6.a("disconnect", null, wVar3, null, null, null);
                            final int i12 = 1;
                            bVar6.f14206c.d().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i12) {
                                        case 0:
                                            b bVar42 = bVar6;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar6;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar6.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            b bVar7 = this.f14214b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                k Y9 = k.Y(bVar7.f14204a);
                                synchronized (Y9) {
                                    googleSignInAccount2 = (GoogleSignInAccount) Y9.f16022c;
                                }
                                arrayList3.add(0, Boolean.valueOf(googleSignInAccount2 != null));
                            } catch (Throwable th2) {
                                arrayList3 = AbstractC0345a.w(th2);
                            }
                            c3.h(arrayList3);
                            return;
                        case 7:
                            b bVar8 = this.f14214b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            try {
                                bVar8.getClass();
                                try {
                                    AbstractC0909d.a(bVar8.f14204a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e9) {
                                    throw new d("exception", e9.getMessage());
                                }
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0345a.w(th3);
                            }
                            c3.h(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            w wVar4 = new w(arrayList5, c3, 23);
                            b bVar9 = this.f14214b;
                            bVar9.a("requestScopes", null, null, wVar4, null, null);
                            k Y10 = k.Y(bVar9.f14204a);
                            synchronized (Y10) {
                                googleSignInAccount3 = (GoogleSignInAccount) Y10.f16022c;
                            }
                            if (googleSignInAccount3 == null) {
                                bVar9.b("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                HashSet hashSet = new HashSet();
                                Collections.addAll(hashSet, scope);
                                if (!new HashSet(googleSignInAccount3.f9939v).containsAll(hashSet)) {
                                    arrayList6.add(scope);
                                }
                            }
                            Account account3 = null;
                            if (arrayList6.isEmpty()) {
                                Boolean bool = Boolean.TRUE;
                                w wVar5 = (w) bVar9.f14208e.f10779d;
                                Objects.requireNonNull(wVar5);
                                wVar5.f(bool);
                                bVar9.f14208e = null;
                                return;
                            }
                            AbstractActivityC0918A abstractActivityC0918A = bVar9.f14205b;
                            Scope[] scopeArr = (Scope[]) arrayList6.toArray(new Scope[0]);
                            D.h(abstractActivityC0918A, "Please provide a non-null Activity");
                            D.h(scopeArr, "Please provide at least one scope");
                            HashSet hashSet2 = new HashSet();
                            HashMap hashMap = new HashMap();
                            if (scopeArr.length > 0) {
                                hashSet2.add(scopeArr[0]);
                                hashSet2.addAll(Arrays.asList(scopeArr));
                            }
                            String str2 = googleSignInAccount3.f9933c;
                            if (!TextUtils.isEmpty(str2)) {
                                D.g(str2);
                                D.d(str2);
                                account3 = new Account(str2, "com.google");
                            }
                            Account account4 = account3;
                            if (hashSet2.contains(GoogleSignInOptions.f9945C)) {
                                Scope scope2 = GoogleSignInOptions.f9944B;
                                if (hashSet2.contains(scope2)) {
                                    hashSet2.remove(scope2);
                                }
                            }
                            abstractActivityC0918A.startActivityForResult(new C1207a(abstractActivityC0918A, AbstractC0987a.f14248a, new GoogleSignInOptions(3, new ArrayList(hashSet2), account4, false, false, false, null, null, hashMap, null), new Y7.b(5)).c(), 53295);
                            return;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.signInSilently", (Object) gVar, (Object) null, 16);
        if (bVar != null) {
            final int i10 = 1;
            b10.F(new Z6.b(bVar) { // from class: l7.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f14214b;

                {
                    this.f14214b = bVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x02dd  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0343  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x0347  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x02f3  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    GoogleSignInOptions googleSignInOptions;
                    GoogleSignInAccount googleSignInAccount;
                    r3.c cVar;
                    C0557p c0557p;
                    Task task;
                    GoogleSignInAccount googleSignInAccount2;
                    GoogleSignInAccount googleSignInAccount3;
                    switch (i10) {
                        case 0:
                            b bVar2 = this.f14214b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar2.d((f) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = AbstractC0345a.w(th);
                            }
                            c3.h(arrayList);
                            return;
                        case 1:
                            final b bVar3 = this.f14214b;
                            bVar3.a("signInSilently", new w(new ArrayList(), c3, 18), null, null, null, null);
                            C1207a c1207a = bVar3.f14206c;
                            o asGoogleApiClient = c1207a.asGoogleApiClient();
                            Context applicationContext = c1207a.getApplicationContext();
                            GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) c1207a.getApiOptions();
                            boolean z8 = c1207a.e() == 3;
                            C1439a c1439a = j.f16017a;
                            c1439a.a("silentSignIn()", new Object[0]);
                            c1439a.a("getEligibleSavedSignInResult()", new Object[0]);
                            D.g(googleSignInOptions2);
                            k Y3 = k.Y(applicationContext);
                            synchronized (Y3) {
                                googleSignInOptions = (GoogleSignInOptions) Y3.f16023d;
                            }
                            if (googleSignInOptions != null) {
                                Account account = googleSignInOptions.f9952c;
                                Account account2 = googleSignInOptions2.f9952c;
                                if (account != null ? account.equals(account2) : account2 == null) {
                                    if (!googleSignInOptions2.f9954e && ((!googleSignInOptions2.f9953d || (googleSignInOptions.f9953d && D.j(googleSignInOptions2.f9956t, googleSignInOptions.f9956t))) && new HashSet(googleSignInOptions.h()).containsAll(new HashSet(googleSignInOptions2.h())))) {
                                        k Y8 = k.Y(applicationContext);
                                        synchronized (Y8) {
                                            googleSignInAccount = (GoogleSignInAccount) Y8.f16022c;
                                        }
                                        if (googleSignInAccount != null && System.currentTimeMillis() / 1000 < googleSignInAccount.f9937t - 300) {
                                            cVar = new r3.c(googleSignInAccount, Status.f9974e);
                                            if (cVar == null) {
                                                c1439a.a("Eligible saved sign in result found", new Object[0]);
                                                C0561u c0561u = new C0561u(asGoogleApiClient, 1);
                                                c0561u.setResult(cVar);
                                                c0557p = new C0557p(c0561u);
                                            } else if (z8) {
                                                r3.c cVar2 = new r3.c(null, new Status(4, null, null, null));
                                                C0561u c0561u2 = new C0561u(asGoogleApiClient, 1);
                                                c0561u2.setResult(cVar2);
                                                c0557p = new C0557p(c0561u2);
                                            } else {
                                                c1439a.a("trySilentSignIn()", new Object[0]);
                                                c0557p = new C0557p(((com.google.android.gms.common.api.internal.C) asGoogleApiClient).f9999b.doRead((l) new s3.g(asGoogleApiClient, applicationContext, googleSignInOptions2)));
                                            }
                                            C1124m c1124m2 = C1207a.f15720a;
                                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource2, c1124m2));
                                            task = taskCompletionSource2.getTask();
                                            if (!task.isComplete()) {
                                                bVar3.g(task);
                                                return;
                                            } else {
                                                final int i102 = 2;
                                                task.addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                                    public final void onComplete(Task task2) {
                                                        switch (i102) {
                                                            case 0:
                                                                b bVar42 = bVar3;
                                                                bVar42.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar42.b("status", "Failed to signout.");
                                                                    break;
                                                                } else {
                                                                    w wVar32 = (w) bVar42.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar32);
                                                                    wVar32.e();
                                                                    bVar42.f14208e = null;
                                                                    break;
                                                                }
                                                            case 1:
                                                                b bVar52 = bVar3;
                                                                bVar52.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar52.b("status", "Failed to disconnect.");
                                                                    break;
                                                                } else {
                                                                    w wVar22 = (w) bVar52.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar22);
                                                                    wVar22.e();
                                                                    bVar52.f14208e = null;
                                                                    break;
                                                                }
                                                            default:
                                                                bVar3.g(task2);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            cVar = null;
                            if (cVar == null) {
                            }
                            C1124m c1124m22 = C1207a.f15720a;
                            TaskCompletionSource taskCompletionSource22 = new TaskCompletionSource();
                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource22, c1124m22));
                            task = taskCompletionSource22.getTask();
                            if (!task.isComplete()) {
                            }
                            break;
                        case 2:
                            w wVar = new w(new ArrayList(), c3, 19);
                            b bVar4 = this.f14214b;
                            if (bVar4.f14205b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            bVar4.a("signIn", wVar, null, null, null, null);
                            bVar4.f14205b.startActivityForResult(bVar4.f14206c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj;
                            this.f14214b.c((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new w(new ArrayList(), c3, 20));
                            return;
                        case 4:
                            w wVar2 = new w(new ArrayList(), c3, 21);
                            final b bVar5 = this.f14214b;
                            bVar5.a("signOut", null, wVar2, null, null, null);
                            final int i11 = 0;
                            bVar5.f14206c.signOut().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i11) {
                                        case 0:
                                            b bVar42 = bVar5;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar5;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar5.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            w wVar3 = new w(new ArrayList(), c3, 22);
                            final b bVar6 = this.f14214b;
                            bVar6.a("disconnect", null, wVar3, null, null, null);
                            final int i12 = 1;
                            bVar6.f14206c.d().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i12) {
                                        case 0:
                                            b bVar42 = bVar6;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar6;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar6.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            b bVar7 = this.f14214b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                k Y9 = k.Y(bVar7.f14204a);
                                synchronized (Y9) {
                                    googleSignInAccount2 = (GoogleSignInAccount) Y9.f16022c;
                                }
                                arrayList3.add(0, Boolean.valueOf(googleSignInAccount2 != null));
                            } catch (Throwable th2) {
                                arrayList3 = AbstractC0345a.w(th2);
                            }
                            c3.h(arrayList3);
                            return;
                        case 7:
                            b bVar8 = this.f14214b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            try {
                                bVar8.getClass();
                                try {
                                    AbstractC0909d.a(bVar8.f14204a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e9) {
                                    throw new d("exception", e9.getMessage());
                                }
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0345a.w(th3);
                            }
                            c3.h(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            w wVar4 = new w(arrayList5, c3, 23);
                            b bVar9 = this.f14214b;
                            bVar9.a("requestScopes", null, null, wVar4, null, null);
                            k Y10 = k.Y(bVar9.f14204a);
                            synchronized (Y10) {
                                googleSignInAccount3 = (GoogleSignInAccount) Y10.f16022c;
                            }
                            if (googleSignInAccount3 == null) {
                                bVar9.b("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                HashSet hashSet = new HashSet();
                                Collections.addAll(hashSet, scope);
                                if (!new HashSet(googleSignInAccount3.f9939v).containsAll(hashSet)) {
                                    arrayList6.add(scope);
                                }
                            }
                            Account account3 = null;
                            if (arrayList6.isEmpty()) {
                                Boolean bool = Boolean.TRUE;
                                w wVar5 = (w) bVar9.f14208e.f10779d;
                                Objects.requireNonNull(wVar5);
                                wVar5.f(bool);
                                bVar9.f14208e = null;
                                return;
                            }
                            AbstractActivityC0918A abstractActivityC0918A = bVar9.f14205b;
                            Scope[] scopeArr = (Scope[]) arrayList6.toArray(new Scope[0]);
                            D.h(abstractActivityC0918A, "Please provide a non-null Activity");
                            D.h(scopeArr, "Please provide at least one scope");
                            HashSet hashSet2 = new HashSet();
                            HashMap hashMap = new HashMap();
                            if (scopeArr.length > 0) {
                                hashSet2.add(scopeArr[0]);
                                hashSet2.addAll(Arrays.asList(scopeArr));
                            }
                            String str2 = googleSignInAccount3.f9933c;
                            if (!TextUtils.isEmpty(str2)) {
                                D.g(str2);
                                D.d(str2);
                                account3 = new Account(str2, "com.google");
                            }
                            Account account4 = account3;
                            if (hashSet2.contains(GoogleSignInOptions.f9945C)) {
                                Scope scope2 = GoogleSignInOptions.f9944B;
                                if (hashSet2.contains(scope2)) {
                                    hashSet2.remove(scope2);
                                }
                            }
                            abstractActivityC0918A.startActivityForResult(new C1207a(abstractActivityC0918A, AbstractC0987a.f14248a, new GoogleSignInOptions(3, new ArrayList(hashSet2), account4, false, false, false, null, null, hashMap, null), new Y7.b(5)).c(), 53295);
                            return;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.signIn", (Object) gVar, (Object) null, 16);
        if (bVar != null) {
            final int i11 = 2;
            b11.F(new Z6.b(bVar) { // from class: l7.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f14214b;

                {
                    this.f14214b = bVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x02dd  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0343  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x0347  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x02f3  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    GoogleSignInOptions googleSignInOptions;
                    GoogleSignInAccount googleSignInAccount;
                    r3.c cVar;
                    C0557p c0557p;
                    Task task;
                    GoogleSignInAccount googleSignInAccount2;
                    GoogleSignInAccount googleSignInAccount3;
                    switch (i11) {
                        case 0:
                            b bVar2 = this.f14214b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar2.d((f) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = AbstractC0345a.w(th);
                            }
                            c3.h(arrayList);
                            return;
                        case 1:
                            final b bVar3 = this.f14214b;
                            bVar3.a("signInSilently", new w(new ArrayList(), c3, 18), null, null, null, null);
                            C1207a c1207a = bVar3.f14206c;
                            o asGoogleApiClient = c1207a.asGoogleApiClient();
                            Context applicationContext = c1207a.getApplicationContext();
                            GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) c1207a.getApiOptions();
                            boolean z8 = c1207a.e() == 3;
                            C1439a c1439a = j.f16017a;
                            c1439a.a("silentSignIn()", new Object[0]);
                            c1439a.a("getEligibleSavedSignInResult()", new Object[0]);
                            D.g(googleSignInOptions2);
                            k Y3 = k.Y(applicationContext);
                            synchronized (Y3) {
                                googleSignInOptions = (GoogleSignInOptions) Y3.f16023d;
                            }
                            if (googleSignInOptions != null) {
                                Account account = googleSignInOptions.f9952c;
                                Account account2 = googleSignInOptions2.f9952c;
                                if (account != null ? account.equals(account2) : account2 == null) {
                                    if (!googleSignInOptions2.f9954e && ((!googleSignInOptions2.f9953d || (googleSignInOptions.f9953d && D.j(googleSignInOptions2.f9956t, googleSignInOptions.f9956t))) && new HashSet(googleSignInOptions.h()).containsAll(new HashSet(googleSignInOptions2.h())))) {
                                        k Y8 = k.Y(applicationContext);
                                        synchronized (Y8) {
                                            googleSignInAccount = (GoogleSignInAccount) Y8.f16022c;
                                        }
                                        if (googleSignInAccount != null && System.currentTimeMillis() / 1000 < googleSignInAccount.f9937t - 300) {
                                            cVar = new r3.c(googleSignInAccount, Status.f9974e);
                                            if (cVar == null) {
                                                c1439a.a("Eligible saved sign in result found", new Object[0]);
                                                C0561u c0561u = new C0561u(asGoogleApiClient, 1);
                                                c0561u.setResult(cVar);
                                                c0557p = new C0557p(c0561u);
                                            } else if (z8) {
                                                r3.c cVar2 = new r3.c(null, new Status(4, null, null, null));
                                                C0561u c0561u2 = new C0561u(asGoogleApiClient, 1);
                                                c0561u2.setResult(cVar2);
                                                c0557p = new C0557p(c0561u2);
                                            } else {
                                                c1439a.a("trySilentSignIn()", new Object[0]);
                                                c0557p = new C0557p(((com.google.android.gms.common.api.internal.C) asGoogleApiClient).f9999b.doRead((l) new s3.g(asGoogleApiClient, applicationContext, googleSignInOptions2)));
                                            }
                                            C1124m c1124m22 = C1207a.f15720a;
                                            TaskCompletionSource taskCompletionSource22 = new TaskCompletionSource();
                                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource22, c1124m22));
                                            task = taskCompletionSource22.getTask();
                                            if (!task.isComplete()) {
                                                bVar3.g(task);
                                                return;
                                            } else {
                                                final int i102 = 2;
                                                task.addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                                    public final void onComplete(Task task2) {
                                                        switch (i102) {
                                                            case 0:
                                                                b bVar42 = bVar3;
                                                                bVar42.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar42.b("status", "Failed to signout.");
                                                                    break;
                                                                } else {
                                                                    w wVar32 = (w) bVar42.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar32);
                                                                    wVar32.e();
                                                                    bVar42.f14208e = null;
                                                                    break;
                                                                }
                                                            case 1:
                                                                b bVar52 = bVar3;
                                                                bVar52.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar52.b("status", "Failed to disconnect.");
                                                                    break;
                                                                } else {
                                                                    w wVar22 = (w) bVar52.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar22);
                                                                    wVar22.e();
                                                                    bVar52.f14208e = null;
                                                                    break;
                                                                }
                                                            default:
                                                                bVar3.g(task2);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            cVar = null;
                            if (cVar == null) {
                            }
                            C1124m c1124m222 = C1207a.f15720a;
                            TaskCompletionSource taskCompletionSource222 = new TaskCompletionSource();
                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource222, c1124m222));
                            task = taskCompletionSource222.getTask();
                            if (!task.isComplete()) {
                            }
                            break;
                        case 2:
                            w wVar = new w(new ArrayList(), c3, 19);
                            b bVar4 = this.f14214b;
                            if (bVar4.f14205b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            bVar4.a("signIn", wVar, null, null, null, null);
                            bVar4.f14205b.startActivityForResult(bVar4.f14206c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj;
                            this.f14214b.c((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new w(new ArrayList(), c3, 20));
                            return;
                        case 4:
                            w wVar2 = new w(new ArrayList(), c3, 21);
                            final b bVar5 = this.f14214b;
                            bVar5.a("signOut", null, wVar2, null, null, null);
                            final int i112 = 0;
                            bVar5.f14206c.signOut().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i112) {
                                        case 0:
                                            b bVar42 = bVar5;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar5;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar5.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            w wVar3 = new w(new ArrayList(), c3, 22);
                            final b bVar6 = this.f14214b;
                            bVar6.a("disconnect", null, wVar3, null, null, null);
                            final int i12 = 1;
                            bVar6.f14206c.d().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i12) {
                                        case 0:
                                            b bVar42 = bVar6;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar6;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar6.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            b bVar7 = this.f14214b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                k Y9 = k.Y(bVar7.f14204a);
                                synchronized (Y9) {
                                    googleSignInAccount2 = (GoogleSignInAccount) Y9.f16022c;
                                }
                                arrayList3.add(0, Boolean.valueOf(googleSignInAccount2 != null));
                            } catch (Throwable th2) {
                                arrayList3 = AbstractC0345a.w(th2);
                            }
                            c3.h(arrayList3);
                            return;
                        case 7:
                            b bVar8 = this.f14214b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            try {
                                bVar8.getClass();
                                try {
                                    AbstractC0909d.a(bVar8.f14204a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e9) {
                                    throw new d("exception", e9.getMessage());
                                }
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0345a.w(th3);
                            }
                            c3.h(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            w wVar4 = new w(arrayList5, c3, 23);
                            b bVar9 = this.f14214b;
                            bVar9.a("requestScopes", null, null, wVar4, null, null);
                            k Y10 = k.Y(bVar9.f14204a);
                            synchronized (Y10) {
                                googleSignInAccount3 = (GoogleSignInAccount) Y10.f16022c;
                            }
                            if (googleSignInAccount3 == null) {
                                bVar9.b("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                HashSet hashSet = new HashSet();
                                Collections.addAll(hashSet, scope);
                                if (!new HashSet(googleSignInAccount3.f9939v).containsAll(hashSet)) {
                                    arrayList6.add(scope);
                                }
                            }
                            Account account3 = null;
                            if (arrayList6.isEmpty()) {
                                Boolean bool = Boolean.TRUE;
                                w wVar5 = (w) bVar9.f14208e.f10779d;
                                Objects.requireNonNull(wVar5);
                                wVar5.f(bool);
                                bVar9.f14208e = null;
                                return;
                            }
                            AbstractActivityC0918A abstractActivityC0918A = bVar9.f14205b;
                            Scope[] scopeArr = (Scope[]) arrayList6.toArray(new Scope[0]);
                            D.h(abstractActivityC0918A, "Please provide a non-null Activity");
                            D.h(scopeArr, "Please provide at least one scope");
                            HashSet hashSet2 = new HashSet();
                            HashMap hashMap = new HashMap();
                            if (scopeArr.length > 0) {
                                hashSet2.add(scopeArr[0]);
                                hashSet2.addAll(Arrays.asList(scopeArr));
                            }
                            String str2 = googleSignInAccount3.f9933c;
                            if (!TextUtils.isEmpty(str2)) {
                                D.g(str2);
                                D.d(str2);
                                account3 = new Account(str2, "com.google");
                            }
                            Account account4 = account3;
                            if (hashSet2.contains(GoogleSignInOptions.f9945C)) {
                                Scope scope2 = GoogleSignInOptions.f9944B;
                                if (hashSet2.contains(scope2)) {
                                    hashSet2.remove(scope2);
                                }
                            }
                            abstractActivityC0918A.startActivityForResult(new C1207a(abstractActivityC0918A, AbstractC0987a.f14248a, new GoogleSignInOptions(3, new ArrayList(hashSet2), account4, false, false, false, null, null, hashMap, null), new Y7.b(5)).c(), 53295);
                            return;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        B b12 = new B((Object) fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.getAccessToken", (Object) gVar, (Object) h9, 16);
        if (bVar != null) {
            final int i12 = 3;
            b12.F(new Z6.b(bVar) { // from class: l7.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f14214b;

                {
                    this.f14214b = bVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x02dd  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0343  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x0347  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x02f3  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    GoogleSignInOptions googleSignInOptions;
                    GoogleSignInAccount googleSignInAccount;
                    r3.c cVar;
                    C0557p c0557p;
                    Task task;
                    GoogleSignInAccount googleSignInAccount2;
                    GoogleSignInAccount googleSignInAccount3;
                    switch (i12) {
                        case 0:
                            b bVar2 = this.f14214b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar2.d((f) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = AbstractC0345a.w(th);
                            }
                            c3.h(arrayList);
                            return;
                        case 1:
                            final b bVar3 = this.f14214b;
                            bVar3.a("signInSilently", new w(new ArrayList(), c3, 18), null, null, null, null);
                            C1207a c1207a = bVar3.f14206c;
                            o asGoogleApiClient = c1207a.asGoogleApiClient();
                            Context applicationContext = c1207a.getApplicationContext();
                            GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) c1207a.getApiOptions();
                            boolean z8 = c1207a.e() == 3;
                            C1439a c1439a = j.f16017a;
                            c1439a.a("silentSignIn()", new Object[0]);
                            c1439a.a("getEligibleSavedSignInResult()", new Object[0]);
                            D.g(googleSignInOptions2);
                            k Y3 = k.Y(applicationContext);
                            synchronized (Y3) {
                                googleSignInOptions = (GoogleSignInOptions) Y3.f16023d;
                            }
                            if (googleSignInOptions != null) {
                                Account account = googleSignInOptions.f9952c;
                                Account account2 = googleSignInOptions2.f9952c;
                                if (account != null ? account.equals(account2) : account2 == null) {
                                    if (!googleSignInOptions2.f9954e && ((!googleSignInOptions2.f9953d || (googleSignInOptions.f9953d && D.j(googleSignInOptions2.f9956t, googleSignInOptions.f9956t))) && new HashSet(googleSignInOptions.h()).containsAll(new HashSet(googleSignInOptions2.h())))) {
                                        k Y8 = k.Y(applicationContext);
                                        synchronized (Y8) {
                                            googleSignInAccount = (GoogleSignInAccount) Y8.f16022c;
                                        }
                                        if (googleSignInAccount != null && System.currentTimeMillis() / 1000 < googleSignInAccount.f9937t - 300) {
                                            cVar = new r3.c(googleSignInAccount, Status.f9974e);
                                            if (cVar == null) {
                                                c1439a.a("Eligible saved sign in result found", new Object[0]);
                                                C0561u c0561u = new C0561u(asGoogleApiClient, 1);
                                                c0561u.setResult(cVar);
                                                c0557p = new C0557p(c0561u);
                                            } else if (z8) {
                                                r3.c cVar2 = new r3.c(null, new Status(4, null, null, null));
                                                C0561u c0561u2 = new C0561u(asGoogleApiClient, 1);
                                                c0561u2.setResult(cVar2);
                                                c0557p = new C0557p(c0561u2);
                                            } else {
                                                c1439a.a("trySilentSignIn()", new Object[0]);
                                                c0557p = new C0557p(((com.google.android.gms.common.api.internal.C) asGoogleApiClient).f9999b.doRead((l) new s3.g(asGoogleApiClient, applicationContext, googleSignInOptions2)));
                                            }
                                            C1124m c1124m222 = C1207a.f15720a;
                                            TaskCompletionSource taskCompletionSource222 = new TaskCompletionSource();
                                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource222, c1124m222));
                                            task = taskCompletionSource222.getTask();
                                            if (!task.isComplete()) {
                                                bVar3.g(task);
                                                return;
                                            } else {
                                                final int i102 = 2;
                                                task.addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                                    public final void onComplete(Task task2) {
                                                        switch (i102) {
                                                            case 0:
                                                                b bVar42 = bVar3;
                                                                bVar42.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar42.b("status", "Failed to signout.");
                                                                    break;
                                                                } else {
                                                                    w wVar32 = (w) bVar42.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar32);
                                                                    wVar32.e();
                                                                    bVar42.f14208e = null;
                                                                    break;
                                                                }
                                                            case 1:
                                                                b bVar52 = bVar3;
                                                                bVar52.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar52.b("status", "Failed to disconnect.");
                                                                    break;
                                                                } else {
                                                                    w wVar22 = (w) bVar52.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar22);
                                                                    wVar22.e();
                                                                    bVar52.f14208e = null;
                                                                    break;
                                                                }
                                                            default:
                                                                bVar3.g(task2);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            cVar = null;
                            if (cVar == null) {
                            }
                            C1124m c1124m2222 = C1207a.f15720a;
                            TaskCompletionSource taskCompletionSource2222 = new TaskCompletionSource();
                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource2222, c1124m2222));
                            task = taskCompletionSource2222.getTask();
                            if (!task.isComplete()) {
                            }
                            break;
                        case 2:
                            w wVar = new w(new ArrayList(), c3, 19);
                            b bVar4 = this.f14214b;
                            if (bVar4.f14205b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            bVar4.a("signIn", wVar, null, null, null, null);
                            bVar4.f14205b.startActivityForResult(bVar4.f14206c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj;
                            this.f14214b.c((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new w(new ArrayList(), c3, 20));
                            return;
                        case 4:
                            w wVar2 = new w(new ArrayList(), c3, 21);
                            final b bVar5 = this.f14214b;
                            bVar5.a("signOut", null, wVar2, null, null, null);
                            final int i112 = 0;
                            bVar5.f14206c.signOut().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i112) {
                                        case 0:
                                            b bVar42 = bVar5;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar5;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar5.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            w wVar3 = new w(new ArrayList(), c3, 22);
                            final b bVar6 = this.f14214b;
                            bVar6.a("disconnect", null, wVar3, null, null, null);
                            final int i122 = 1;
                            bVar6.f14206c.d().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i122) {
                                        case 0:
                                            b bVar42 = bVar6;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar6;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar6.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            b bVar7 = this.f14214b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                k Y9 = k.Y(bVar7.f14204a);
                                synchronized (Y9) {
                                    googleSignInAccount2 = (GoogleSignInAccount) Y9.f16022c;
                                }
                                arrayList3.add(0, Boolean.valueOf(googleSignInAccount2 != null));
                            } catch (Throwable th2) {
                                arrayList3 = AbstractC0345a.w(th2);
                            }
                            c3.h(arrayList3);
                            return;
                        case 7:
                            b bVar8 = this.f14214b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            try {
                                bVar8.getClass();
                                try {
                                    AbstractC0909d.a(bVar8.f14204a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e9) {
                                    throw new d("exception", e9.getMessage());
                                }
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0345a.w(th3);
                            }
                            c3.h(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            w wVar4 = new w(arrayList5, c3, 23);
                            b bVar9 = this.f14214b;
                            bVar9.a("requestScopes", null, null, wVar4, null, null);
                            k Y10 = k.Y(bVar9.f14204a);
                            synchronized (Y10) {
                                googleSignInAccount3 = (GoogleSignInAccount) Y10.f16022c;
                            }
                            if (googleSignInAccount3 == null) {
                                bVar9.b("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                HashSet hashSet = new HashSet();
                                Collections.addAll(hashSet, scope);
                                if (!new HashSet(googleSignInAccount3.f9939v).containsAll(hashSet)) {
                                    arrayList6.add(scope);
                                }
                            }
                            Account account3 = null;
                            if (arrayList6.isEmpty()) {
                                Boolean bool = Boolean.TRUE;
                                w wVar5 = (w) bVar9.f14208e.f10779d;
                                Objects.requireNonNull(wVar5);
                                wVar5.f(bool);
                                bVar9.f14208e = null;
                                return;
                            }
                            AbstractActivityC0918A abstractActivityC0918A = bVar9.f14205b;
                            Scope[] scopeArr = (Scope[]) arrayList6.toArray(new Scope[0]);
                            D.h(abstractActivityC0918A, "Please provide a non-null Activity");
                            D.h(scopeArr, "Please provide at least one scope");
                            HashSet hashSet2 = new HashSet();
                            HashMap hashMap = new HashMap();
                            if (scopeArr.length > 0) {
                                hashSet2.add(scopeArr[0]);
                                hashSet2.addAll(Arrays.asList(scopeArr));
                            }
                            String str2 = googleSignInAccount3.f9933c;
                            if (!TextUtils.isEmpty(str2)) {
                                D.g(str2);
                                D.d(str2);
                                account3 = new Account(str2, "com.google");
                            }
                            Account account4 = account3;
                            if (hashSet2.contains(GoogleSignInOptions.f9945C)) {
                                Scope scope2 = GoogleSignInOptions.f9944B;
                                if (hashSet2.contains(scope2)) {
                                    hashSet2.remove(scope2);
                                }
                            }
                            abstractActivityC0918A.startActivityForResult(new C1207a(abstractActivityC0918A, AbstractC0987a.f14248a, new GoogleSignInOptions(3, new ArrayList(hashSet2), account4, false, false, false, null, null, hashMap, null), new Y7.b(5)).c(), 53295);
                            return;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        B b13 = new B((Object) fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.signOut", (Object) gVar, (Object) null, 16);
        if (bVar != null) {
            final int i13 = 4;
            b13.F(new Z6.b(bVar) { // from class: l7.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f14214b;

                {
                    this.f14214b = bVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x02dd  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0343  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x0347  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x02f3  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    GoogleSignInOptions googleSignInOptions;
                    GoogleSignInAccount googleSignInAccount;
                    r3.c cVar;
                    C0557p c0557p;
                    Task task;
                    GoogleSignInAccount googleSignInAccount2;
                    GoogleSignInAccount googleSignInAccount3;
                    switch (i13) {
                        case 0:
                            b bVar2 = this.f14214b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar2.d((f) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = AbstractC0345a.w(th);
                            }
                            c3.h(arrayList);
                            return;
                        case 1:
                            final b bVar3 = this.f14214b;
                            bVar3.a("signInSilently", new w(new ArrayList(), c3, 18), null, null, null, null);
                            C1207a c1207a = bVar3.f14206c;
                            o asGoogleApiClient = c1207a.asGoogleApiClient();
                            Context applicationContext = c1207a.getApplicationContext();
                            GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) c1207a.getApiOptions();
                            boolean z8 = c1207a.e() == 3;
                            C1439a c1439a = j.f16017a;
                            c1439a.a("silentSignIn()", new Object[0]);
                            c1439a.a("getEligibleSavedSignInResult()", new Object[0]);
                            D.g(googleSignInOptions2);
                            k Y3 = k.Y(applicationContext);
                            synchronized (Y3) {
                                googleSignInOptions = (GoogleSignInOptions) Y3.f16023d;
                            }
                            if (googleSignInOptions != null) {
                                Account account = googleSignInOptions.f9952c;
                                Account account2 = googleSignInOptions2.f9952c;
                                if (account != null ? account.equals(account2) : account2 == null) {
                                    if (!googleSignInOptions2.f9954e && ((!googleSignInOptions2.f9953d || (googleSignInOptions.f9953d && D.j(googleSignInOptions2.f9956t, googleSignInOptions.f9956t))) && new HashSet(googleSignInOptions.h()).containsAll(new HashSet(googleSignInOptions2.h())))) {
                                        k Y8 = k.Y(applicationContext);
                                        synchronized (Y8) {
                                            googleSignInAccount = (GoogleSignInAccount) Y8.f16022c;
                                        }
                                        if (googleSignInAccount != null && System.currentTimeMillis() / 1000 < googleSignInAccount.f9937t - 300) {
                                            cVar = new r3.c(googleSignInAccount, Status.f9974e);
                                            if (cVar == null) {
                                                c1439a.a("Eligible saved sign in result found", new Object[0]);
                                                C0561u c0561u = new C0561u(asGoogleApiClient, 1);
                                                c0561u.setResult(cVar);
                                                c0557p = new C0557p(c0561u);
                                            } else if (z8) {
                                                r3.c cVar2 = new r3.c(null, new Status(4, null, null, null));
                                                C0561u c0561u2 = new C0561u(asGoogleApiClient, 1);
                                                c0561u2.setResult(cVar2);
                                                c0557p = new C0557p(c0561u2);
                                            } else {
                                                c1439a.a("trySilentSignIn()", new Object[0]);
                                                c0557p = new C0557p(((com.google.android.gms.common.api.internal.C) asGoogleApiClient).f9999b.doRead((l) new s3.g(asGoogleApiClient, applicationContext, googleSignInOptions2)));
                                            }
                                            C1124m c1124m2222 = C1207a.f15720a;
                                            TaskCompletionSource taskCompletionSource2222 = new TaskCompletionSource();
                                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource2222, c1124m2222));
                                            task = taskCompletionSource2222.getTask();
                                            if (!task.isComplete()) {
                                                bVar3.g(task);
                                                return;
                                            } else {
                                                final int i102 = 2;
                                                task.addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                                    public final void onComplete(Task task2) {
                                                        switch (i102) {
                                                            case 0:
                                                                b bVar42 = bVar3;
                                                                bVar42.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar42.b("status", "Failed to signout.");
                                                                    break;
                                                                } else {
                                                                    w wVar32 = (w) bVar42.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar32);
                                                                    wVar32.e();
                                                                    bVar42.f14208e = null;
                                                                    break;
                                                                }
                                                            case 1:
                                                                b bVar52 = bVar3;
                                                                bVar52.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar52.b("status", "Failed to disconnect.");
                                                                    break;
                                                                } else {
                                                                    w wVar22 = (w) bVar52.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar22);
                                                                    wVar22.e();
                                                                    bVar52.f14208e = null;
                                                                    break;
                                                                }
                                                            default:
                                                                bVar3.g(task2);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            cVar = null;
                            if (cVar == null) {
                            }
                            C1124m c1124m22222 = C1207a.f15720a;
                            TaskCompletionSource taskCompletionSource22222 = new TaskCompletionSource();
                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource22222, c1124m22222));
                            task = taskCompletionSource22222.getTask();
                            if (!task.isComplete()) {
                            }
                            break;
                        case 2:
                            w wVar = new w(new ArrayList(), c3, 19);
                            b bVar4 = this.f14214b;
                            if (bVar4.f14205b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            bVar4.a("signIn", wVar, null, null, null, null);
                            bVar4.f14205b.startActivityForResult(bVar4.f14206c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj;
                            this.f14214b.c((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new w(new ArrayList(), c3, 20));
                            return;
                        case 4:
                            w wVar2 = new w(new ArrayList(), c3, 21);
                            final b bVar5 = this.f14214b;
                            bVar5.a("signOut", null, wVar2, null, null, null);
                            final int i112 = 0;
                            bVar5.f14206c.signOut().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i112) {
                                        case 0:
                                            b bVar42 = bVar5;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar5;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar5.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            w wVar3 = new w(new ArrayList(), c3, 22);
                            final b bVar6 = this.f14214b;
                            bVar6.a("disconnect", null, wVar3, null, null, null);
                            final int i122 = 1;
                            bVar6.f14206c.d().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i122) {
                                        case 0:
                                            b bVar42 = bVar6;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar6;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar6.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            b bVar7 = this.f14214b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                k Y9 = k.Y(bVar7.f14204a);
                                synchronized (Y9) {
                                    googleSignInAccount2 = (GoogleSignInAccount) Y9.f16022c;
                                }
                                arrayList3.add(0, Boolean.valueOf(googleSignInAccount2 != null));
                            } catch (Throwable th2) {
                                arrayList3 = AbstractC0345a.w(th2);
                            }
                            c3.h(arrayList3);
                            return;
                        case 7:
                            b bVar8 = this.f14214b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            try {
                                bVar8.getClass();
                                try {
                                    AbstractC0909d.a(bVar8.f14204a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e9) {
                                    throw new d("exception", e9.getMessage());
                                }
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0345a.w(th3);
                            }
                            c3.h(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            w wVar4 = new w(arrayList5, c3, 23);
                            b bVar9 = this.f14214b;
                            bVar9.a("requestScopes", null, null, wVar4, null, null);
                            k Y10 = k.Y(bVar9.f14204a);
                            synchronized (Y10) {
                                googleSignInAccount3 = (GoogleSignInAccount) Y10.f16022c;
                            }
                            if (googleSignInAccount3 == null) {
                                bVar9.b("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                HashSet hashSet = new HashSet();
                                Collections.addAll(hashSet, scope);
                                if (!new HashSet(googleSignInAccount3.f9939v).containsAll(hashSet)) {
                                    arrayList6.add(scope);
                                }
                            }
                            Account account3 = null;
                            if (arrayList6.isEmpty()) {
                                Boolean bool = Boolean.TRUE;
                                w wVar5 = (w) bVar9.f14208e.f10779d;
                                Objects.requireNonNull(wVar5);
                                wVar5.f(bool);
                                bVar9.f14208e = null;
                                return;
                            }
                            AbstractActivityC0918A abstractActivityC0918A = bVar9.f14205b;
                            Scope[] scopeArr = (Scope[]) arrayList6.toArray(new Scope[0]);
                            D.h(abstractActivityC0918A, "Please provide a non-null Activity");
                            D.h(scopeArr, "Please provide at least one scope");
                            HashSet hashSet2 = new HashSet();
                            HashMap hashMap = new HashMap();
                            if (scopeArr.length > 0) {
                                hashSet2.add(scopeArr[0]);
                                hashSet2.addAll(Arrays.asList(scopeArr));
                            }
                            String str2 = googleSignInAccount3.f9933c;
                            if (!TextUtils.isEmpty(str2)) {
                                D.g(str2);
                                D.d(str2);
                                account3 = new Account(str2, "com.google");
                            }
                            Account account4 = account3;
                            if (hashSet2.contains(GoogleSignInOptions.f9945C)) {
                                Scope scope2 = GoogleSignInOptions.f9944B;
                                if (hashSet2.contains(scope2)) {
                                    hashSet2.remove(scope2);
                                }
                            }
                            abstractActivityC0918A.startActivityForResult(new C1207a(abstractActivityC0918A, AbstractC0987a.f14248a, new GoogleSignInOptions(3, new ArrayList(hashSet2), account4, false, false, false, null, null, hashMap, null), new Y7.b(5)).c(), 53295);
                            return;
                    }
                }
            });
        } else {
            b13.F(null);
        }
        B b14 = new B((Object) fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.disconnect", (Object) gVar, (Object) null, 16);
        if (bVar != null) {
            final int i14 = 5;
            b14.F(new Z6.b(bVar) { // from class: l7.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f14214b;

                {
                    this.f14214b = bVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x02dd  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0343  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x0347  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x02f3  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    GoogleSignInOptions googleSignInOptions;
                    GoogleSignInAccount googleSignInAccount;
                    r3.c cVar;
                    C0557p c0557p;
                    Task task;
                    GoogleSignInAccount googleSignInAccount2;
                    GoogleSignInAccount googleSignInAccount3;
                    switch (i14) {
                        case 0:
                            b bVar2 = this.f14214b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar2.d((f) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = AbstractC0345a.w(th);
                            }
                            c3.h(arrayList);
                            return;
                        case 1:
                            final b bVar3 = this.f14214b;
                            bVar3.a("signInSilently", new w(new ArrayList(), c3, 18), null, null, null, null);
                            C1207a c1207a = bVar3.f14206c;
                            o asGoogleApiClient = c1207a.asGoogleApiClient();
                            Context applicationContext = c1207a.getApplicationContext();
                            GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) c1207a.getApiOptions();
                            boolean z8 = c1207a.e() == 3;
                            C1439a c1439a = j.f16017a;
                            c1439a.a("silentSignIn()", new Object[0]);
                            c1439a.a("getEligibleSavedSignInResult()", new Object[0]);
                            D.g(googleSignInOptions2);
                            k Y3 = k.Y(applicationContext);
                            synchronized (Y3) {
                                googleSignInOptions = (GoogleSignInOptions) Y3.f16023d;
                            }
                            if (googleSignInOptions != null) {
                                Account account = googleSignInOptions.f9952c;
                                Account account2 = googleSignInOptions2.f9952c;
                                if (account != null ? account.equals(account2) : account2 == null) {
                                    if (!googleSignInOptions2.f9954e && ((!googleSignInOptions2.f9953d || (googleSignInOptions.f9953d && D.j(googleSignInOptions2.f9956t, googleSignInOptions.f9956t))) && new HashSet(googleSignInOptions.h()).containsAll(new HashSet(googleSignInOptions2.h())))) {
                                        k Y8 = k.Y(applicationContext);
                                        synchronized (Y8) {
                                            googleSignInAccount = (GoogleSignInAccount) Y8.f16022c;
                                        }
                                        if (googleSignInAccount != null && System.currentTimeMillis() / 1000 < googleSignInAccount.f9937t - 300) {
                                            cVar = new r3.c(googleSignInAccount, Status.f9974e);
                                            if (cVar == null) {
                                                c1439a.a("Eligible saved sign in result found", new Object[0]);
                                                C0561u c0561u = new C0561u(asGoogleApiClient, 1);
                                                c0561u.setResult(cVar);
                                                c0557p = new C0557p(c0561u);
                                            } else if (z8) {
                                                r3.c cVar2 = new r3.c(null, new Status(4, null, null, null));
                                                C0561u c0561u2 = new C0561u(asGoogleApiClient, 1);
                                                c0561u2.setResult(cVar2);
                                                c0557p = new C0557p(c0561u2);
                                            } else {
                                                c1439a.a("trySilentSignIn()", new Object[0]);
                                                c0557p = new C0557p(((com.google.android.gms.common.api.internal.C) asGoogleApiClient).f9999b.doRead((l) new s3.g(asGoogleApiClient, applicationContext, googleSignInOptions2)));
                                            }
                                            C1124m c1124m22222 = C1207a.f15720a;
                                            TaskCompletionSource taskCompletionSource22222 = new TaskCompletionSource();
                                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource22222, c1124m22222));
                                            task = taskCompletionSource22222.getTask();
                                            if (!task.isComplete()) {
                                                bVar3.g(task);
                                                return;
                                            } else {
                                                final int i102 = 2;
                                                task.addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                                    public final void onComplete(Task task2) {
                                                        switch (i102) {
                                                            case 0:
                                                                b bVar42 = bVar3;
                                                                bVar42.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar42.b("status", "Failed to signout.");
                                                                    break;
                                                                } else {
                                                                    w wVar32 = (w) bVar42.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar32);
                                                                    wVar32.e();
                                                                    bVar42.f14208e = null;
                                                                    break;
                                                                }
                                                            case 1:
                                                                b bVar52 = bVar3;
                                                                bVar52.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar52.b("status", "Failed to disconnect.");
                                                                    break;
                                                                } else {
                                                                    w wVar22 = (w) bVar52.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar22);
                                                                    wVar22.e();
                                                                    bVar52.f14208e = null;
                                                                    break;
                                                                }
                                                            default:
                                                                bVar3.g(task2);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            cVar = null;
                            if (cVar == null) {
                            }
                            C1124m c1124m222222 = C1207a.f15720a;
                            TaskCompletionSource taskCompletionSource222222 = new TaskCompletionSource();
                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource222222, c1124m222222));
                            task = taskCompletionSource222222.getTask();
                            if (!task.isComplete()) {
                            }
                            break;
                        case 2:
                            w wVar = new w(new ArrayList(), c3, 19);
                            b bVar4 = this.f14214b;
                            if (bVar4.f14205b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            bVar4.a("signIn", wVar, null, null, null, null);
                            bVar4.f14205b.startActivityForResult(bVar4.f14206c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj;
                            this.f14214b.c((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new w(new ArrayList(), c3, 20));
                            return;
                        case 4:
                            w wVar2 = new w(new ArrayList(), c3, 21);
                            final b bVar5 = this.f14214b;
                            bVar5.a("signOut", null, wVar2, null, null, null);
                            final int i112 = 0;
                            bVar5.f14206c.signOut().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i112) {
                                        case 0:
                                            b bVar42 = bVar5;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar5;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar5.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            w wVar3 = new w(new ArrayList(), c3, 22);
                            final b bVar6 = this.f14214b;
                            bVar6.a("disconnect", null, wVar3, null, null, null);
                            final int i122 = 1;
                            bVar6.f14206c.d().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i122) {
                                        case 0:
                                            b bVar42 = bVar6;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar6;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar6.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            b bVar7 = this.f14214b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                k Y9 = k.Y(bVar7.f14204a);
                                synchronized (Y9) {
                                    googleSignInAccount2 = (GoogleSignInAccount) Y9.f16022c;
                                }
                                arrayList3.add(0, Boolean.valueOf(googleSignInAccount2 != null));
                            } catch (Throwable th2) {
                                arrayList3 = AbstractC0345a.w(th2);
                            }
                            c3.h(arrayList3);
                            return;
                        case 7:
                            b bVar8 = this.f14214b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            try {
                                bVar8.getClass();
                                try {
                                    AbstractC0909d.a(bVar8.f14204a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e9) {
                                    throw new d("exception", e9.getMessage());
                                }
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0345a.w(th3);
                            }
                            c3.h(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            w wVar4 = new w(arrayList5, c3, 23);
                            b bVar9 = this.f14214b;
                            bVar9.a("requestScopes", null, null, wVar4, null, null);
                            k Y10 = k.Y(bVar9.f14204a);
                            synchronized (Y10) {
                                googleSignInAccount3 = (GoogleSignInAccount) Y10.f16022c;
                            }
                            if (googleSignInAccount3 == null) {
                                bVar9.b("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                HashSet hashSet = new HashSet();
                                Collections.addAll(hashSet, scope);
                                if (!new HashSet(googleSignInAccount3.f9939v).containsAll(hashSet)) {
                                    arrayList6.add(scope);
                                }
                            }
                            Account account3 = null;
                            if (arrayList6.isEmpty()) {
                                Boolean bool = Boolean.TRUE;
                                w wVar5 = (w) bVar9.f14208e.f10779d;
                                Objects.requireNonNull(wVar5);
                                wVar5.f(bool);
                                bVar9.f14208e = null;
                                return;
                            }
                            AbstractActivityC0918A abstractActivityC0918A = bVar9.f14205b;
                            Scope[] scopeArr = (Scope[]) arrayList6.toArray(new Scope[0]);
                            D.h(abstractActivityC0918A, "Please provide a non-null Activity");
                            D.h(scopeArr, "Please provide at least one scope");
                            HashSet hashSet2 = new HashSet();
                            HashMap hashMap = new HashMap();
                            if (scopeArr.length > 0) {
                                hashSet2.add(scopeArr[0]);
                                hashSet2.addAll(Arrays.asList(scopeArr));
                            }
                            String str2 = googleSignInAccount3.f9933c;
                            if (!TextUtils.isEmpty(str2)) {
                                D.g(str2);
                                D.d(str2);
                                account3 = new Account(str2, "com.google");
                            }
                            Account account4 = account3;
                            if (hashSet2.contains(GoogleSignInOptions.f9945C)) {
                                Scope scope2 = GoogleSignInOptions.f9944B;
                                if (hashSet2.contains(scope2)) {
                                    hashSet2.remove(scope2);
                                }
                            }
                            abstractActivityC0918A.startActivityForResult(new C1207a(abstractActivityC0918A, AbstractC0987a.f14248a, new GoogleSignInOptions(3, new ArrayList(hashSet2), account4, false, false, false, null, null, hashMap, null), new Y7.b(5)).c(), 53295);
                            return;
                    }
                }
            });
        } else {
            b14.F(null);
        }
        B b15 = new B((Object) fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.isSignedIn", (Object) gVar, (Object) null, 16);
        if (bVar != null) {
            final int i15 = 6;
            b15.F(new Z6.b(bVar) { // from class: l7.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f14214b;

                {
                    this.f14214b = bVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x02dd  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0343  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x0347  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x02f3  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    GoogleSignInOptions googleSignInOptions;
                    GoogleSignInAccount googleSignInAccount;
                    r3.c cVar;
                    C0557p c0557p;
                    Task task;
                    GoogleSignInAccount googleSignInAccount2;
                    GoogleSignInAccount googleSignInAccount3;
                    switch (i15) {
                        case 0:
                            b bVar2 = this.f14214b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar2.d((f) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = AbstractC0345a.w(th);
                            }
                            c3.h(arrayList);
                            return;
                        case 1:
                            final b bVar3 = this.f14214b;
                            bVar3.a("signInSilently", new w(new ArrayList(), c3, 18), null, null, null, null);
                            C1207a c1207a = bVar3.f14206c;
                            o asGoogleApiClient = c1207a.asGoogleApiClient();
                            Context applicationContext = c1207a.getApplicationContext();
                            GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) c1207a.getApiOptions();
                            boolean z8 = c1207a.e() == 3;
                            C1439a c1439a = j.f16017a;
                            c1439a.a("silentSignIn()", new Object[0]);
                            c1439a.a("getEligibleSavedSignInResult()", new Object[0]);
                            D.g(googleSignInOptions2);
                            k Y3 = k.Y(applicationContext);
                            synchronized (Y3) {
                                googleSignInOptions = (GoogleSignInOptions) Y3.f16023d;
                            }
                            if (googleSignInOptions != null) {
                                Account account = googleSignInOptions.f9952c;
                                Account account2 = googleSignInOptions2.f9952c;
                                if (account != null ? account.equals(account2) : account2 == null) {
                                    if (!googleSignInOptions2.f9954e && ((!googleSignInOptions2.f9953d || (googleSignInOptions.f9953d && D.j(googleSignInOptions2.f9956t, googleSignInOptions.f9956t))) && new HashSet(googleSignInOptions.h()).containsAll(new HashSet(googleSignInOptions2.h())))) {
                                        k Y8 = k.Y(applicationContext);
                                        synchronized (Y8) {
                                            googleSignInAccount = (GoogleSignInAccount) Y8.f16022c;
                                        }
                                        if (googleSignInAccount != null && System.currentTimeMillis() / 1000 < googleSignInAccount.f9937t - 300) {
                                            cVar = new r3.c(googleSignInAccount, Status.f9974e);
                                            if (cVar == null) {
                                                c1439a.a("Eligible saved sign in result found", new Object[0]);
                                                C0561u c0561u = new C0561u(asGoogleApiClient, 1);
                                                c0561u.setResult(cVar);
                                                c0557p = new C0557p(c0561u);
                                            } else if (z8) {
                                                r3.c cVar2 = new r3.c(null, new Status(4, null, null, null));
                                                C0561u c0561u2 = new C0561u(asGoogleApiClient, 1);
                                                c0561u2.setResult(cVar2);
                                                c0557p = new C0557p(c0561u2);
                                            } else {
                                                c1439a.a("trySilentSignIn()", new Object[0]);
                                                c0557p = new C0557p(((com.google.android.gms.common.api.internal.C) asGoogleApiClient).f9999b.doRead((l) new s3.g(asGoogleApiClient, applicationContext, googleSignInOptions2)));
                                            }
                                            C1124m c1124m222222 = C1207a.f15720a;
                                            TaskCompletionSource taskCompletionSource222222 = new TaskCompletionSource();
                                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource222222, c1124m222222));
                                            task = taskCompletionSource222222.getTask();
                                            if (!task.isComplete()) {
                                                bVar3.g(task);
                                                return;
                                            } else {
                                                final int i102 = 2;
                                                task.addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                                    public final void onComplete(Task task2) {
                                                        switch (i102) {
                                                            case 0:
                                                                b bVar42 = bVar3;
                                                                bVar42.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar42.b("status", "Failed to signout.");
                                                                    break;
                                                                } else {
                                                                    w wVar32 = (w) bVar42.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar32);
                                                                    wVar32.e();
                                                                    bVar42.f14208e = null;
                                                                    break;
                                                                }
                                                            case 1:
                                                                b bVar52 = bVar3;
                                                                bVar52.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar52.b("status", "Failed to disconnect.");
                                                                    break;
                                                                } else {
                                                                    w wVar22 = (w) bVar52.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar22);
                                                                    wVar22.e();
                                                                    bVar52.f14208e = null;
                                                                    break;
                                                                }
                                                            default:
                                                                bVar3.g(task2);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            cVar = null;
                            if (cVar == null) {
                            }
                            C1124m c1124m2222222 = C1207a.f15720a;
                            TaskCompletionSource taskCompletionSource2222222 = new TaskCompletionSource();
                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource2222222, c1124m2222222));
                            task = taskCompletionSource2222222.getTask();
                            if (!task.isComplete()) {
                            }
                            break;
                        case 2:
                            w wVar = new w(new ArrayList(), c3, 19);
                            b bVar4 = this.f14214b;
                            if (bVar4.f14205b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            bVar4.a("signIn", wVar, null, null, null, null);
                            bVar4.f14205b.startActivityForResult(bVar4.f14206c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj;
                            this.f14214b.c((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new w(new ArrayList(), c3, 20));
                            return;
                        case 4:
                            w wVar2 = new w(new ArrayList(), c3, 21);
                            final b bVar5 = this.f14214b;
                            bVar5.a("signOut", null, wVar2, null, null, null);
                            final int i112 = 0;
                            bVar5.f14206c.signOut().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i112) {
                                        case 0:
                                            b bVar42 = bVar5;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar5;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar5.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            w wVar3 = new w(new ArrayList(), c3, 22);
                            final b bVar6 = this.f14214b;
                            bVar6.a("disconnect", null, wVar3, null, null, null);
                            final int i122 = 1;
                            bVar6.f14206c.d().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i122) {
                                        case 0:
                                            b bVar42 = bVar6;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar6;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar6.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            b bVar7 = this.f14214b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                k Y9 = k.Y(bVar7.f14204a);
                                synchronized (Y9) {
                                    googleSignInAccount2 = (GoogleSignInAccount) Y9.f16022c;
                                }
                                arrayList3.add(0, Boolean.valueOf(googleSignInAccount2 != null));
                            } catch (Throwable th2) {
                                arrayList3 = AbstractC0345a.w(th2);
                            }
                            c3.h(arrayList3);
                            return;
                        case 7:
                            b bVar8 = this.f14214b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            try {
                                bVar8.getClass();
                                try {
                                    AbstractC0909d.a(bVar8.f14204a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e9) {
                                    throw new d("exception", e9.getMessage());
                                }
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0345a.w(th3);
                            }
                            c3.h(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            w wVar4 = new w(arrayList5, c3, 23);
                            b bVar9 = this.f14214b;
                            bVar9.a("requestScopes", null, null, wVar4, null, null);
                            k Y10 = k.Y(bVar9.f14204a);
                            synchronized (Y10) {
                                googleSignInAccount3 = (GoogleSignInAccount) Y10.f16022c;
                            }
                            if (googleSignInAccount3 == null) {
                                bVar9.b("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                HashSet hashSet = new HashSet();
                                Collections.addAll(hashSet, scope);
                                if (!new HashSet(googleSignInAccount3.f9939v).containsAll(hashSet)) {
                                    arrayList6.add(scope);
                                }
                            }
                            Account account3 = null;
                            if (arrayList6.isEmpty()) {
                                Boolean bool = Boolean.TRUE;
                                w wVar5 = (w) bVar9.f14208e.f10779d;
                                Objects.requireNonNull(wVar5);
                                wVar5.f(bool);
                                bVar9.f14208e = null;
                                return;
                            }
                            AbstractActivityC0918A abstractActivityC0918A = bVar9.f14205b;
                            Scope[] scopeArr = (Scope[]) arrayList6.toArray(new Scope[0]);
                            D.h(abstractActivityC0918A, "Please provide a non-null Activity");
                            D.h(scopeArr, "Please provide at least one scope");
                            HashSet hashSet2 = new HashSet();
                            HashMap hashMap = new HashMap();
                            if (scopeArr.length > 0) {
                                hashSet2.add(scopeArr[0]);
                                hashSet2.addAll(Arrays.asList(scopeArr));
                            }
                            String str2 = googleSignInAccount3.f9933c;
                            if (!TextUtils.isEmpty(str2)) {
                                D.g(str2);
                                D.d(str2);
                                account3 = new Account(str2, "com.google");
                            }
                            Account account4 = account3;
                            if (hashSet2.contains(GoogleSignInOptions.f9945C)) {
                                Scope scope2 = GoogleSignInOptions.f9944B;
                                if (hashSet2.contains(scope2)) {
                                    hashSet2.remove(scope2);
                                }
                            }
                            abstractActivityC0918A.startActivityForResult(new C1207a(abstractActivityC0918A, AbstractC0987a.f14248a, new GoogleSignInOptions(3, new ArrayList(hashSet2), account4, false, false, false, null, null, hashMap, null), new Y7.b(5)).c(), 53295);
                            return;
                    }
                }
            });
        } else {
            b15.F(null);
        }
        B b16 = new B((Object) fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.clearAuthCache", (Object) gVar, (Object) h9, 16);
        if (bVar != null) {
            final int i16 = 7;
            b16.F(new Z6.b(bVar) { // from class: l7.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f14214b;

                {
                    this.f14214b = bVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x02dd  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0343  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x0347  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x02f3  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    GoogleSignInOptions googleSignInOptions;
                    GoogleSignInAccount googleSignInAccount;
                    r3.c cVar;
                    C0557p c0557p;
                    Task task;
                    GoogleSignInAccount googleSignInAccount2;
                    GoogleSignInAccount googleSignInAccount3;
                    switch (i16) {
                        case 0:
                            b bVar2 = this.f14214b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar2.d((f) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = AbstractC0345a.w(th);
                            }
                            c3.h(arrayList);
                            return;
                        case 1:
                            final b bVar3 = this.f14214b;
                            bVar3.a("signInSilently", new w(new ArrayList(), c3, 18), null, null, null, null);
                            C1207a c1207a = bVar3.f14206c;
                            o asGoogleApiClient = c1207a.asGoogleApiClient();
                            Context applicationContext = c1207a.getApplicationContext();
                            GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) c1207a.getApiOptions();
                            boolean z8 = c1207a.e() == 3;
                            C1439a c1439a = j.f16017a;
                            c1439a.a("silentSignIn()", new Object[0]);
                            c1439a.a("getEligibleSavedSignInResult()", new Object[0]);
                            D.g(googleSignInOptions2);
                            k Y3 = k.Y(applicationContext);
                            synchronized (Y3) {
                                googleSignInOptions = (GoogleSignInOptions) Y3.f16023d;
                            }
                            if (googleSignInOptions != null) {
                                Account account = googleSignInOptions.f9952c;
                                Account account2 = googleSignInOptions2.f9952c;
                                if (account != null ? account.equals(account2) : account2 == null) {
                                    if (!googleSignInOptions2.f9954e && ((!googleSignInOptions2.f9953d || (googleSignInOptions.f9953d && D.j(googleSignInOptions2.f9956t, googleSignInOptions.f9956t))) && new HashSet(googleSignInOptions.h()).containsAll(new HashSet(googleSignInOptions2.h())))) {
                                        k Y8 = k.Y(applicationContext);
                                        synchronized (Y8) {
                                            googleSignInAccount = (GoogleSignInAccount) Y8.f16022c;
                                        }
                                        if (googleSignInAccount != null && System.currentTimeMillis() / 1000 < googleSignInAccount.f9937t - 300) {
                                            cVar = new r3.c(googleSignInAccount, Status.f9974e);
                                            if (cVar == null) {
                                                c1439a.a("Eligible saved sign in result found", new Object[0]);
                                                C0561u c0561u = new C0561u(asGoogleApiClient, 1);
                                                c0561u.setResult(cVar);
                                                c0557p = new C0557p(c0561u);
                                            } else if (z8) {
                                                r3.c cVar2 = new r3.c(null, new Status(4, null, null, null));
                                                C0561u c0561u2 = new C0561u(asGoogleApiClient, 1);
                                                c0561u2.setResult(cVar2);
                                                c0557p = new C0557p(c0561u2);
                                            } else {
                                                c1439a.a("trySilentSignIn()", new Object[0]);
                                                c0557p = new C0557p(((com.google.android.gms.common.api.internal.C) asGoogleApiClient).f9999b.doRead((l) new s3.g(asGoogleApiClient, applicationContext, googleSignInOptions2)));
                                            }
                                            C1124m c1124m2222222 = C1207a.f15720a;
                                            TaskCompletionSource taskCompletionSource2222222 = new TaskCompletionSource();
                                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource2222222, c1124m2222222));
                                            task = taskCompletionSource2222222.getTask();
                                            if (!task.isComplete()) {
                                                bVar3.g(task);
                                                return;
                                            } else {
                                                final int i102 = 2;
                                                task.addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                                    public final void onComplete(Task task2) {
                                                        switch (i102) {
                                                            case 0:
                                                                b bVar42 = bVar3;
                                                                bVar42.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar42.b("status", "Failed to signout.");
                                                                    break;
                                                                } else {
                                                                    w wVar32 = (w) bVar42.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar32);
                                                                    wVar32.e();
                                                                    bVar42.f14208e = null;
                                                                    break;
                                                                }
                                                            case 1:
                                                                b bVar52 = bVar3;
                                                                bVar52.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar52.b("status", "Failed to disconnect.");
                                                                    break;
                                                                } else {
                                                                    w wVar22 = (w) bVar52.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar22);
                                                                    wVar22.e();
                                                                    bVar52.f14208e = null;
                                                                    break;
                                                                }
                                                            default:
                                                                bVar3.g(task2);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            cVar = null;
                            if (cVar == null) {
                            }
                            C1124m c1124m22222222 = C1207a.f15720a;
                            TaskCompletionSource taskCompletionSource22222222 = new TaskCompletionSource();
                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource22222222, c1124m22222222));
                            task = taskCompletionSource22222222.getTask();
                            if (!task.isComplete()) {
                            }
                            break;
                        case 2:
                            w wVar = new w(new ArrayList(), c3, 19);
                            b bVar4 = this.f14214b;
                            if (bVar4.f14205b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            bVar4.a("signIn", wVar, null, null, null, null);
                            bVar4.f14205b.startActivityForResult(bVar4.f14206c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj;
                            this.f14214b.c((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new w(new ArrayList(), c3, 20));
                            return;
                        case 4:
                            w wVar2 = new w(new ArrayList(), c3, 21);
                            final b bVar5 = this.f14214b;
                            bVar5.a("signOut", null, wVar2, null, null, null);
                            final int i112 = 0;
                            bVar5.f14206c.signOut().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i112) {
                                        case 0:
                                            b bVar42 = bVar5;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar5;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar5.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            w wVar3 = new w(new ArrayList(), c3, 22);
                            final b bVar6 = this.f14214b;
                            bVar6.a("disconnect", null, wVar3, null, null, null);
                            final int i122 = 1;
                            bVar6.f14206c.d().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i122) {
                                        case 0:
                                            b bVar42 = bVar6;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar6;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar6.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            b bVar7 = this.f14214b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                k Y9 = k.Y(bVar7.f14204a);
                                synchronized (Y9) {
                                    googleSignInAccount2 = (GoogleSignInAccount) Y9.f16022c;
                                }
                                arrayList3.add(0, Boolean.valueOf(googleSignInAccount2 != null));
                            } catch (Throwable th2) {
                                arrayList3 = AbstractC0345a.w(th2);
                            }
                            c3.h(arrayList3);
                            return;
                        case 7:
                            b bVar8 = this.f14214b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            try {
                                bVar8.getClass();
                                try {
                                    AbstractC0909d.a(bVar8.f14204a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e9) {
                                    throw new d("exception", e9.getMessage());
                                }
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0345a.w(th3);
                            }
                            c3.h(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            w wVar4 = new w(arrayList5, c3, 23);
                            b bVar9 = this.f14214b;
                            bVar9.a("requestScopes", null, null, wVar4, null, null);
                            k Y10 = k.Y(bVar9.f14204a);
                            synchronized (Y10) {
                                googleSignInAccount3 = (GoogleSignInAccount) Y10.f16022c;
                            }
                            if (googleSignInAccount3 == null) {
                                bVar9.b("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                HashSet hashSet = new HashSet();
                                Collections.addAll(hashSet, scope);
                                if (!new HashSet(googleSignInAccount3.f9939v).containsAll(hashSet)) {
                                    arrayList6.add(scope);
                                }
                            }
                            Account account3 = null;
                            if (arrayList6.isEmpty()) {
                                Boolean bool = Boolean.TRUE;
                                w wVar5 = (w) bVar9.f14208e.f10779d;
                                Objects.requireNonNull(wVar5);
                                wVar5.f(bool);
                                bVar9.f14208e = null;
                                return;
                            }
                            AbstractActivityC0918A abstractActivityC0918A = bVar9.f14205b;
                            Scope[] scopeArr = (Scope[]) arrayList6.toArray(new Scope[0]);
                            D.h(abstractActivityC0918A, "Please provide a non-null Activity");
                            D.h(scopeArr, "Please provide at least one scope");
                            HashSet hashSet2 = new HashSet();
                            HashMap hashMap = new HashMap();
                            if (scopeArr.length > 0) {
                                hashSet2.add(scopeArr[0]);
                                hashSet2.addAll(Arrays.asList(scopeArr));
                            }
                            String str2 = googleSignInAccount3.f9933c;
                            if (!TextUtils.isEmpty(str2)) {
                                D.g(str2);
                                D.d(str2);
                                account3 = new Account(str2, "com.google");
                            }
                            Account account4 = account3;
                            if (hashSet2.contains(GoogleSignInOptions.f9945C)) {
                                Scope scope2 = GoogleSignInOptions.f9944B;
                                if (hashSet2.contains(scope2)) {
                                    hashSet2.remove(scope2);
                                }
                            }
                            abstractActivityC0918A.startActivityForResult(new C1207a(abstractActivityC0918A, AbstractC0987a.f14248a, new GoogleSignInOptions(3, new ArrayList(hashSet2), account4, false, false, false, null, null, hashMap, null), new Y7.b(5)).c(), 53295);
                            return;
                    }
                }
            });
        } else {
            b16.F(null);
        }
        B b17 = new B((Object) fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.requestScopes", (Object) gVar, (Object) null, 16);
        if (bVar == null) {
            b17.F(null);
        } else {
            final int i17 = 8;
            b17.F(new Z6.b(bVar) { // from class: l7.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f14214b;

                {
                    this.f14214b = bVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x02dd  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x0343  */
                /* JADX WARN: Removed duplicated region for block: B:109:0x0347  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x02f3  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    GoogleSignInOptions googleSignInOptions;
                    GoogleSignInAccount googleSignInAccount;
                    r3.c cVar;
                    C0557p c0557p;
                    Task task;
                    GoogleSignInAccount googleSignInAccount2;
                    GoogleSignInAccount googleSignInAccount3;
                    switch (i17) {
                        case 0:
                            b bVar2 = this.f14214b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                bVar2.d((f) ((ArrayList) obj).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th) {
                                arrayList = AbstractC0345a.w(th);
                            }
                            c3.h(arrayList);
                            return;
                        case 1:
                            final b bVar3 = this.f14214b;
                            bVar3.a("signInSilently", new w(new ArrayList(), c3, 18), null, null, null, null);
                            C1207a c1207a = bVar3.f14206c;
                            o asGoogleApiClient = c1207a.asGoogleApiClient();
                            Context applicationContext = c1207a.getApplicationContext();
                            GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) c1207a.getApiOptions();
                            boolean z8 = c1207a.e() == 3;
                            C1439a c1439a = j.f16017a;
                            c1439a.a("silentSignIn()", new Object[0]);
                            c1439a.a("getEligibleSavedSignInResult()", new Object[0]);
                            D.g(googleSignInOptions2);
                            k Y3 = k.Y(applicationContext);
                            synchronized (Y3) {
                                googleSignInOptions = (GoogleSignInOptions) Y3.f16023d;
                            }
                            if (googleSignInOptions != null) {
                                Account account = googleSignInOptions.f9952c;
                                Account account2 = googleSignInOptions2.f9952c;
                                if (account != null ? account.equals(account2) : account2 == null) {
                                    if (!googleSignInOptions2.f9954e && ((!googleSignInOptions2.f9953d || (googleSignInOptions.f9953d && D.j(googleSignInOptions2.f9956t, googleSignInOptions.f9956t))) && new HashSet(googleSignInOptions.h()).containsAll(new HashSet(googleSignInOptions2.h())))) {
                                        k Y8 = k.Y(applicationContext);
                                        synchronized (Y8) {
                                            googleSignInAccount = (GoogleSignInAccount) Y8.f16022c;
                                        }
                                        if (googleSignInAccount != null && System.currentTimeMillis() / 1000 < googleSignInAccount.f9937t - 300) {
                                            cVar = new r3.c(googleSignInAccount, Status.f9974e);
                                            if (cVar == null) {
                                                c1439a.a("Eligible saved sign in result found", new Object[0]);
                                                C0561u c0561u = new C0561u(asGoogleApiClient, 1);
                                                c0561u.setResult(cVar);
                                                c0557p = new C0557p(c0561u);
                                            } else if (z8) {
                                                r3.c cVar2 = new r3.c(null, new Status(4, null, null, null));
                                                C0561u c0561u2 = new C0561u(asGoogleApiClient, 1);
                                                c0561u2.setResult(cVar2);
                                                c0557p = new C0557p(c0561u2);
                                            } else {
                                                c1439a.a("trySilentSignIn()", new Object[0]);
                                                c0557p = new C0557p(((com.google.android.gms.common.api.internal.C) asGoogleApiClient).f9999b.doRead((l) new s3.g(asGoogleApiClient, applicationContext, googleSignInOptions2)));
                                            }
                                            C1124m c1124m22222222 = C1207a.f15720a;
                                            TaskCompletionSource taskCompletionSource22222222 = new TaskCompletionSource();
                                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource22222222, c1124m22222222));
                                            task = taskCompletionSource22222222.getTask();
                                            if (!task.isComplete()) {
                                                bVar3.g(task);
                                                return;
                                            } else {
                                                final int i102 = 2;
                                                task.addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                                    public final void onComplete(Task task2) {
                                                        switch (i102) {
                                                            case 0:
                                                                b bVar42 = bVar3;
                                                                bVar42.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar42.b("status", "Failed to signout.");
                                                                    break;
                                                                } else {
                                                                    w wVar32 = (w) bVar42.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar32);
                                                                    wVar32.e();
                                                                    bVar42.f14208e = null;
                                                                    break;
                                                                }
                                                            case 1:
                                                                b bVar52 = bVar3;
                                                                bVar52.getClass();
                                                                if (!task2.isSuccessful()) {
                                                                    bVar52.b("status", "Failed to disconnect.");
                                                                    break;
                                                                } else {
                                                                    w wVar22 = (w) bVar52.f14208e.f10778c;
                                                                    Objects.requireNonNull(wVar22);
                                                                    wVar22.e();
                                                                    bVar52.f14208e = null;
                                                                    break;
                                                                }
                                                            default:
                                                                bVar3.g(task2);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            cVar = null;
                            if (cVar == null) {
                            }
                            C1124m c1124m222222222 = C1207a.f15720a;
                            TaskCompletionSource taskCompletionSource222222222 = new TaskCompletionSource();
                            c0557p.f10073a.addStatusListener(new y(c0557p, taskCompletionSource222222222, c1124m222222222));
                            task = taskCompletionSource222222222.getTask();
                            if (!task.isComplete()) {
                            }
                            break;
                        case 2:
                            w wVar = new w(new ArrayList(), c3, 19);
                            b bVar4 = this.f14214b;
                            if (bVar4.f14205b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            bVar4.a("signIn", wVar, null, null, null, null);
                            bVar4.f14205b.startActivityForResult(bVar4.f14206c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj;
                            this.f14214b.c((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new w(new ArrayList(), c3, 20));
                            return;
                        case 4:
                            w wVar2 = new w(new ArrayList(), c3, 21);
                            final b bVar5 = this.f14214b;
                            bVar5.a("signOut", null, wVar2, null, null, null);
                            final int i112 = 0;
                            bVar5.f14206c.signOut().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i112) {
                                        case 0:
                                            b bVar42 = bVar5;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar5;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar5.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            w wVar3 = new w(new ArrayList(), c3, 22);
                            final b bVar6 = this.f14214b;
                            bVar6.a("disconnect", null, wVar3, null, null, null);
                            final int i122 = 1;
                            bVar6.f14206c.d().addOnCompleteListener(new OnCompleteListener() { // from class: l7.a
                                @Override // com.google.android.gms.tasks.OnCompleteListener
                                public final void onComplete(Task task2) {
                                    switch (i122) {
                                        case 0:
                                            b bVar42 = bVar6;
                                            bVar42.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar42.b("status", "Failed to signout.");
                                                break;
                                            } else {
                                                w wVar32 = (w) bVar42.f14208e.f10778c;
                                                Objects.requireNonNull(wVar32);
                                                wVar32.e();
                                                bVar42.f14208e = null;
                                                break;
                                            }
                                        case 1:
                                            b bVar52 = bVar6;
                                            bVar52.getClass();
                                            if (!task2.isSuccessful()) {
                                                bVar52.b("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                w wVar22 = (w) bVar52.f14208e.f10778c;
                                                Objects.requireNonNull(wVar22);
                                                wVar22.e();
                                                bVar52.f14208e = null;
                                                break;
                                            }
                                        default:
                                            bVar6.g(task2);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            b bVar7 = this.f14214b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                k Y9 = k.Y(bVar7.f14204a);
                                synchronized (Y9) {
                                    googleSignInAccount2 = (GoogleSignInAccount) Y9.f16022c;
                                }
                                arrayList3.add(0, Boolean.valueOf(googleSignInAccount2 != null));
                            } catch (Throwable th2) {
                                arrayList3 = AbstractC0345a.w(th2);
                            }
                            c3.h(arrayList3);
                            return;
                        case 7:
                            b bVar8 = this.f14214b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj).get(0);
                            try {
                                bVar8.getClass();
                                try {
                                    AbstractC0909d.a(bVar8.f14204a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e9) {
                                    throw new d("exception", e9.getMessage());
                                }
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0345a.w(th3);
                            }
                            c3.h(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj).get(0);
                            w wVar4 = new w(arrayList5, c3, 23);
                            b bVar9 = this.f14214b;
                            bVar9.a("requestScopes", null, null, wVar4, null, null);
                            k Y10 = k.Y(bVar9.f14204a);
                            synchronized (Y10) {
                                googleSignInAccount3 = (GoogleSignInAccount) Y10.f16022c;
                            }
                            if (googleSignInAccount3 == null) {
                                bVar9.b("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                HashSet hashSet = new HashSet();
                                Collections.addAll(hashSet, scope);
                                if (!new HashSet(googleSignInAccount3.f9939v).containsAll(hashSet)) {
                                    arrayList6.add(scope);
                                }
                            }
                            Account account3 = null;
                            if (arrayList6.isEmpty()) {
                                Boolean bool = Boolean.TRUE;
                                w wVar5 = (w) bVar9.f14208e.f10779d;
                                Objects.requireNonNull(wVar5);
                                wVar5.f(bool);
                                bVar9.f14208e = null;
                                return;
                            }
                            AbstractActivityC0918A abstractActivityC0918A = bVar9.f14205b;
                            Scope[] scopeArr = (Scope[]) arrayList6.toArray(new Scope[0]);
                            D.h(abstractActivityC0918A, "Please provide a non-null Activity");
                            D.h(scopeArr, "Please provide at least one scope");
                            HashSet hashSet2 = new HashSet();
                            HashMap hashMap = new HashMap();
                            if (scopeArr.length > 0) {
                                hashSet2.add(scopeArr[0]);
                                hashSet2.addAll(Arrays.asList(scopeArr));
                            }
                            String str2 = googleSignInAccount3.f9933c;
                            if (!TextUtils.isEmpty(str2)) {
                                D.g(str2);
                                D.d(str2);
                                account3 = new Account(str2, "com.google");
                            }
                            Account account4 = account3;
                            if (hashSet2.contains(GoogleSignInOptions.f9945C)) {
                                Scope scope2 = GoogleSignInOptions.f9944B;
                                if (hashSet2.contains(scope2)) {
                                    hashSet2.remove(scope2);
                                }
                            }
                            abstractActivityC0918A.startActivityForResult(new C1207a(abstractActivityC0918A, AbstractC0987a.f14248a, new GoogleSignInOptions(3, new ArrayList(hashSet2), account4, false, false, false, null, null, hashMap, null), new Y7.b(5)).c(), 53295);
                            return;
                    }
                }
            });
        }
    }

    public final void a(String str, w wVar, w wVar2, w wVar3, w wVar4, Object obj) {
        if (this.f14208e == null) {
            this.f14208e = new r(str, wVar, wVar2, wVar3, wVar4, obj);
            return;
        }
        throw new IllegalStateException("Concurrent operations detected: " + ((String) this.f14208e.f10776a) + ", " + str);
    }

    public final void b(String str, String str2) {
        r rVar = this.f14208e;
        w wVar = (w) rVar.f10778c;
        if (wVar != null) {
            wVar.c(new d(str, str2));
        } else {
            w wVar2 = (w) rVar.f10777b;
            if (wVar2 == null && (wVar2 = (w) rVar.f10779d) == null) {
                wVar2 = (w) rVar.f10780e;
            }
            Objects.requireNonNull(wVar2);
            wVar2.c(new d(str, str2));
        }
        this.f14208e = null;
    }

    public final void c(String str, Boolean bool, w wVar) {
        try {
            wVar.f(AbstractC0909d.b(this.f14204a, new Account(str, "com.google"), "oauth2:" + h.e.j(this.f14207d)));
        } catch (UserRecoverableAuthException e9) {
            new Handler(Looper.getMainLooper()).post(new Q2.a(this, bool, wVar, e9, str));
        } catch (Exception e10) {
            wVar.c(new d("exception", e10.getMessage()));
        }
    }

    public final void d(f fVar) {
        C1208b c1208b;
        int identifier;
        try {
            int ordinal = fVar.f14216b.ordinal();
            if (ordinal == 0) {
                c1208b = new C1208b(GoogleSignInOptions.f9947x);
                c1208b.f15722a.add(GoogleSignInOptions.f9949z);
            } else {
                if (ordinal != 1) {
                    throw new IllegalStateException("Unknown signInOption");
                }
                c1208b = new C1208b(GoogleSignInOptions.f9948y);
            }
            String str = fVar.f14219e;
            if (!e(fVar.f14218d) && e(str)) {
                Log.w("google_sign_in", "clientId is not supported on Android and is interpreted as serverClientId. Use serverClientId instead to suppress this warning.");
                str = fVar.f14218d;
            }
            boolean e9 = e(str);
            Context context = this.f14204a;
            if (e9 && (identifier = context.getResources().getIdentifier("default_web_client_id", "string", context.getPackageName())) != 0) {
                str = context.getString(identifier);
            }
            if (!e(str)) {
                c1208b.f15725d = true;
                D.d(str);
                String str2 = c1208b.f15726e;
                D.a("two different server client ids provided", str2 == null || str2.equals(str));
                c1208b.f15726e = str;
                boolean booleanValue = fVar.f14220f.booleanValue();
                c1208b.f15723b = true;
                D.d(str);
                String str3 = c1208b.f15726e;
                D.a("two different server client ids provided", str3 == null || str3.equals(str));
                c1208b.f15726e = str;
                c1208b.f15724c = booleanValue;
            }
            List list = fVar.f14215a;
            this.f14207d = list;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Scope scope = new Scope(1, (String) it.next());
                HashSet hashSet = c1208b.f15722a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
            if (!e(fVar.f14217c)) {
                String str4 = fVar.f14217c;
                D.d(str4);
                c1208b.f15728g = str4;
            }
            String str5 = fVar.f14221g;
            if (!e(str5)) {
                D.d(str5);
                c1208b.f15727f = new Account(str5, "com.google");
            }
            this.f14206c = new C1207a(context, null, AbstractC0987a.f14248a, c1208b.a(), new com.google.android.gms.common.api.k(new Y7.b(5), Looper.getMainLooper()));
        } catch (Exception e10) {
            throw new d("exception", e10.getMessage());
        }
    }

    public final void f(GoogleSignInAccount googleSignInAccount) {
        String str = googleSignInAccount.f9933c;
        String str2 = googleSignInAccount.f9936f;
        Uri uri = googleSignInAccount.f9935e;
        String uri2 = uri != null ? uri.toString() : null;
        i iVar = new i();
        iVar.f14225a = googleSignInAccount.f9934d;
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"email\" is null.");
        }
        iVar.f14226b = str;
        String str3 = googleSignInAccount.f9931a;
        if (str3 == null) {
            throw new IllegalStateException("Nonnull field \"id\" is null.");
        }
        iVar.f14227c = str3;
        iVar.f14228d = uri2;
        iVar.f14229e = googleSignInAccount.f9932b;
        iVar.f14230f = str2;
        w wVar = (w) this.f14208e.f10777b;
        Objects.requireNonNull(wVar);
        wVar.f(iVar);
        this.f14208e = null;
    }

    public final void g(Task task) {
        try {
            f((GoogleSignInAccount) task.getResult(com.google.android.gms.common.api.j.class));
        } catch (com.google.android.gms.common.api.j e9) {
            int statusCode = e9.getStatusCode();
            b(statusCode != 4 ? statusCode != 7 ? statusCode != 12501 ? "sign_in_failed" : "sign_in_canceled" : "network_error" : "sign_in_required", e9.toString());
        } catch (RuntimeExecutionException e10) {
            b("exception", e10.toString());
        }
    }

    @Override // Z6.t
    public final boolean onActivityResult(int i9, int i10, Intent intent) {
        r3.c cVar;
        GoogleSignInAccount googleSignInAccount;
        r rVar = this.f14208e;
        if (rVar != null) {
            switch (i9) {
                case 53293:
                    if (intent == null) {
                        b("sign_in_failed", "Signin failed");
                        return true;
                    }
                    C1439a c1439a = j.f16017a;
                    Status status = Status.f9976t;
                    Status status2 = (Status) intent.getParcelableExtra("googleSignInStatus");
                    GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
                    if (googleSignInAccount2 == null) {
                        if (status2 != null) {
                            status = status2;
                        }
                        cVar = new r3.c(null, status);
                    } else {
                        cVar = new r3.c(googleSignInAccount2, Status.f9974e);
                    }
                    Status status3 = cVar.f15731a;
                    g((!status3.h() || (googleSignInAccount = cVar.f15732b) == null) ? Tasks.forException(D.k(status3)) : Tasks.forResult(googleSignInAccount));
                    return true;
                case 53294:
                    if (i10 != -1) {
                        b("failed_to_recover_auth", "Failed attempt to recover authentication");
                        return true;
                    }
                    w wVar = (w) rVar.f10780e;
                    Objects.requireNonNull(wVar);
                    Object obj = this.f14208e.f10781f;
                    Objects.requireNonNull(obj);
                    this.f14208e = null;
                    c((String) obj, Boolean.FALSE, wVar);
                    return true;
                case 53295:
                    Boolean valueOf = Boolean.valueOf(i10 == -1);
                    w wVar2 = (w) this.f14208e.f10779d;
                    Objects.requireNonNull(wVar2);
                    wVar2.f(valueOf);
                    this.f14208e = null;
                    return true;
            }
        }
        return false;
    }
}
