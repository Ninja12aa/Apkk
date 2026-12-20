package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import p211n5.C3117e;

/* JADX INFO: compiled from: GmsRpc.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p183l7.f f22355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f22356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3117e f22357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N7.b<W7.g> f22358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N7.b<HeartBeatInfo> f22359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O7.e f22360f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(p183l7.f fVar, s sVar, N7.b<W7.g> bVar, N7.b<HeartBeatInfo> bVar2, O7.e eVar) {
        this(fVar, sVar, new C3117e(fVar.f33069a), bVar, bVar2, eVar);
        fVar.a();
    }

    public p(p183l7.f fVar, s sVar, C3117e c3117e, N7.b<W7.g> bVar, N7.b<HeartBeatInfo> bVar2, O7.e eVar) {
        this.f22355a = fVar;
        this.f22356b = sVar;
        this.f22357c = c3117e;
        this.f22358d = bVar;
        this.f22359e = bVar2;
        this.f22360f = eVar;
    }

    public final void a(Bundle bundle, String str, boolean z10) {
        String str2;
        String strEncodeToString;
        HeartBeatInfo.HeartBeat heartBeatB;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        p183l7.f fVar = this.f22355a;
        fVar.a();
        bundle.putString("gmp_app_id", fVar.f33071c.f33085b);
        bundle.putString("gmsv", Integer.toString(this.f22356b.c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f22356b.a());
        s sVar = this.f22356b;
        synchronized (sVar) {
            try {
                if (sVar.f22395c == null) {
                    sVar.f();
                }
                str2 = sVar.f22395c;
            } catch (Throwable th) {
                throw th;
            }
        }
        bundle.putString("app_ver_name", str2);
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(this.f22355a.getName().getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        if (z10) {
            p183l7.f fVar2 = this.f22355a;
            fVar2.a();
            bundle.putString("Goog-Api-Key", fVar2.f33071c.f33084a);
        }
        try {
            String strA = ((O7.h) W5.m.a(this.f22360f.a())).a();
            if (TextUtils.isEmpty(strA)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strA);
            }
        } catch (InterruptedException e10) {
            e = e10;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e11) {
            e = e11;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) W5.m.a(this.f22360f.getId()));
        bundle.putString("cliv", "fcm-26.0.1");
        HeartBeatInfo heartBeatInfo = this.f22359e.get();
        W7.g gVar = this.f22358d.get();
        if (heartBeatInfo == null || gVar == null || (heartBeatB = heartBeatInfo.b()) == HeartBeatInfo.HeartBeat.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(heartBeatB.getCode()));
        bundle.putString("Firebase-Client", gVar.a());
    }
}
