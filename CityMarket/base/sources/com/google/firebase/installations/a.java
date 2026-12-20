package com.google.firebase.installations;

import C6.h;
import F.E;
import L7.g;
import O7.d;
import O7.e;
import O7.i;
import O7.j;
import O7.k;
import W5.C1246k;
import W5.K;
import W5.m;
import android.annotation.SuppressLint;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.google.firebase.installations.remote.c;
import com.google.firebase.messaging.C2472k;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.medallia.digital.mobilesdk.C2606t1;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p183l7.f;
import p261q7.n;
import p275r5.C3247p;

/* JADX INFO: compiled from: FirebaseInstallations.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f22153m = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f22154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f22155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PersistedInstallation f22156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f22157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n<Q7.a> f22158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f22159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f22160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f22161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f22162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f22163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f22164k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f22165l;

    /* JADX INFO: renamed from: com.google.firebase.installations.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FirebaseInstallations.java */
    public class ThreadFactoryC0271a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f22166a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        @SuppressLint({"ThreadPoolCreation"})
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f22166a.getAndIncrement())));
        }
    }

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f22168b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            f22168b = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22168b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22168b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            f22167a = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22167a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        new ThreadFactoryC0271a();
    }

    @SuppressLint({"ThreadPoolCreation"})
    public a(ExecutorService executorService, Executor executor, f fVar, c cVar, PersistedInstallation persistedInstallation, k kVar, n<Q7.a> nVar, i iVar) {
        this.f22160g = new Object();
        this.f22164k = new HashSet();
        this.f22165l = new ArrayList();
        this.f22154a = fVar;
        this.f22155b = cVar;
        this.f22156c = persistedInstallation;
        this.f22157d = kVar;
        this.f22158e = nVar;
        this.f22159f = iVar;
        this.f22161h = executorService;
        this.f22162i = executor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"ThreadPoolCreation"})
    public a(f fVar, @NonNull N7.b<g> bVar, @NonNull ExecutorService executorService, @NonNull Executor executor) {
        this(executorService, executor, fVar, new c(fVar.f33069a, bVar), new PersistedInstallation(fVar), k.a(), new n((N7.b) new O7.c(fVar, 0)), new i());
        fVar.a();
    }

    @NonNull
    public static a f(@NonNull f fVar) {
        C3247p.a("Null is not a valid value of FirebaseApp.", fVar != null);
        return (a) fVar.c(e.class);
    }

    @Override // O7.e
    @NonNull
    public final K a() {
        g();
        C1246k c1246k = new C1246k();
        O7.f fVar = new O7.f(this.f22157d, c1246k);
        synchronized (this.f22160g) {
            this.f22165l.add(fVar);
        }
        this.f22161h.execute(new h(this, 6));
        return c1246k.f8920a;
    }

    @Override // O7.e
    @NonNull
    public final synchronized d b(@NonNull C2472k c2472k) {
        this.f22164k.add(c2472k);
        return new d(this, c2472k);
    }

    @Override // O7.e
    public final void c() {
        this.f22156c.a().delete();
    }

    public final void d() {
        com.google.firebase.installations.local.b bVarC;
        synchronized (f22153m) {
            try {
                f fVar = this.f22154a;
                fVar.a();
                O7.b bVarA = O7.b.a(fVar.f33069a);
                try {
                    bVarC = this.f22156c.c();
                    if (bVarC.f() == PersistedInstallation.RegistrationStatus.NOT_GENERATED || bVarC.f() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
                        String strH = h(bVarC);
                        PersistedInstallation persistedInstallation = this.f22156c;
                        com.google.firebase.installations.local.a.b bVar = new com.google.firebase.installations.local.a.b((com.google.firebase.installations.local.a) bVarC);
                        bVar.f22178a = strH;
                        bVar.c(PersistedInstallation.RegistrationStatus.UNREGISTERED);
                        bVarC = bVar.a();
                        persistedInstallation.b(bVarC);
                    }
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        k(bVarC);
        this.f22162i.execute(new E(this, 3));
    }

    public final com.google.firebase.installations.local.b e(@NonNull com.google.firebase.installations.local.b bVar) {
        String str;
        String str2;
        TokenResult tokenResultA;
        f fVar = this.f22154a;
        fVar.a();
        String str3 = fVar.f33071c.f33084a;
        String strC = bVar.c();
        f fVar2 = this.f22154a;
        fVar2.a();
        String str4 = fVar2.f33071c.f33091h;
        String strE = bVar.e();
        c cVar = this.f22155b;
        R7.a aVar = cVar.f22207c;
        String str5 = "Firebase Installations Service is unavailable. Please try again later.";
        if (!aVar.a()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlA = c.a("projects/" + str4 + "/installations/" + strC + "/authTokens:generate");
        int i10 = 0;
        while (true) {
            if (i10 > 1) {
                throw new FirebaseInstallationsException(str5, FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionC = cVar.c(urlA, str3);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + strE);
                    httpURLConnectionC.setDoOutput(true);
                    c.h(httpURLConnectionC);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    aVar.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        tokenResultA = c.f(httpURLConnectionC);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        str2 = str5;
                        break;
                    }
                    c.b(httpURLConnectionC, null, str3, str4);
                    str2 = str5;
                    try {
                        if (responseCode == 401 || responseCode == 404) {
                            com.google.firebase.installations.remote.b.C0274b c0274b = new com.google.firebase.installations.remote.b.C0274b();
                            c0274b.f22200b = 0L;
                            c0274b.f22202d = (byte) (c0274b.f22202d | 1);
                            c0274b.f22201c = TokenResult.ResponseCode.AUTH_ERROR;
                            tokenResultA = c0274b.a();
                        } else {
                            if (responseCode == 429) {
                                throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                com.google.firebase.installations.remote.b.C0274b c0274b2 = new com.google.firebase.installations.remote.b.C0274b();
                                c0274b2.f22200b = 0L;
                                c0274b2.f22202d = (byte) (c0274b2.f22202d | 1);
                                c0274b2.f22201c = TokenResult.ResponseCode.BAD_CONFIG;
                                tokenResultA = c0274b2.a();
                            } else {
                                httpURLConnectionC.disconnect();
                                TrafficStats.clearThreadStatsTag();
                                str = str2;
                                i10++;
                                str5 = str;
                            }
                        }
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    } catch (IOException | AssertionError unused) {
                        str = str2;
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                } catch (Throwable th) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused2) {
                str = str5;
            }
        }
        com.google.firebase.installations.remote.b bVar2 = (com.google.firebase.installations.remote.b) tokenResultA;
        int i11 = b.f22168b[bVar2.f22198c.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                com.google.firebase.installations.local.a.b bVarI = bVar.i();
                bVarI.f22184g = "BAD CONFIG";
                bVarI.c(PersistedInstallation.RegistrationStatus.REGISTER_ERROR);
                return bVarI.a();
            }
            if (i11 != 3) {
                throw new FirebaseInstallationsException(str2, FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            synchronized (this) {
                this.f22163j = null;
            }
            com.google.firebase.installations.local.a.b bVarI2 = bVar.i();
            bVarI2.c(PersistedInstallation.RegistrationStatus.NOT_GENERATED);
            return bVarI2.a();
        }
        String str6 = bVar2.f22196a;
        long j10 = bVar2.f22197b;
        k kVar = this.f22157d;
        kVar.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ((S7.b) kVar.f5535a).getClass();
        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
        com.google.firebase.installations.local.a.b bVarI3 = bVar.i();
        bVarI3.f22180c = str6;
        bVarI3.b(j10);
        bVarI3.d(seconds);
        return bVarI3.a();
    }

    public final void g() {
        f fVar = this.f22154a;
        fVar.a();
        C3247p.f(fVar.f33071c.f33085b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fVar.a();
        C3247p.f(fVar.f33071c.f33091h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fVar.a();
        C3247p.f(fVar.f33071c.f33084a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fVar.a();
        String str = fVar.f33071c.f33085b;
        Pattern pattern = k.f5533c;
        C3247p.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        fVar.a();
        C3247p.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", k.f5533c.matcher(fVar.f33071c.f33084a).matches());
    }

    @Override // O7.e
    @NonNull
    public final K getId() {
        String str;
        g();
        synchronized (this) {
            str = this.f22163j;
        }
        if (str != null) {
            return m.e(str);
        }
        C1246k c1246k = new C1246k();
        O7.g gVar = new O7.g(c1246k);
        synchronized (this.f22160g) {
            this.f22165l.add(gVar);
        }
        K k10 = c1246k.f8920a;
        this.f22161h.execute(new F6.m(this, 8));
        return k10;
    }

    public final String h(com.google.firebase.installations.local.b bVar) {
        PublicKey publicKeyGeneratePublic;
        f fVar = this.f22154a;
        boolean zEquals = fVar.getName().equals("CHIME_ANDROID_SDK");
        i iVar = this.f22159f;
        if ((!zEquals && !"[DEFAULT]".equals(fVar.getName())) || bVar.f() != PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
            iVar.getClass();
            return i.a();
        }
        Q7.a aVar = this.f22158e.get();
        T0.f.a<String> aVar2 = Q7.a.f6318d;
        D7.g gVar = aVar.f6320a;
        String strEncodeToString = null;
        String str = (String) gVar.b(aVar2, null);
        if (str == null) {
            String str2 = (String) gVar.b(Q7.a.f6317c, null);
            if (str2 != null) {
                try {
                    publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 8)));
                } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e10) {
                    Log.w("ContentValues", "Invalid key stored " + e10);
                    publicKeyGeneratePublic = null;
                }
                if (publicKeyGeneratePublic != null) {
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
                        bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & C2606t1.f25309c);
                        strEncodeToString = Base64.encodeToString(bArrDigest, 0, 8, 11);
                    } catch (NoSuchAlgorithmException unused) {
                        Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                    }
                }
            }
            str = strEncodeToString;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        iVar.getClass();
        return i.a();
    }

    public final com.google.firebase.installations.local.b i(com.google.firebase.installations.local.b bVar) {
        InstallationResponse installationResponseE;
        String string = null;
        if (bVar.c() != null && bVar.c().length() == 11) {
            Q7.a aVar = this.f22158e.get();
            aVar.getClass();
            for (String str : Q7.a.f6319e) {
                String str2 = (String) aVar.f6320a.b(T0.h.c("|T|" + aVar.f6321b + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str), null);
                if (str2 != null && !str2.isEmpty()) {
                    if (!str2.startsWith("{")) {
                        string = str2;
                        break;
                    }
                    try {
                        string = new JSONObject(str2).getString("token");
                        break;
                    } catch (JSONException unused) {
                        break;
                    }
                }
            }
        }
        f fVar = this.f22154a;
        fVar.a();
        String str3 = fVar.f33071c.f33084a;
        String strC = bVar.c();
        fVar.a();
        String str4 = fVar.f33071c.f33091h;
        fVar.a();
        String str5 = fVar.f33071c.f33085b;
        c cVar = this.f22155b;
        R7.a aVar2 = cVar.f22207c;
        if (!aVar2.a()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlA = c.a("projects/" + str4 + "/installations");
        int i10 = 0;
        while (true) {
            if (i10 > 1) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = cVar.c(urlA, str3);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    c.g(httpURLConnectionC, strC, str5);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    aVar2.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        installationResponseE = c.e(httpURLConnectionC);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    c.b(httpURLConnectionC, str5, str3, str4);
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        com.google.firebase.installations.remote.a.b bVar2 = new com.google.firebase.installations.remote.a.b();
                        com.google.firebase.installations.remote.a aVar3 = new com.google.firebase.installations.remote.a(bVar2.f22192a, bVar2.f22193b, bVar2.f22194c, bVar2.f22195d, InstallationResponse.ResponseCode.BAD_CONFIG);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        installationResponseE = aVar3;
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i10++;
                } catch (Throwable th) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused2) {
            }
        }
        com.google.firebase.installations.remote.a aVar4 = (com.google.firebase.installations.remote.a) installationResponseE;
        int i11 = b.f22167a[aVar4.f22191e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            com.google.firebase.installations.local.a.b bVarI = bVar.i();
            bVarI.f22184g = "BAD CONFIG";
            bVarI.c(PersistedInstallation.RegistrationStatus.REGISTER_ERROR);
            return bVarI.a();
        }
        k kVar = this.f22157d;
        kVar.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ((S7.b) kVar.f5535a).getClass();
        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
        TokenResult tokenResult = aVar4.f22190d;
        String strB = tokenResult.b();
        long jC = tokenResult.c();
        com.google.firebase.installations.local.a.b bVarI2 = bVar.i();
        bVarI2.f22178a = aVar4.f22188b;
        bVarI2.c(PersistedInstallation.RegistrationStatus.REGISTERED);
        bVarI2.f22180c = strB;
        bVarI2.f22181d = aVar4.f22189c;
        bVarI2.b(jC);
        bVarI2.d(seconds);
        return bVarI2.a();
    }

    public final void j(Exception exc) {
        synchronized (this.f22160g) {
            try {
                Iterator it = this.f22165l.iterator();
                while (it.hasNext()) {
                    if (((j) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(com.google.firebase.installations.local.b bVar) {
        synchronized (this.f22160g) {
            try {
                Iterator it = this.f22165l.iterator();
                while (it.hasNext()) {
                    if (((j) it.next()).b(bVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
