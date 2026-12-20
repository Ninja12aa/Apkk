package com.onesignal;

import android.content.Context;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessaging;
import com.onesignal.w3;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes3.dex */
class q4 extends p4 {

    /* renamed from: f, reason: collision with root package name */
    private FirebaseApp f25524f;

    /* renamed from: g, reason: collision with root package name */
    private final Context f25525g;

    /* renamed from: h, reason: collision with root package name */
    private final a f25526h;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f25527a;

        /* renamed from: b, reason: collision with root package name */
        private final String f25528b;

        /* renamed from: c, reason: collision with root package name */
        private final String f25529c;

        a() {
            this(null, null, null);
        }

        a(String str, String str2, String str3) {
            this.f25527a = str == null ? "onesignal-shared-public" : str;
            this.f25528b = str2 == null ? "1:754795614042:android:c682b8144a8dd52bc1ad63" : str2;
            this.f25529c = str3 == null ? new String(Base64.decode("QUl6YVN5QW5UTG41LV80TWMyYTJQLWRLVWVFLWFCdGd5Q3JqbFlV", 0)) : str3;
        }
    }

    q4(Context context, a aVar) {
        this.f25525g = context;
        if (aVar == null) {
            this.f25526h = new a();
        } else {
            this.f25526h = aVar;
        }
    }

    private String l(String str) {
        try {
            int i10 = FirebaseInstanceId.f8788a;
            Object invoke = FirebaseInstanceId.class.getMethod("getInstance", FirebaseApp.class).invoke(null, this.f25524f);
            return (String) invoke.getClass().getMethod("getToken", String.class, String.class).invoke(invoke, str, FirebaseMessaging.INSTANCE_ID_SCOPE);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            throw new Error("Reflection error on FirebaseInstanceId.getInstance(firebaseApp).getToken(senderId, FirebaseMessaging.INSTANCE_ID_SCOPE)", e10);
        }
    }

    private String m() {
        Task<String> token = ((FirebaseMessaging) this.f25524f.get(FirebaseMessaging.class)).getToken();
        try {
            return (String) Tasks.await(token);
        } catch (ExecutionException unused) {
            throw token.getException();
        }
    }

    private void n(String str) {
        if (this.f25524f != null) {
            return;
        }
        this.f25524f = FirebaseApp.initializeApp(this.f25525g, new FirebaseOptions.Builder().setGcmSenderId(str).setApplicationId(this.f25526h.f25528b).setApiKey(this.f25526h.f25529c).setProjectId(this.f25526h.f25527a).build(), "ONESIGNAL_SDK_FCM_APP_NAME");
    }

    @Override // com.onesignal.p4
    String f() {
        return FirebaseMessaging.INSTANCE_ID_SCOPE;
    }

    @Override // com.onesignal.p4
    String g(String str) {
        n(str);
        try {
            return m();
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
            w3.a(w3.w.INFO, "FirebaseMessaging.getToken not found, attempting to use FirebaseInstanceId.getToken");
            return l(str);
        }
    }
}
