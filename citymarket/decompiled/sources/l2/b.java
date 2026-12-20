package l2;

import aa.k;
import com.google.firebase.crashlytics.CustomKeysAndValues;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.ktx.FirebaseCrashlyticsKt;
import com.google.firebase.ktx.Firebase;
import j2.d;
import java.util.Map;
import k2.f;
import u3.g0;
import x3.e;

/* loaded from: classes.dex */
public final class b extends f implements d {
    private final CustomKeysAndValues H(e eVar) {
        CustomKeysAndValues.Builder builder = new CustomKeysAndValues.Builder();
        for (Map.Entry entry : eVar.a().entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Boolean) {
                builder.putBoolean(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Float) {
                builder.putFloat(str, ((Number) value).floatValue());
            } else if (value instanceof Double) {
                builder.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof Integer) {
                builder.putInt(str, ((Number) value).intValue());
            } else if (value instanceof Long) {
                builder.putLong(str, ((Number) value).longValue());
            } else if (value instanceof String) {
                builder.putString(str, (String) value);
            } else {
                g0.f34465j.i(Logger.TAG, "Key '" + str + "' not added as its value type isn't supported");
            }
        }
        CustomKeysAndValues build = builder.build();
        k.e(build, "builder.build()");
        return build;
    }

    @Override // j2.c, j2.d
    public void a(String str) {
        k.f(str, "userId");
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setUserId(str);
    }

    @Override // j2.d
    public void h(String str) {
        k.f(str, "message");
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).log(str);
    }

    @Override // j2.d
    public void l(String str, String str2) {
        k.f(str, "key");
        k.f(str2, "value");
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setCustomKey(str, str2);
    }

    @Override // j2.d
    public void m(String str, boolean z10) {
        k.f(str, "key");
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setCustomKey(str, z10);
    }

    @Override // j2.d
    public void n(String str, int i10) {
        k.f(str, "key");
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setCustomKey(str, i10);
    }

    @Override // j2.d
    public void o(String str, long j10) {
        k.f(str, "key");
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setCustomKey(str, j10);
    }

    @Override // j2.d
    public void p(String str, float f10) {
        k.f(str, "key");
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setCustomKey(str, f10);
    }

    @Override // j2.d
    public void q(String str, double d10) {
        k.f(str, "key");
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setCustomKey(str, d10);
    }

    @Override // j2.d
    public void r(e eVar) {
        k.f(eVar, "keysAndValues");
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setCustomKeys(H(eVar));
    }

    @Override // j2.d
    public void s(String str) {
        k.f(str, "key");
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setCustomKey(str, "");
    }

    @Override // j2.d
    public boolean t() {
        return FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).didCrashOnPreviousExecution();
    }
}
