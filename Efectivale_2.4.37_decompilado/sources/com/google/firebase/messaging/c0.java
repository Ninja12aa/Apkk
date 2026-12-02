package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.firebase.FirebaseApp;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c0 {

    /* renamed from: a, reason: collision with root package name */
    private final FirebaseApp f11026a;

    /* renamed from: b, reason: collision with root package name */
    private final h0 f11027b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.cloudmessaging.b f11028c;

    /* renamed from: d, reason: collision with root package name */
    private final Provider f11029d;

    /* renamed from: e, reason: collision with root package name */
    private final Provider f11030e;

    /* renamed from: f, reason: collision with root package name */
    private final FirebaseInstallationsApi f11031f;

    c0(FirebaseApp firebaseApp, h0 h0Var, com.google.android.gms.cloudmessaging.b bVar, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi) {
        this.f11026a = firebaseApp;
        this.f11027b = h0Var;
        this.f11028c = bVar;
        this.f11029d = provider;
        this.f11030e = provider2;
        this.f11031f = firebaseInstallationsApi;
    }

    private static String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private com.google.android.gms.tasks.c b(com.google.android.gms.tasks.c cVar) {
        return cVar.g(new Executor() { // from class: com.google.firebase.messaging.b0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        }, new Continuation() { // from class: com.google.firebase.messaging.a0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object a(com.google.android.gms.tasks.c cVar2) {
                return c0.this.g(cVar2);
            }
        });
    }

    private String c() {
        try {
            return a(MessageDigest.getInstance("SHA-1").digest(this.f11026a.l().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String e(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("registration_id");
            if (string != null) {
                return string;
            }
            String string2 = bundle.getString("unregistered");
            if (string2 != null) {
                return string2;
            }
            String string3 = bundle.getString("error");
            if (!"RST".equals(string3)) {
                if (string3 != null) {
                    throw new IOException(string3);
                }
                String obj = bundle.toString();
                Log.w("FirebaseMessaging", "Unexpected response: ".concat(obj), new Throwable());
                throw new IOException("SERVICE_NOT_AVAILABLE");
            }
            throw new IOException("INSTANCE_ID_RESET");
        }
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f(String str) {
        if (!"SERVICE_NOT_AVAILABLE".equals(str) && !"INTERNAL_SERVER_ERROR".equals(str) && !"InternalServerError".equals(str)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00af A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void h(String str, String str2, Bundle bundle) {
        HeartBeatInfo heartBeatInfo;
        HeartBeatInfo.a b7;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f11026a.m().c());
        bundle.putString("gmsv", Integer.toString(this.f11027b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f11027b.a());
        bundle.putString("app_ver_name", this.f11027b.b());
        bundle.putString("firebase-app-name-hash", c());
        try {
            String b8 = ((com.google.firebase.installations.k) com.google.android.gms.tasks.f.a(this.f11031f.a(false))).b();
            if (!TextUtils.isEmpty(b8)) {
                bundle.putString("Goog-Firebase-Installations-Auth", b8);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException e6) {
            e = e6;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
            bundle.putString("appid", (String) com.google.android.gms.tasks.f.a(this.f11031f.getId()));
            bundle.putString("cliv", "fcm-23.0.0");
            heartBeatInfo = (HeartBeatInfo) this.f11030e.get();
            UserAgentPublisher userAgentPublisher = (UserAgentPublisher) this.f11029d.get();
            if (heartBeatInfo != null) {
                return;
            } else {
                return;
            }
        } catch (ExecutionException e7) {
            e = e7;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
            bundle.putString("appid", (String) com.google.android.gms.tasks.f.a(this.f11031f.getId()));
            bundle.putString("cliv", "fcm-23.0.0");
            heartBeatInfo = (HeartBeatInfo) this.f11030e.get();
            UserAgentPublisher userAgentPublisher2 = (UserAgentPublisher) this.f11029d.get();
            if (heartBeatInfo != null) {
            }
        }
        bundle.putString("appid", (String) com.google.android.gms.tasks.f.a(this.f11031f.getId()));
        bundle.putString("cliv", "fcm-23.0.0");
        heartBeatInfo = (HeartBeatInfo) this.f11030e.get();
        UserAgentPublisher userAgentPublisher22 = (UserAgentPublisher) this.f11029d.get();
        if (heartBeatInfo != null && userAgentPublisher22 != null && (b7 = heartBeatInfo.b("fire-iid")) != HeartBeatInfo.a.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(b7.a()));
            bundle.putString("Firebase-Client", userAgentPublisher22.a());
        }
    }

    private com.google.android.gms.tasks.c i(String str, String str2, Bundle bundle) {
        try {
            h(str, str2, bundle);
            return this.f11028c.a(bundle);
        } catch (InterruptedException | ExecutionException e6) {
            return com.google.android.gms.tasks.f.d(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.gms.tasks.c d() {
        return b(i(h0.c(this.f11026a), "*", new Bundle()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ String g(com.google.android.gms.tasks.c cVar) {
        return e((Bundle) cVar.k(IOException.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.gms.tasks.c j(String str, String str2) {
        String str3;
        String str4;
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf(str2);
        if (valueOf.length() != 0) {
            str3 = "/topics/".concat(valueOf);
        } else {
            str3 = new String("/topics/");
        }
        bundle.putString("gcm.topic", str3);
        String valueOf2 = String.valueOf(str2);
        if (valueOf2.length() != 0) {
            str4 = "/topics/".concat(valueOf2);
        } else {
            str4 = new String("/topics/");
        }
        return b(i(str, str4, bundle));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.gms.tasks.c k(String str, String str2) {
        String str3;
        String str4;
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf(str2);
        if (valueOf.length() != 0) {
            str3 = "/topics/".concat(valueOf);
        } else {
            str3 = new String("/topics/");
        }
        bundle.putString("gcm.topic", str3);
        bundle.putString("delete", "1");
        String valueOf2 = String.valueOf(str2);
        if (valueOf2.length() != 0) {
            str4 = "/topics/".concat(valueOf2);
        } else {
            str4 = new String("/topics/");
        }
        return b(i(str, str4, bundle));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c0(FirebaseApp firebaseApp, h0 h0Var, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi) {
        this(firebaseApp, h0Var, new com.google.android.gms.cloudmessaging.b(firebaseApp.j()), provider, provider2, firebaseInstallationsApi);
    }
}
