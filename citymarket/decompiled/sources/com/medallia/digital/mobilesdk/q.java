package com.medallia.digital.mobilesdk;

import java.io.Serializable;

/* loaded from: classes3.dex */
class q implements Serializable {

    /* renamed from: g, reason: collision with root package name */
    private static final int f24135g = 31;

    /* renamed from: a, reason: collision with root package name */
    private String f24136a;

    /* renamed from: b, reason: collision with root package name */
    private InviteData f24137b;

    /* renamed from: c, reason: collision with root package name */
    private String f24138c;

    /* renamed from: d, reason: collision with root package name */
    private String f24139d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f24140e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f24141f;

    q(AppRatingContract appRatingContract) {
        this.f24136a = appRatingContract.getAppRatingId();
        this.f24137b = appRatingContract.getInviteData();
        this.f24138c = appRatingContract.getAppRatingUrl();
        this.f24139d = appRatingContract.getAppRatingLanguage();
        this.f24140e = appRatingContract.isDarkModeEnabled();
        this.f24141f = appRatingContract.isAppRatingDirectApi();
    }

    String a() {
        return this.f24136a;
    }

    String b() {
        return this.f24139d;
    }

    String c() {
        return this.f24138c;
    }

    InviteData d() {
        return this.f24137b;
    }

    protected boolean e() {
        return this.f24141f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        String str = this.f24136a;
        if (str == null ? qVar.f24136a != null : !str.equals(qVar.f24136a)) {
            return false;
        }
        InviteData inviteData = this.f24137b;
        if (inviteData == null ? qVar.f24137b != null : !inviteData.equals(qVar.f24137b)) {
            return false;
        }
        String str2 = this.f24139d;
        if (str2 == null ? qVar.f24139d != null : !str2.equals(qVar.f24139d)) {
            return false;
        }
        if (this.f24140e != qVar.f24140e) {
            return false;
        }
        String str3 = this.f24138c;
        String str4 = qVar.f24138c;
        return str3 != null ? str3.equals(str4) : str4 == null;
    }

    boolean f() {
        return this.f24140e;
    }

    public int hashCode() {
        String str = this.f24136a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        InviteData inviteData = this.f24137b;
        int hashCode2 = (hashCode + (inviteData != null ? inviteData.hashCode() : 0)) * 31;
        String str2 = this.f24138c;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f24139d;
        return ((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.valueOf(this.f24140e).hashCode();
    }

    void a(AppRatingContract appRatingContract) {
        if (appRatingContract == null) {
            return;
        }
        this.f24136a = appRatingContract.getAppRatingId();
        this.f24137b = appRatingContract.getInviteData();
        this.f24138c = appRatingContract.getAppRatingUrl();
        this.f24139d = appRatingContract.getAppRatingLanguage();
        this.f24140e = appRatingContract.isDarkModeEnabled();
        this.f24141f = appRatingContract.isAppRatingDirectApi();
    }
}
