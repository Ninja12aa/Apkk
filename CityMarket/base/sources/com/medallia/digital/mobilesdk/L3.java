package com.medallia.digital.mobilesdk;

/* JADX INFO: loaded from: classes3.dex */
class L3 extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f23946c = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23948b;

    public L3(String str, String str2) {
        this.f23948b = str;
        this.f23947a = str2;
    }

    public String a() {
        return this.f23948b;
    }

    public void a(String str) {
        this.f23948b = str;
    }

    public String b() {
        return this.f23947a;
    }

    public void b(String str) {
        this.f23947a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            L3 l9 = (L3) obj;
            String str = this.f23947a;
            if (str == null ? l9.f23947a != null : !str.equals(l9.f23947a)) {
                return false;
            }
            String str2 = this.f23948b;
            if (str2 != null) {
                return str2.equals(l9.f23948b);
            }
            if (l9.f23948b == null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.A
    public A.a getDataTableObjectType() {
        return A.a.Template;
    }

    public int hashCode() {
        String str = this.f23947a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f23948b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
