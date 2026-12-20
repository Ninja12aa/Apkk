package p039c7;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* JADX INFO: compiled from: SharedPrefKeysetWriter.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences.Editor f16535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16536b;

    public e(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f16536b = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f16535a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f16535a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }
}
