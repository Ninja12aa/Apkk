package com.google.firebase.auth;

import B5.b;
import C6.c;
import I.RunnableC0054c;
import J5.B;
import Q4.i;
import Q4.j;
import U4.e;
import X4.AbstractC0304d;
import X4.AbstractC0315o;
import X4.C;
import X4.C0302b;
import X4.C0303c;
import X4.C0305e;
import X4.C0307g;
import X4.C0308h;
import X4.G;
import X4.H;
import X4.J;
import X4.K;
import X4.L;
import X4.N;
import X4.P;
import X4.t;
import X4.u;
import X4.v;
import X4.w;
import X4.x;
import Y4.C0326d;
import Y4.C0327e;
import Y4.C0329g;
import Y4.C0330h;
import Y4.C0333k;
import Y4.C0334l;
import Y4.C0340s;
import Y4.D;
import Y4.I;
import Y4.InterfaceC0323a;
import Y4.M;
import Y4.y;
import Y4.z;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzaag;
import com.google.android.gms.internal.p002firebaseauthapi.zzach;
import com.google.android.gms.internal.p002firebaseauthapi.zzaei;
import com.google.android.gms.internal.p002firebaseauthapi.zzael;
import com.google.android.gms.internal.p002firebaseauthapi.zzaft;
import com.google.android.gms.internal.p002firebaseauthapi.zzahn;
import com.google.android.gms.internal.p002firebaseauthapi.zzait;
import com.google.android.gms.internal.p002firebaseauthapi.zzan;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.crypto.tink.internal.r;
import e7.U;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r2.AbstractC1192f;
import x3.C1439a;
import z5.C1563d;

/* loaded from: classes.dex */
public class FirebaseAuth implements InterfaceC0323a {

    /* renamed from: A, reason: collision with root package name */
    public final Executor f10920A;

    /* renamed from: B, reason: collision with root package name */
    public String f10921B;

    /* renamed from: a, reason: collision with root package name */
    public final i f10922a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f10923b;

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f10924c;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f10925d;

    /* renamed from: e, reason: collision with root package name */
    public final zzach f10926e;

    /* renamed from: f, reason: collision with root package name */
    public AbstractC0315o f10927f;

    /* renamed from: g, reason: collision with root package name */
    public final C0327e f10928g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f10929h;

    /* renamed from: i, reason: collision with root package name */
    public String f10930i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f10931j;

    /* renamed from: k, reason: collision with root package name */
    public String f10932k;
    public r l;
    public final RecaptchaAction m;

    /* renamed from: n, reason: collision with root package name */
    public final RecaptchaAction f10933n;

    /* renamed from: o, reason: collision with root package name */
    public final RecaptchaAction f10934o;

    /* renamed from: p, reason: collision with root package name */
    public final RecaptchaAction f10935p;

    /* renamed from: q, reason: collision with root package name */
    public final RecaptchaAction f10936q;

    /* renamed from: r, reason: collision with root package name */
    public final RecaptchaAction f10937r;

    /* renamed from: s, reason: collision with root package name */
    public final B f10938s;

    /* renamed from: t, reason: collision with root package name */
    public final I f10939t;

    /* renamed from: u, reason: collision with root package name */
    public final C0340s f10940u;

    /* renamed from: v, reason: collision with root package name */
    public final b f10941v;

    /* renamed from: w, reason: collision with root package name */
    public final b f10942w;

    /* renamed from: x, reason: collision with root package name */
    public D f10943x;

    /* renamed from: y, reason: collision with root package name */
    public final Executor f10944y;

    /* renamed from: z, reason: collision with root package name */
    public final Executor f10945z;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01d1, code lost:
    
