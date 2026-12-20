package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;

/* loaded from: classes3.dex */
class o7 extends a0 {

    /* renamed from: c, reason: collision with root package name */
    private static final int f24010c = 31;

    /* renamed from: a, reason: collision with root package name */
    private String f24011a;

    /* renamed from: b, reason: collision with root package name */
    private String f24012b;

    protected o7(String str, String str2) {
        this.f24012b = str;
        this.f24011a = str2;
    }

    protected String a() {
        return this.f24012b;
    }

    protected String b() {
        return this.f24011a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o7 o7Var = (o7) obj;
        String str = this.f24011a;
        if (str == null ? o7Var.f24011a != null : !str.equals(o7Var.f24011a)) {
            return false;
        }
        String str2 = this.f24012b;
        String str3 = o7Var.f24012b;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    @Override // com.medallia.digital.mobilesdk.a0
    protected a0.a getDataTableObjectType() {
        return a0.a.Template;
    }

    public int hashCode() {
        String str = this.f24011a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f24012b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    protected void a(String str) {
        this.f24012b = str;
    }

    protected void b(String str) {
        this.f24011a = str;
    }
}
