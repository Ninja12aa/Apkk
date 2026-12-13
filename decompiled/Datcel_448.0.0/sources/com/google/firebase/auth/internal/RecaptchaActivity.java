package com.google.firebase.auth.internal;

import B3.b;
import Q4.i;
import U4.c;
import U4.e;
import Y4.C0342u;
import Y4.C0343v;
import Y4.G;
import Y4.I;
import Y4.O;
import Y4.P;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.internal.p002firebaseauthapi.zza;
import com.google.android.gms.internal.p002firebaseauthapi.zzaeh;
import com.google.android.gms.internal.p002firebaseauthapi.zzaej;
import com.google.android.gms.internal.p002firebaseauthapi.zzaem;
import com.google.android.gms.internal.p002firebaseauthapi.zzaev;
import com.google.android.gms.internal.p002firebaseauthapi.zzaga;
import com.google.android.gms.internal.p002firebaseauthapi.zzagd;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import l0.AbstractActivityC0918A;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1195i;
import s0.C1227b;

/* loaded from: classes.dex */
public class RecaptchaActivity extends AbstractActivityC0918A implements zzaej {

    /* renamed from: L, reason: collision with root package name */
    public static long f10949L;

    /* renamed from: M, reason: collision with root package name */
    public static final I f10950M = I.f7909c;

    /* renamed from: K, reason: collision with root package name */
    public boolean f10951K = false;