        if (r11.equals("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE") == false) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0102  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FirebaseAuth(i iVar, b bVar, b bVar2, Executor executor, Executor executor2, ScheduledExecutorService scheduledExecutorService, Executor executor3) {
        JSONObject jSONObject;
        C0329g G8;
        i iVar2;
        String string;
        zzahn zzb;
        ?? r02 = 0;
        zzach zzachVar = new zzach(iVar, executor, scheduledExecutorService);
        iVar.b();
        String h9 = iVar.h();
        B b9 = new B(14, (boolean) (0 == true ? 1 : 0));
        Context context = iVar.f5448a;
        com.google.android.gms.common.internal.D.g(context);
        com.google.android.gms.common.internal.D.d(h9);
        b9.f3830b = h9;
        Context applicationContext = context.getApplicationContext();
        b9.f3831c = applicationContext;
        b9.f3832d = applicationContext.getSharedPreferences("com.google.firebase.auth.api.Store." + h9, 0);
        b9.f3833e = new C1439a("StorageHelpers", new String[0]);
        I i9 = I.f7909c;
        C0340s c0340s = C0340s.f8007c;
        this.f10923b = new CopyOnWriteArrayList();
        this.f10924c = new CopyOnWriteArrayList();
        this.f10925d = new CopyOnWriteArrayList();
        this.f10929h = new Object();
        this.f10931j = new Object();
        this.m = RecaptchaAction.custom("getOobCode");
        this.f10933n = RecaptchaAction.custom("signInWithPassword");
        this.f10934o = RecaptchaAction.custom("signUpPassword");
        this.f10935p = RecaptchaAction.custom("sendVerificationCode");
        this.f10936q = RecaptchaAction.custom("mfaSmsEnrollment");
        this.f10937r = RecaptchaAction.custom("mfaSmsSignIn");
        this.f10922a = iVar;
        this.f10926e = zzachVar;
        this.f10938s = b9;
        C0327e c0327e = new C0327e();
        c0327e.f7961a = false;
        c0327e.f7962b = false;
        this.f10928g = c0327e;
        com.google.android.gms.common.internal.D.g(i9);
        this.f10939t = i9;
        this.f10940u = c0340s;
        this.f10941v = bVar;
        this.f10942w = bVar2;
        this.f10944y = executor;
        this.f10945z = executor2;
        this.f10920A = executor3;
        String H8 = b9.H("com.google.firebase.auth.FIREBASE_USER");
        if (!TextUtils.isEmpty(H8)) {
            try {
                jSONObject = new JSONObject(H8);
            } catch (Exception unused) {
                C1439a c1439a = (C1439a) b9.f3833e;
                Log.i(c1439a.f17477a, c1439a.d("Failed to restore user data from persistent storage.", new Object[0]));
            }
            if (jSONObject.has("type") && "com.google.firebase.auth.internal.DefaultFirebaseUser".equalsIgnoreCase(jSONObject.optString("type"))) {
                G8 = b9.G(jSONObject);
                this.f10927f = G8;
                if (G8 != null) {
                    B b10 = this.f10938s;
                    b10.getClass();
                    String H9 = b10.H("com.google.firebase.auth.GET_TOKEN_RESPONSE." + G8.f7966b.f7952a);
                    if (H9 != null) {
                        try {
                            zzb = zzahn.zzb(H9);
                        } catch (zzaag unused2) {
                            C1439a c1439a2 = (C1439a) b10.f3833e;
                            Log.i(c1439a2.f17477a, c1439a2.d("Failed to restore token data from persistent storage.", new Object[0]));
                        }
                        if (zzb != null) {
                            m(this, this.f10927f, zzb, false, false);
                        }
                    }
                    zzb = null;
                    if (zzb != null) {
                    }
                }
                z zVar = this.f10939t.f7910a;
                zVar.getClass();
                iVar2 = this.f10922a;
                iVar2.b();
                SharedPreferences sharedPreferences = iVar2.f5448a.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0);
                string = sharedPreferences.getString("firebaseAppName", StringUtils.EMPTY);
                iVar2.b();
                if (iVar2.f5449b.equals(string)) {
                    return;
                }
                if (!sharedPreferences.contains("verifyAssertionRequest")) {
                    if (!sharedPreferences.contains("recaptchaToken")) {
                        if (sharedPreferences.contains("statusCode")) {
                            Status status = new Status(sharedPreferences.getInt("statusCode", 17062), sharedPreferences.getString("statusMessage", StringUtils.EMPTY), null, null);
                            zVar.f8026b = sharedPreferences.getLong("timestamp", 0L);
                            z.d(sharedPreferences);
                            Tasks.forException(zzaei.zza(status));
                            return;
                        }
                        return;
                    }
                    String string2 = sharedPreferences.getString("recaptchaToken", StringUtils.EMPTY);
                    String string3 = sharedPreferences.getString("operation", StringUtils.EMPTY);
                    zVar.f8026b = sharedPreferences.getLong("timestamp", 0L);
                    string3.getClass();
                    if (string3.equals("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA")) {
                        zVar.f8025a = Tasks.forResult(string2);
                    } else {
                        zVar.f8025a = null;
                    }
                    z.d(sharedPreferences);
                    return;
                }
                String string4 = sharedPreferences.getString("verifyAssertionRequest", StringUtils.EMPTY);
                zzait zzaitVar = (zzait) AbstractC1192f.c(string4 == null ? null : Base64.decode(string4, 10), zzait.CREATOR);
                String string5 = sharedPreferences.getString("operation", StringUtils.EMPTY);
                String string6 = sharedPreferences.getString("tenantId", null);
                String string7 = sharedPreferences.getString("firebaseUserUid", StringUtils.EMPTY);
                zVar.f8026b = sharedPreferences.getLong("timestamp", 0L);
                if (string6 != null) {
                    f(string6);
                    zzaitVar.zzb(string6);
                }
                string5.getClass();
                switch (string5.hashCode()) {
                    case -98509410:
                        break;
                    case 175006864:
                        if (string5.equals("com.google.firebase.auth.internal.NONGMSCORE_LINK")) {
                            r02 = 1;
                            break;
                        }
                        r02 = -1;
                        break;
                    case 1450464913:
                        if (string5.equals("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN")) {
                            r02 = 2;
                            break;
                        }
                        r02 = -1;
                        break;
                    default:
                        r02 = -1;
                        break;
                }
                switch (r02) {
                    case 0:
                        if (((C0329g) this.f10927f).f7966b.f7952a.equals(string7)) {
                            p(this.f10927f, K.k(zzaitVar));
                            break;
                        }
                        break;
                    case 1:
                        if (((C0329g) this.f10927f).f7966b.f7952a.equals(string7)) {
                            h(this.f10927f, K.k(zzaitVar));
                            break;
                        }
                        break;
                    case 2:
                        g(K.k(zzaitVar));
                        break;
                }
                z.d(sharedPreferences);
                return;
            }
        }
        G8 = null;
        this.f10927f = G8;
        if (G8 != null) {
        }
        z zVar2 = this.f10939t.f7910a;
        zVar2.getClass();
        iVar2 = this.f10922a;
        iVar2.b();
        SharedPreferences sharedPreferences2 = iVar2.f5448a.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0);
        string = sharedPreferences2.getString("firebaseAppName", StringUtils.EMPTY);
        iVar2.b();
        if (iVar2.f5449b.equals(string)) {
        }
    }

    @Keep
    public static FirebaseAuth getInstance() {
        return (FirebaseAuth) i.f().d(FirebaseAuth.class);
    }

    public static void j(j jVar, v vVar, String str) {
        e.o("Invoking verification failure callback for phone number/uid - ", str, "FirebaseAuth");
        x zza = zzaft.zza(str, vVar.f7575c, null);
        RunnableC0054c runnableC0054c = new RunnableC0054c();
        runnableC0054c.f2930b = zza;
        runnableC0054c.f2931c = jVar;
        vVar.f7576d.execute(runnableC0054c);
    }

    public static void k(v vVar) {
        String str;
        String str2;
        C0333k c0333k = vVar.f7580h;
        Executor executor = vVar.f7576d;
        Activity activity = vVar.f7578f;
        U u6 = vVar.f7575c;
        w wVar = vVar.f7579g;
        FirebaseAuth firebaseAuth = vVar.f7573a;
        if (c0333k == null) {
            String str3 = vVar.f7577e;
            com.google.android.gms.common.internal.D.d(str3);
            if (wVar == null && zzaft.zza(str3, u6, activity, executor)) {
                return;
            }
            firebaseAuth.f10940u.a(firebaseAuth, str3, vVar.f7578f, firebaseAuth.r(), vVar.f7582j, vVar.f7583k, firebaseAuth.f10935p).addOnCompleteListener(new L(firebaseAuth, vVar, str3, 0));
            return;
        }
        if (c0333k.f7987a != null) {
            String str4 = vVar.f7577e;
            com.google.android.gms.common.internal.D.d(str4);
            str2 = str4;
            str = str2;
        } else {
            X4.z zVar = vVar.f7581i;
            com.google.android.gms.common.internal.D.g(zVar);
            String str5 = zVar.f7585a;
            com.google.android.gms.common.internal.D.d(str5);
            str = str5;
            str2 = zVar.f7588d;
        }
        if (wVar == null || !zzaft.zza(str, u6, activity, executor)) {
            firebaseAuth.f10940u.a(firebaseAuth, str2, vVar.f7578f, firebaseAuth.r(), vVar.f7582j, vVar.f7583k, c0333k.f7987a != null ? firebaseAuth.f10936q : firebaseAuth.f10937r).addOnCompleteListener(new L(firebaseAuth, vVar, str, 1));
        }
    }

    public static void l(FirebaseAuth firebaseAuth, AbstractC0315o abstractC0315o) {
        if (abstractC0315o != null) {
            Log.d("FirebaseAuth", "Notifying auth state listeners about user ( " + ((C0329g) abstractC0315o).f7966b.f7952a + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying auth state listeners about a sign-out event.");
        }
        firebaseAuth.f10920A.execute(new c(firebaseAuth, 8));
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(FirebaseAuth firebaseAuth, AbstractC0315o abstractC0315o, zzahn zzahnVar, boolean z8, boolean z9) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        zzahn zzahnVar2;
        AbstractC0315o abstractC0315o2;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        com.google.android.gms.common.internal.D.g(abstractC0315o);
        com.google.android.gms.common.internal.D.g(zzahnVar);
        AbstractC0315o abstractC0315o3 = firebaseAuth.f10927f;
        boolean z14 = abstractC0315o3 != null && ((C0329g) abstractC0315o).f7966b.f7952a.equals(((C0329g) abstractC0315o3).f7966b.f7952a);
        if (!z14 && z9) {
            return;
        }
        AbstractC0315o abstractC0315o4 = firebaseAuth.f10927f;
        if (abstractC0315o4 == null) {
            z11 = true;
            z10 = true;
        } else {
            z10 = (z14 && ((C0329g) abstractC0315o4).f7965a.zzc().equals(zzahnVar.zzc())) ? false : true;
            z11 = !z14;
        }
        AbstractC0315o abstractC0315o5 = firebaseAuth.f10927f;
        if (abstractC0315o5 != null) {
            C0329g c0329g = (C0329g) abstractC0315o;
            if (c0329g.f7966b.f7952a.equals(((C0329g) abstractC0315o5).f7966b.f7952a)) {
                firebaseAuth.f10927f.k(c0329g.f7969e);
                if (!abstractC0315o.i()) {
                    ((C0329g) firebaseAuth.f10927f).f7972u = Boolean.FALSE;
                }
                y yVar = c0329g.f7976y;
                if (yVar != null) {
                    arrayList2 = new ArrayList();
                    Iterator it = yVar.f8021a.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((X4.z) it.next());
                    }
                    Iterator it2 = yVar.f8022b.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add((C) it2.next());
                    }
                } else {
                    arrayList2 = new ArrayList();
                }
                List list = c0329g.f7977z;
                firebaseAuth.f10927f.l(arrayList2);
                C0329g c0329g2 = (C0329g) firebaseAuth.f10927f;
                if (list == null) {
                    c0329g2.getClass();
                    list = new ArrayList();
                }
                c0329g2.f7977z = list;
                if (z8) {
                    z12 = false;
                    z13 = true;
                } else {
                    B b9 = firebaseAuth.f10938s;
                    AbstractC0315o abstractC0315o6 = firebaseAuth.f10927f;
                    b9.getClass();
                    com.google.android.gms.common.internal.D.g(abstractC0315o6);
                    C1439a c1439a = (C1439a) b9.f3833e;
                    JSONObject jSONObject = new JSONObject();
                    if (C0329g.class.isAssignableFrom(abstractC0315o6.getClass())) {
                        C0329g c0329g3 = (C0329g) abstractC0315o6;
                        try {
                            jSONObject.put("cachedTokenState", c0329g3.f7965a.zzf());
                            i g2 = i.g(c0329g3.f7967c);
                            g2.b();
                            jSONObject.put("applicationName", g2.f5449b);
                            jSONObject.put("type", "com.google.firebase.auth.internal.DefaultFirebaseUser");
                            if (c0329g3.f7969e != null) {
                                JSONArray jSONArray = new JSONArray();
                                ArrayList arrayList3 = c0329g3.f7969e;
                                int size = arrayList3.size();
                                if (arrayList3.size() > 30) {
                                    c1439a.f("Provider user info list size larger than max size, truncating list to %d. Actual list size: %d", 30, Integer.valueOf(arrayList3.size()));
                                    size = 30;
                                }
                                int i9 = 0;
                                boolean z15 = false;
                                while (true) {
                                    if (i9 >= size) {
                                        z13 = true;
                                        break;
                                    }
                                    z13 = true;
                                    C0326d c0326d = (C0326d) arrayList3.get(i9);
                                    if (c0326d.f7953b.equals("firebase")) {
                                        z15 = true;
                                    }
                                    if (i9 == size - 1 && !z15) {
                                        break;
                                    }
                                    jSONArray.put(c0326d.i());
                                    i9++;
                                }
                                if (!z15) {
                                    int i10 = size - 1;
                                    while (true) {
                                        if (i10 >= arrayList3.size() || i10 < 0) {
                                            break;
                                        }
                                        C0326d c0326d2 = (C0326d) arrayList3.get(i10);
                                        if (c0326d2.f7953b.equals("firebase")) {
                                            jSONArray.put(c0326d2.i());
                                            z15 = z13;
                                            break;
                                        } else {
                                            if (i10 == arrayList3.size() - 1) {
                                                jSONArray.put(c0326d2.i());
                                            }
                                            i10++;
                                        }
                                    }
                                    if (!z15) {
                                        c1439a.f("Malformed user object! No Firebase Auth provider id found. Provider user info list size: %d, trimmed size: %d", Integer.valueOf(arrayList3.size()), Integer.valueOf(size));
                                        if (arrayList3.size() < 5) {
                                            StringBuilder sb = new StringBuilder("Provider user info list:\n");
                                            Iterator it3 = arrayList3.iterator();
                                            while (it3.hasNext()) {
                                                sb.append("Provider - " + ((C0326d) it3.next()).f7953b + "\n");
                                            }
                                            c1439a.f(sb.toString(), new Object[0]);
                                        }
                                    }
                                }
                                jSONObject.put("userInfos", jSONArray);
                            } else {
                                z13 = true;
                            }
                            jSONObject.put("anonymous", c0329g3.i());
                            jSONObject.put("version", "2");
                            C0330h c0330h = c0329g3.f7973v;
                            if (c0330h != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("lastSignInTimestamp", c0330h.f7978a);
                                    jSONObject2.put("creationTimestamp", c0330h.f7979b);
                                } catch (JSONException unused) {
                                }
                                jSONObject.put("userMetadata", jSONObject2);
                            }
                            y yVar2 = c0329g3.f7976y;
                            if (yVar2 != null) {
                                arrayList = new ArrayList();
                                Iterator it4 = yVar2.f8021a.iterator();
                                while (it4.hasNext()) {
                                    arrayList.add((X4.z) it4.next());
                                }
                                Iterator it5 = yVar2.f8022b.iterator();
                                while (it5.hasNext()) {
                                    arrayList.add((C) it5.next());
                                }
                            } else {
                                arrayList = new ArrayList();
                            }
                            if (!arrayList.isEmpty()) {
                                JSONArray jSONArray2 = new JSONArray();
                                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                                    jSONArray2.put(((t) arrayList.get(i11)).j());
                                }
                                jSONObject.put("userMultiFactorInfo", jSONArray2);
                            }
                            List list2 = c0329g3.f7977z;
                            if (list2 != null && !list2.isEmpty()) {
                                JSONArray jSONArray3 = new JSONArray();
                                for (int i12 = 0; i12 < list2.size(); i12++) {
                                    J j9 = (J) list2.get(i12);
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("credentialId", j9.f7503a);
                                    jSONObject3.put("name", j9.f7504b);
                                    jSONObject3.put("displayName", j9.f7505c);
                                    jSONArray3.put(jSONObject3);
                                }
                                jSONObject.put("passkeyInfo", jSONArray3);
                            }
                            str = jSONObject.toString();
                            z12 = false;
                        } catch (Exception e9) {
                            Log.wtf(c1439a.f17477a, c1439a.d("Failed to turn object into JSON", new Object[0]), e9);
                            throw new zzaag(e9);
                        }
                    } else {
                        z12 = false;
                        z13 = true;
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        b9.I("com.google.firebase.auth.FIREBASE_USER", str);
                    }
                }
                if (z10) {
                    zzahnVar2 = zzahnVar;
                } else {
                    AbstractC0315o abstractC0315o7 = firebaseAuth.f10927f;
                    if (abstractC0315o7 != null) {
                        zzahnVar2 = zzahnVar;
                        ((C0329g) abstractC0315o7).f7965a = zzahnVar2;
                    } else {
                        zzahnVar2 = zzahnVar;
                    }
                    o(firebaseAuth, abstractC0315o7);
                }
                if (z11) {
                    l(firebaseAuth, firebaseAuth.f10927f);
                }
                if (z8) {
                    B b10 = firebaseAuth.f10938s;
                    b10.getClass();
                    b10.I(e.h("com.google.firebase.auth.GET_TOKEN_RESPONSE.", ((C0329g) abstractC0315o).f7966b.f7952a), zzahnVar2.zzf());
                }
                abstractC0315o2 = firebaseAuth.f10927f;
                if (abstractC0315o2 == null) {
                    if (firebaseAuth.f10943x == null) {
                        i iVar = firebaseAuth.f10922a;
                        com.google.android.gms.common.internal.D.g(iVar);
                        firebaseAuth.f10943x = new D(iVar);
                    }
                    D d4 = firebaseAuth.f10943x;
                    zzahn zzahnVar3 = ((C0329g) abstractC0315o2).f7965a;
                    d4.getClass();
                    if (zzahnVar3 == null) {
                        return;
                    }
                    long zza = zzahnVar3.zza();
                    if (zza <= 0) {
                        zza = 3600;
                    }
                    long zzb = (zza * 1000) + zzahnVar3.zzb();
                    C0334l c0334l = d4.f7898b;
                    c0334l.f7993a = zzb;
                    c0334l.f7994b = -1L;
                    if ((d4.f7897a <= 0 || d4.f7899c) ? z12 : z13) {
                        d4.f7898b.a();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        firebaseAuth.f10927f = abstractC0315o;
        if (z8) {
        }
        if (z10) {
        }
        if (z11) {
        }
        if (z8) {
        }
        abstractC0315o2 = firebaseAuth.f10927f;
        if (abstractC0315o2 == null) {
        }
    }

    public static void o(FirebaseAuth firebaseAuth, AbstractC0315o abstractC0315o) {
        if (abstractC0315o != null) {
            Log.d("FirebaseAuth", "Notifying id token listeners about user ( " + ((C0329g) abstractC0315o).f7966b.f7952a + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying id token listeners about a sign-out event.");
        }
        String zzc = abstractC0315o != null ? ((C0329g) abstractC0315o).f7965a.zzc() : null;
        G5.b bVar = new G5.b();
        bVar.f2444a = zzc;
        firebaseAuth.f10920A.execute(new RunnableC0054c(12, firebaseAuth, bVar));
    }

    public final String a() {
        String str;
        synchronized (this.f10929h) {
            str = this.f10930i;
        }
        return str;
    }

    public final String b() {
        String str;
        synchronized (this.f10931j) {
            str = this.f10932k;
        }
        return str;
    }

    public final Task c() {
        if (this.l == null) {
            this.l = new r(this.f10922a, this);
        }
        return this.l.p(this.f10932k, Boolean.FALSE).continueWithTask(new C1563d(27));
    }

    public final Task d(String str, C0302b c0302b) {
        com.google.android.gms.common.internal.D.d(str);
        if (c0302b == null) {
            c0302b = new C0302b(new D.e());
        }
        String str2 = this.f10930i;
        if (str2 != null) {
            c0302b.f7541u = str2;
        }
        c0302b.f7542v = 1;
        return new P(this, str, c0302b, 0).z(this, this.f10932k, this.m);
    }

    public final void e(String str) {
        com.google.android.gms.common.internal.D.d(str);
        if (str.startsWith("chrome-extension://")) {
            this.f10921B = str;
            return;
        }
        try {
            String host = new URI(str.contains("://") ? str : "http://".concat(str)).getHost();
            com.google.android.gms.common.internal.D.g(host);
            this.f10921B = host;
        } catch (URISyntaxException e9) {
            if (Log.isLoggable("FirebaseAuth", 4)) {
                Log.i("FirebaseAuth", "Error parsing URL: '" + str + "', " + e9.getMessage());
            }
            this.f10921B = str;
        }
    }

    public final void f(String str) {
        com.google.android.gms.common.internal.D.d(str);
        synchronized (this.f10931j) {
            this.f10932k = str;
        }
    }

    public final Task g(AbstractC0304d abstractC0304d) {
        C0303c c0303c;
        AbstractC0304d j9 = abstractC0304d.j();
        if (!(j9 instanceof C0305e)) {
            boolean z8 = j9 instanceof u;
            i iVar = this.f10922a;
            zzach zzachVar = this.f10926e;
            return z8 ? zzachVar.zza(iVar, (u) j9, this.f10932k, (M) new C0308h(this)) : zzachVar.zza(iVar, j9, this.f10932k, new C0308h(this));
        }
        C0305e c0305e = (C0305e) j9;
        String str = c0305e.f7551c;
        if (TextUtils.isEmpty(str)) {
            String str2 = c0305e.f7550b;
            com.google.android.gms.common.internal.D.g(str2);
            String str3 = this.f10932k;
            return new H(this, c0305e.f7549a, false, null, str2, str3).z(this, str3, this.f10933n);
        }
        com.google.android.gms.common.internal.D.d(str);
        zzan zzanVar = C0303c.f7545d;
        com.google.android.gms.common.internal.D.d(str);
        try {
            c0303c = new C0303c(str);
        } catch (IllegalArgumentException unused) {
            c0303c = null;
        }
        return c0303c != null && !TextUtils.equals(this.f10932k, c0303c.f7548c) ? Tasks.forException(zzaei.zza(new Status(17072, null, null, null))) : new G(this, false, null, c0305e).z(this, this.f10932k, this.m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X4.g, Y4.H] */
    public final Task h(AbstractC0315o abstractC0315o, AbstractC0304d abstractC0304d) {
        com.google.android.gms.common.internal.D.g(abstractC0315o);
        if (abstractC0304d instanceof C0305e) {
            return new N(this, abstractC0315o, (C0305e) abstractC0304d.j(), 0).z(this, abstractC0315o.h(), this.f10934o);
        }
        AbstractC0304d j9 = abstractC0304d.j();
        ?? c0307g = new C0307g(this, 0);
        return this.f10926e.zza(this.f10922a, abstractC0315o, j9, (String) null, (Y4.H) c0307g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X4.g, Y4.H] */
    public final Task i(AbstractC0315o abstractC0315o, boolean z8) {
        if (abstractC0315o == null) {
            return Tasks.forException(zzaei.zza(new Status(17495, null, null, null)));
        }
        zzahn zzahnVar = ((C0329g) abstractC0315o).f7965a;
        if (zzahnVar.zzg() && !z8) {
            return Tasks.forResult(Y4.x.a(zzahnVar.zzc()));
        }
        return this.f10926e.zza(this.f10922a, abstractC0315o, zzahnVar.zzd(), (Y4.H) new C0307g(this, 1));
    }

    public final synchronized r n() {
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [X4.g, Y4.H] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X4.g, Y4.H] */
    public final Task p(AbstractC0315o abstractC0315o, AbstractC0304d abstractC0304d) {
        C0303c c0303c;
        int i9 = 0;
        com.google.android.gms.common.internal.D.g(abstractC0315o);
        AbstractC0304d j9 = abstractC0304d.j();
        if (!(j9 instanceof C0305e)) {
            if (j9 instanceof u) {
                return this.f10926e.zzb(this.f10922a, abstractC0315o, (u) j9, this.f10932k, (Y4.H) new C0307g(this, i9));
            }
            return this.f10926e.zzc(this.f10922a, abstractC0315o, j9, abstractC0315o.h(), new C0307g(this, i9));
        }
        C0305e c0305e = (C0305e) j9;
        if ("password".equals(c0305e.i())) {
            String str = c0305e.f7550b;
            com.google.android.gms.common.internal.D.d(str);
            String h9 = abstractC0315o.h();
            return new H(this, c0305e.f7549a, true, abstractC0315o, str, h9).z(this, h9, this.f10933n);
        }
        String str2 = c0305e.f7551c;
        com.google.android.gms.common.internal.D.d(str2);
        zzan zzanVar = C0303c.f7545d;
        com.google.android.gms.common.internal.D.d(str2);
        try {
            c0303c = new C0303c(str2);
        } catch (IllegalArgumentException unused) {
            c0303c = null;
        }
        return (c0303c == null || TextUtils.equals(this.f10932k, c0303c.f7548c)) ? new G(this, true, abstractC0315o, c0305e).z(this, this.f10932k, this.m) : Tasks.forException(zzaei.zza(new Status(17072, null, null, null)));
    }

    public final void q() {
        B b9 = this.f10938s;
        com.google.android.gms.common.internal.D.g(b9);
        AbstractC0315o abstractC0315o = this.f10927f;
        if (abstractC0315o != null) {
            ((SharedPreferences) b9.f3832d).edit().remove(e.h("com.google.firebase.auth.GET_TOKEN_RESPONSE.", ((C0329g) abstractC0315o).f7966b.f7952a)).apply();
            this.f10927f = null;
        }
        ((SharedPreferences) b9.f3832d).edit().remove("com.google.firebase.auth.FIREBASE_USER").apply();
        o(this, null);
        l(this, null);
    }

    public final boolean r() {
        i iVar = this.f10922a;
        iVar.b();
        return zzael.zza(iVar.f5448a);
    }

    @Keep
    public static FirebaseAuth getInstance(i iVar) {
        return (FirebaseAuth) iVar.d(FirebaseAuth.class);
    }
}
