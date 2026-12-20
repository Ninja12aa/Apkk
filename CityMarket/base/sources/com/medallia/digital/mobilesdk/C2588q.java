package com.medallia.digital.mobilesdk;

import java.io.Serializable;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2588q implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f25245g = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InviteData f25247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f25250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f25251f;

    public C2588q(AppRatingContract appRatingContract) {
        this.f25246a = appRatingContract.getAppRatingId();
        this.f25247b = appRatingContract.getInviteData();
        this.f25248c = appRatingContract.getAppRatingUrl();
        this.f25249d = appRatingContract.getAppRatingLanguage();
        this.f25250e = appRatingContract.isDarkModeEnabled();
        this.f25251f = appRatingContract.isAppRatingDirectApi();
    }

    public String a() {
        return this.f25246a;
    }

    public void a(AppRatingContract appRatingContract) {
        if (appRatingContract == null) {
            return;
        }
        this.f25246a = appRatingContract.getAppRatingId();
        this.f25247b = appRatingContract.getInviteData();
        this.f25248c = appRatingContract.getAppRatingUrl();
        this.f25249d = appRatingContract.getAppRatingLanguage();
        this.f25250e = appRatingContract.isDarkModeEnabled();
        this.f25251f = appRatingContract.isAppRatingDirectApi();
    }

    public String b() {
        return this.f25249d;
    }

    public String c() {
        return this.f25248c;
    }

    public InviteData d() {
        return this.f25247b;
    }

    public boolean e() {
        return this.f25251f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C2588q c2588q = (C2588q) obj;
            String str = this.f25246a;
            if (str == null ? c2588q.f25246a != null : !str.equals(c2588q.f25246a)) {
                return false;
            }
            InviteData inviteData = this.f25247b;
            if (inviteData == null ? c2588q.f25247b != null : !inviteData.equals(c2588q.f25247b)) {
                return false;
            }
            String str2 = this.f25249d;
            if (str2 == null ? c2588q.f25249d != null : !str2.equals(c2588q.f25249d)) {
                return false;
            }
            if (this.f25250e != c2588q.f25250e) {
                return false;
            }
            String str3 = this.f25248c;
            if (str3 != null) {
                return str3.equals(c2588q.f25248c);
            }
            if (c2588q.f25248c == null) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f25250e;
    }

    public int hashCode() {
        String str = this.f25246a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        InviteData inviteData = this.f25247b;
        int iHashCode2 = (iHashCode + (inviteData != null ? inviteData.hashCode() : 0)) * 31;
        String str2 = this.f25248c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f25249d;
        return Boolean.valueOf(this.f25250e).hashCode() + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }
}
