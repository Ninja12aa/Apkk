package com.emarsys.core.storage;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: DefaultKeyValueStore.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ApplySharedPref"})
public class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f16984a;

    public c(SharedPreferences sharedPreferences) {
        p051d3.b.b(sharedPreferences, "Prefs must not be null!");
        this.f16984a = sharedPreferences;
    }

    @Override // com.emarsys.core.storage.f
    public final String a(String str) {
        return this.f16984a.getString(str, null);
    }

    @Override // com.emarsys.core.storage.f
    public final void putString(String str, String str2) {
        p051d3.b.b(str2, "Value must not be null!");
        this.f16984a.edit().putString(str, str2).commit();
    }
}
