package com.emarsys.core.storage;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: StringStorage.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends a<String, SharedPreferences> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16992c;

    public k(j jVar, SharedPreferences sharedPreferences) {
        super(sharedPreferences);
        p051d3.b.b(jVar, "Key must not be null!");
        p051d3.b.b(sharedPreferences, "Store must not be null!");
        p051d3.b.b(jVar.getKey(), "Key.getKey() must not be null!");
        this.f16992c = jVar.getKey();
    }

    @Override // com.emarsys.core.storage.a
    public final void a(Object obj, Object obj2) {
        ((SharedPreferences) obj).edit().putString(this.f16992c, (String) obj2).apply();
    }

    @Override // com.emarsys.core.storage.a
    public final Object b(Object obj) {
        return ((SharedPreferences) obj).getString(this.f16992c, null);
    }

    @Override // com.emarsys.core.storage.a
    public final void c(Object obj) {
        ((SharedPreferences) obj).edit().remove(this.f16992c).apply();
    }
}
