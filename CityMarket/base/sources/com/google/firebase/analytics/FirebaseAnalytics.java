package com.google.firebase.analytics;

import S5.S4;
import W5.m;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.B5;
import com.google.android.gms.internal.measurement.C1860s6;
import com.google.android.gms.internal.measurement.I5;
import com.google.android.gms.internal.measurement.K5;
import java.util.HashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p183l7.f;
import p197m7.a;
import p197m7.d;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile FirebaseAnalytics f21412c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1860s6 f21413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f21414b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@24.0.0 */
    public enum ConsentStatus {
        GRANTED,
        DENIED
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@24.0.0 */
    public enum ConsentType {
        AD_STORAGE,
        ANALYTICS_STORAGE,
        AD_USER_DATA,
        AD_PERSONALIZATION
    }

    public FirebaseAnalytics(C1860s6 c1860s6) {
        C3247p.h(c1860s6);
        this.f21413a = c1860s6;
    }

    @NonNull
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context context) {
        if (f21412c == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f21412c == null) {
                        f21412c = new FirebaseAnalytics(C1860s6.c(context, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f21412c;
    }

    @Keep
    public static S4 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        C1860s6 c1860s6C = C1860s6.c(context, bundle);
        if (c1860s6C == null) {
            return null;
        }
        return new d(c1860s6C);
    }

    public final void a(@NonNull HashMap map) {
        Bundle bundle = new Bundle();
        ConsentStatus consentStatus = (ConsentStatus) map.get(ConsentType.AD_STORAGE);
        if (consentStatus != null) {
            int iOrdinal = consentStatus.ordinal();
            if (iOrdinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (iOrdinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        ConsentStatus consentStatus2 = (ConsentStatus) map.get(ConsentType.ANALYTICS_STORAGE);
        if (consentStatus2 != null) {
            int iOrdinal2 = consentStatus2.ordinal();
            if (iOrdinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (iOrdinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        ConsentStatus consentStatus3 = (ConsentStatus) map.get(ConsentType.AD_USER_DATA);
        if (consentStatus3 != null) {
            int iOrdinal3 = consentStatus3.ordinal();
            if (iOrdinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (iOrdinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        ConsentStatus consentStatus4 = (ConsentStatus) map.get(ConsentType.AD_PERSONALIZATION);
        if (consentStatus4 != null) {
            int iOrdinal4 = consentStatus4.ordinal();
            if (iOrdinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (iOrdinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        C1860s6 c1860s6 = this.f21413a;
        c1860s6.getClass();
        c1860s6.a(new K5(c1860s6, bundle));
    }

    public final ExecutorService b() {
        a aVar;
        synchronized (FirebaseAnalytics.class) {
            try {
                if (this.f21414b == null) {
                    this.f21414b = new a(this, 0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                }
                aVar = this.f21414b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @NonNull
    @Keep
    public String getFirebaseInstanceId() {
        try {
            Object obj = com.google.firebase.installations.a.f22153m;
            return (String) m.b(com.google.firebase.installations.a.f(f.e()).getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw new IllegalStateException(e10);
        } catch (ExecutionException e11) {
            throw new IllegalStateException(e11.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(@NonNull Activity activity, String str, String str2) {
        B5 b5T = B5.t(activity);
        C1860s6 c1860s6 = this.f21413a;
        c1860s6.getClass();
        c1860s6.a(new I5(c1860s6, b5T, str, str2));
    }
}
