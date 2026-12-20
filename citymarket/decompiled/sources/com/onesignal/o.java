package com.onesignal;

import android.os.PersistableBundle;

/* loaded from: classes3.dex */
class o implements k {

    /* renamed from: a, reason: collision with root package name */
    private PersistableBundle f25398a = new PersistableBundle();

    o() {
    }

    @Override // com.onesignal.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PersistableBundle e() {
        return this.f25398a;
    }

    @Override // com.onesignal.k
    public boolean b(String str, boolean z10) {
        boolean z11;
        z11 = this.f25398a.getBoolean(str, z10);
        return z11;
    }

    @Override // com.onesignal.k
    public void c(String str, String str2) {
        this.f25398a.putString(str, str2);
    }

    @Override // com.onesignal.k
    public boolean containsKey(String str) {
        return this.f25398a.containsKey(str);
    }

    @Override // com.onesignal.k
    public void d(String str, Long l10) {
        this.f25398a.putLong(str, l10.longValue());
    }

    @Override // com.onesignal.k
    public Integer getInt(String str) {
        return Integer.valueOf(this.f25398a.getInt(str));
    }

    @Override // com.onesignal.k
    public Long getLong(String str) {
        return Long.valueOf(this.f25398a.getLong(str));
    }

    @Override // com.onesignal.k
    public String getString(String str) {
        return this.f25398a.getString(str);
    }
}
