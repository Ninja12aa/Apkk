package com.onesignal;

import android.os.Bundle;

/* loaded from: classes3.dex */
class l implements k {

    /* renamed from: a, reason: collision with root package name */
    private Bundle f25351a = new Bundle();

    l() {
    }

    @Override // com.onesignal.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bundle e() {
        return this.f25351a;
    }

    @Override // com.onesignal.k
    public boolean b(String str, boolean z10) {
        return this.f25351a.getBoolean(str, z10);
    }

    @Override // com.onesignal.k
    public void c(String str, String str2) {
        this.f25351a.putString(str, str2);
    }

    @Override // com.onesignal.k
    public boolean containsKey(String str) {
        return this.f25351a.containsKey(str);
    }

    @Override // com.onesignal.k
    public void d(String str, Long l10) {
        this.f25351a.putLong(str, l10.longValue());
    }

    @Override // com.onesignal.k
    public Integer getInt(String str) {
        return Integer.valueOf(this.f25351a.getInt(str));
    }

    @Override // com.onesignal.k
    public Long getLong(String str) {
        return Long.valueOf(this.f25351a.getLong(str));
    }

    @Override // com.onesignal.k
    public String getString(String str) {
        return this.f25351a.getString(str);
    }
}