    @Override // l0.AbstractActivityC0918A, f.l, I.AbstractActivityC0059h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (!"com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(action) && !"android.intent.action.VIEW".equals(action)) {
            Log.e("RecaptchaActivity", "Could not do operation - unknown action: " + action);
            t();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f10949L < 30000) {
            Log.e("RecaptchaActivity", "Could not start operation - already in progress");
            return;
        }
        f10949L = currentTimeMillis;
        if (bundle != null) {
            this.f10951K = bundle.getBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW");
        }
    }

    @Override // f.l, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // l0.AbstractActivityC0918A, android.app.Activity
    public final void onResume() {
        RecaptchaActivity recaptchaActivity;
        String str;
        super.onResume();
        if (!"android.intent.action.VIEW".equals(getIntent().getAction())) {
            if (this.f10951K) {
                t();
                return;
            }
            Intent intent = getIntent();
            String packageName = getPackageName();
            try {
                String lowerCase = b.a(b.c(this, packageName)).toLowerCase(Locale.US);
                i g2 = i.g(intent.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME"));
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(g2);
                if (zzagd.zza(g2)) {
                    recaptchaActivity = this;
                    g2.b();
                    zza(r(Uri.parse(zzagd.zza(g2.f5450c.f5458a)).buildUpon(), getIntent(), packageName, lowerCase).build(), packageName, firebaseAuth.f10941v);
                } else {
                    recaptchaActivity = this;
                    new zzaeh(packageName, lowerCase, intent, g2, recaptchaActivity).executeOnExecutor(firebaseAuth.f10944y, new Void[0]);
                }
            } catch (PackageManager.NameNotFoundException e9) {
                recaptchaActivity = this;
                Log.e("RecaptchaActivity", "Could not get package signature: " + packageName + StringUtils.SPACE + String.valueOf(e9));
                zzaem.zzb(this, packageName);
            }
            recaptchaActivity.f10951K = true;
            return;
        }
        Intent intent2 = getIntent();
        if (intent2.hasExtra("firebaseError")) {
            s(G.a(intent2.getStringExtra("firebaseError")));
            return;
        }
        if (!intent2.hasExtra("link") || !intent2.hasExtra("eventId")) {
            t();
            return;
        }
        String stringExtra = intent2.getStringExtra("link");
        O o8 = O.f7924a;
        Context applicationContext = getApplicationContext();
        String packageName2 = getPackageName();
        String stringExtra2 = intent2.getStringExtra("eventId");
        synchronized (o8) {
            D.d(packageName2);
            D.d(stringExtra2);
            SharedPreferences a2 = O.a(applicationContext, packageName2);
            String str2 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".OPERATION";
            str = null;
            String string = a2.getString(str2, null);
            String str3 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".FIREBASE_APP_NAME";
            String string2 = a2.getString(str3, null);
            SharedPreferences.Editor edit = a2.edit();
            edit.remove(str2);
            edit.remove(str3);
            edit.apply();
            if (!TextUtils.isEmpty(string)) {
                str = string2;
            }
        }
        if (TextUtils.isEmpty(str)) {
            Log.e("RecaptchaActivity", "Failed to find registration for this event - failing to prevent session injection.");
            s(AbstractC1195i.w("Failed to find registration for this reCAPTCHA event"));
        }
        if (intent2.getBooleanExtra("encryptionEnabled", true)) {
            stringExtra = P.a(getApplicationContext(), i.g(str).h()).c(stringExtra);
        }
        String queryParameter = Uri.parse(stringExtra).getQueryParameter("recaptchaToken");
        f10949L = 0L;
        this.f10951K = false;
        Intent intent3 = new Intent();
        intent3.putExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN", queryParameter);
        intent3.putExtra("com.google.firebase.auth.internal.OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
        intent3.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (C1227b.a(this).c(intent3)) {
            f10950M.a(this);
        } else {
            SharedPreferences.Editor edit2 = getApplicationContext().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
            edit2.putString("recaptchaToken", queryParameter);
            edit2.putString("operation", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
            edit2.putLong("timestamp", System.currentTimeMillis());
            edit2.commit();
        }
        finish();
    }

    @Override // f.l, I.AbstractActivityC0059h, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW", this.f10951K);
    }

    public final Uri.Builder r(Uri.Builder builder, Intent intent, String str, String str2) {
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String uuid = UUID.randomUUID().toString();
        String stringExtra2 = intent.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        String stringExtra3 = intent.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME");
        i g2 = i.g(stringExtra3);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(g2);
        O o8 = O.f7924a;
        Context applicationContext = getApplicationContext();
        synchronized (o8) {
            D.d(str);
            D.d(uuid);
            SharedPreferences a2 = O.a(applicationContext, str);
            O.b(a2);
            SharedPreferences.Editor edit = a2.edit();
            edit.putString("com.google.firebase.auth.internal.EVENT_ID." + uuid + ".OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
            edit.putString("com.google.firebase.auth.internal.EVENT_ID." + uuid + ".FIREBASE_APP_NAME", stringExtra3);
            edit.apply();
        }
        String b9 = P.a(getApplicationContext(), g2.h()).b();
        if (TextUtils.isEmpty(b9)) {
            Log.e("RecaptchaActivity", "Could not generate an encryption key for reCAPTCHA - cancelling flow.");
            s(AbstractC1195i.w("Failed to generate/retrieve public encryption key for reCAPTCHA flow."));
            return null;
        }
        builder.appendQueryParameter("apiKey", stringExtra).appendQueryParameter("authType", "verifyApp").appendQueryParameter("apn", str).appendQueryParameter("hl", !TextUtils.isEmpty(firebaseAuth.a()) ? firebaseAuth.a() : zzaev.zza()).appendQueryParameter("eventId", uuid).appendQueryParameter("v", "X" + stringExtra2).appendQueryParameter("eid", "p").appendQueryParameter("appName", stringExtra3).appendQueryParameter("sha1Cert", str2).appendQueryParameter("publicKey", b9);
        return builder;
    }

    public final void s(Status status) {
        f10949L = 0L;
        this.f10951K = false;
        Intent intent = new Intent();
        HashMap hashMap = G.f7908a;
        Parcel obtain = Parcel.obtain();
        status.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        intent.putExtra("com.google.firebase.auth.internal.STATUS", marshall);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        C1227b.a(this).c(intent);
        f10950M.a(this);
        finish();
    }

    public final void t() {
        f10949L = 0L;
        this.f10951K = false;
        Intent intent = new Intent();
        intent.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        C1227b.a(this).c(intent);
        f10950M.a(this);
        finish();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaej
    public final Uri.Builder zza(Intent intent, String str, String str2) {
        return r(new Uri.Builder().scheme("https").appendPath("__").appendPath("auth").appendPath("handler"), intent, str, str2);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaej
    public final String zza(String str) {
        String zza = zzaga.zza("firebear.identityToolkit");
        if (TextUtils.isEmpty(zza)) {
            return zzagd.zzb(str);
        }
        e.o("Found hermetic configuration for identityToolkit URL: ", zza, "RecaptchaActivity");
        return zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaej
    public final HttpURLConnection zza(URL url) {
        try {
            return (HttpURLConnection) zza.zza().zza(url, "client-firebase-auth-api");
        } catch (IOException unused) {
            zzaej.zza.c("Error generating connection", new Object[0]);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaej
    public final void zza(String str, Status status) {
        if (status == null) {
            t();
        } else {
            s(status);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaej
    public final void zza(Uri uri, String str, B5.b bVar) {
        Task forResult;
        W4.b bVar2 = (W4.b) bVar.get();
        if (bVar2 != null) {
            Task b9 = ((c) bVar2).b(false);
            C0342u c0342u = new C0342u(1);
            c0342u.f8015b = uri;
            forResult = b9.continueWith(c0342u);
        } else {
            forResult = Tasks.forResult(uri);
        }
        C0343v c0343v = new C0343v(1);
        c0343v.f8018c = this;
        c0343v.f8017b = str;
        forResult.addOnCompleteListener(c0343v);
    }
}
