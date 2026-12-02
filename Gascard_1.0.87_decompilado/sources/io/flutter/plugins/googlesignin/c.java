package io.flutter.plugins.googlesignin;

import B.AbstractC0025m0;
import N2.u;
import O2.AbstractC0291n6;
import O3.y;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import b3.o;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import g5.InterfaceC1012f;
import g5.InterfaceC1020n;
import io.flutter.plugins.googlemaps.A;
import io.sentry.SentryEvent;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import l3.q;
import n2.AbstractC1479b;
import o2.AbstractC1496a;
import p2.C1539a;
import p2.C1540b;
import p2.C1541c;
import q2.AbstractC1566j;
import t2.AbstractC1711g;
import t2.C1709e;
import t2.C1710f;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements InterfaceC1020n {

    /* renamed from: H, reason: collision with root package name */
    public final Context f8325H;

    /* renamed from: L, reason: collision with root package name */
    public Activity f8326L;

    /* renamed from: M, reason: collision with root package name */
    public C1539a f8327M;

    /* renamed from: Q, reason: collision with root package name */
    public List f8328Q;

    /* renamed from: X, reason: collision with root package name */
    public q f8329X;

    public c(Context context, u uVar) {
        this.f8325H = context;
    }

    public static boolean e(String str) {
        if (str != null && !str.isEmpty()) {
            return false;
        }
        return true;
    }

    public static void h(InterfaceC1012f interfaceC1012f, c cVar) {
        F3.f e5 = interfaceC1012f.e();
        g gVar = g.f8341d;
        Object obj = null;
        y yVar = new y((Object) interfaceC1012f, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.init", (Object) gVar, obj);
        if (cVar != null) {
            yVar.J(new b(cVar, 3));
        } else {
            yVar.J(null);
        }
        y yVar2 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.signInSilently", (Object) gVar, obj);
        if (cVar != null) {
            yVar2.J(new b(cVar, 4));
        } else {
            yVar2.J(null);
        }
        y yVar3 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.signIn", (Object) gVar, obj);
        if (cVar != null) {
            yVar3.J(new b(cVar, 5));
        } else {
            yVar3.J(null);
        }
        y yVar4 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.getAccessToken", (Object) gVar, (Object) e5);
        if (cVar != null) {
            yVar4.J(new b(cVar, 6));
        } else {
            yVar4.J(null);
        }
        y yVar5 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.signOut", (Object) gVar, obj);
        if (cVar != null) {
            yVar5.J(new b(cVar, 7));
        } else {
            yVar5.J(null);
        }
        y yVar6 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.disconnect", (Object) gVar, obj);
        if (cVar != null) {
            yVar6.J(new b(cVar, 8));
        } else {
            yVar6.J(null);
        }
        y yVar7 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.isSignedIn", (Object) gVar, obj);
        if (cVar != null) {
            yVar7.J(new b(cVar, 9));
        } else {
            yVar7.J(null);
        }
        y yVar8 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.clearAuthCache", (Object) gVar, (Object) e5);
        if (cVar != null) {
            yVar8.J(new b(cVar, 10));
        } else {
            yVar8.J(null);
        }
        y yVar9 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.requestScopes", (Object) gVar, obj);
        if (cVar != null) {
            yVar9.J(new b(cVar, 11));
        } else {
            yVar9.J(null);
        }
    }

    public final void a(String str, A a6, A a7, A a8, A a9, Object obj) {
        if (this.f8329X == null) {
            this.f8329X = new q(str, a6, a7, a8, a9, obj);
            return;
        }
        throw new IllegalStateException("Concurrent operations detected: " + ((String) this.f8329X.f11524H) + ", " + str);
    }

    public final void b(String str, String str2) {
        q qVar = this.f8329X;
        A a6 = (A) qVar.f11526M;
        if (a6 != null) {
            a6.c(new e(str, str2));
        } else {
            A a7 = (A) qVar.f11525L;
            if (a7 == null && (a7 = (A) qVar.f11527Q) == null) {
                a7 = (A) qVar.f11528X;
            }
            Objects.requireNonNull(a7);
            a7.c(new e(str, str2));
        }
        this.f8329X = null;
    }

    public final void c(String str, Boolean bool, A a6) {
        try {
            a6.a(AbstractC1479b.b(this.f8325H, new Account(str, "com.google"), "oauth2:" + AbstractC0025m0.j(this.f8328Q)));
        } catch (UserRecoverableAuthException e5) {
            new Handler(Looper.getMainLooper()).post(new T1.a(this, bool, a6, e5, str));
        } catch (Exception e6) {
            a6.c(new e(SentryEvent.JsonKeys.EXCEPTION, e6.getMessage()));
        }
    }

    /* JADX WARN: Type inference failed for: r12v4, types: [u2.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [t2.g, p2.a] */
    public final void d(f fVar) {
        C1540b c1540b;
        boolean z3;
        boolean z4;
        int identifier;
        try {
            int i6 = a.f8322a[fVar.f8335b.ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    c1540b = new C1540b(GoogleSignInOptions.f6501d0);
                    ((HashSet) c1540b.f12353d).add(GoogleSignInOptions.f6503f0);
                } else {
                    throw new IllegalStateException("Unknown signInOption");
                }
            } else {
                c1540b = new C1540b(GoogleSignInOptions.f6502e0);
            }
            String str = fVar.f8338e;
            if (!e(fVar.f8337d) && e(str)) {
                Log.w("google_sign_in", "clientId is not supported on Android and is interpreted as serverClientId. Use serverClientId instead to suppress this warning.");
                str = fVar.f8337d;
            }
            boolean e5 = e(str);
            Context context = this.f8325H;
            if (e5 && (identifier = context.getResources().getIdentifier("default_web_client_id", "string", context.getPackageName())) != 0) {
                str = context.getString(identifier);
            }
            if (!e(str)) {
                c1540b.f12352c = true;
                v.d(str);
                String str2 = (String) c1540b.f12354e;
                if (str2 == null || str2.equals(str)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                v.a("two different server client ids provided", z3);
                c1540b.f12354e = str;
                boolean booleanValue = fVar.f8339f.booleanValue();
                c1540b.f12350a = true;
                v.d(str);
                String str3 = (String) c1540b.f12354e;
                if (str3 == null || str3.equals(str)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                v.a("two different server client ids provided", z4);
                c1540b.f12354e = str;
                c1540b.f12351b = booleanValue;
            }
            List list = fVar.f8334a;
            this.f8328Q = list;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Scope scope = new Scope(1, (String) it.next());
                HashSet hashSet = (HashSet) c1540b.f12353d;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
            if (!e(fVar.f8336c)) {
                String str4 = fVar.f8336c;
                v.d(str4);
                c1540b.f12355f = str4;
            }
            String str5 = fVar.f8340g;
            if (!e(str5)) {
                v.d(str5);
                c1540b.f12357h = new Account(str5, "com.google");
            }
            this.f8327M = new AbstractC1711g(context, null, AbstractC1496a.f12184a, c1540b.a(), new C1710f(new Object(), Looper.getMainLooper()));
        } catch (Exception e6) {
            throw new e(SentryEvent.JsonKeys.EXCEPTION, e6.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, io.flutter.plugins.googlesignin.i] */
    public final void f(GoogleSignInAccount googleSignInAccount) {
        String str;
        String str2 = googleSignInAccount.f6491Q;
        String str3 = googleSignInAccount.f6489L;
        String str4 = googleSignInAccount.f6490M;
        String str5 = googleSignInAccount.f6494Z;
        String str6 = googleSignInAccount.f6492X;
        Uri uri = googleSignInAccount.f6493Y;
        if (uri != null) {
            str = uri.toString();
        } else {
            str = null;
        }
        ?? obj = new Object();
        obj.f8342a = str6;
        if (str2 != null) {
            obj.f8343b = str2;
            if (str3 != null) {
                obj.f8344c = str3;
                obj.f8345d = str;
                obj.f8346e = str4;
                obj.f8347f = str5;
                A a6 = (A) this.f8329X.f11525L;
                Objects.requireNonNull(a6);
                a6.a(obj);
                this.f8329X = null;
                return;
            }
            throw new IllegalStateException("Nonnull field \"id\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"email\" is null.");
    }

    public final void g(b3.i iVar) {
        String str;
        try {
            f((GoogleSignInAccount) iVar.e(C1709e.class));
        } catch (b3.g e5) {
            b(SentryEvent.JsonKeys.EXCEPTION, e5.toString());
        } catch (C1709e e6) {
            int i6 = e6.f13020H.f6536H;
            if (i6 != 4) {
                if (i6 != 7) {
                    if (i6 != 12501) {
                        str = "sign_in_failed";
                    } else {
                        str = "sign_in_canceled";
                    }
                } else {
                    str = "network_error";
                }
            } else {
                str = "sign_in_required";
            }
            b(str, e6.toString());
        }
    }

    @Override // g5.InterfaceC1020n
    public final boolean onActivityResult(int i6, int i7, Intent intent) {
        C1541c c1541c;
        o d6;
        GoogleSignInAccount googleSignInAccount;
        q qVar = this.f8329X;
        boolean z3 = false;
        if (qVar != null) {
            switch (i6) {
                case 53293:
                    if (intent != null) {
                        s4.f fVar = AbstractC1566j.f12434a;
                        Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
                        GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
                        if (googleSignInAccount2 == null) {
                            if (status == null) {
                                status = Status.f6533Z;
                            }
                            c1541c = new C1541c(null, status);
                        } else {
                            c1541c = new C1541c(googleSignInAccount2, Status.f6531X);
                        }
                        Status status2 = c1541c.f12359H;
                        if (status2.b() && (googleSignInAccount = c1541c.f12360L) != null) {
                            d6 = AbstractC0291n6.e(googleSignInAccount);
                        } else {
                            d6 = AbstractC0291n6.d(v.l(status2));
                        }
                        g(d6);
                        return true;
                    }
                    b("sign_in_failed", "Signin failed");
                    return true;
                case 53294:
                    if (i7 == -1) {
                        A a6 = (A) qVar.f11528X;
                        Objects.requireNonNull(a6);
                        Object obj = this.f8329X.f11529Y;
                        Objects.requireNonNull(obj);
                        this.f8329X = null;
                        c((String) obj, Boolean.FALSE, a6);
                        return true;
                    }
                    b("failed_to_recover_auth", "Failed attempt to recover authentication");
                    return true;
                case 53295:
                    if (i7 == -1) {
                        z3 = true;
                    }
                    Boolean valueOf = Boolean.valueOf(z3);
                    A a7 = (A) this.f8329X.f11527Q;
                    Objects.requireNonNull(a7);
                    a7.a(valueOf);
                    this.f8329X = null;
                    return true;
            }
        }
        return false;
    }
}
