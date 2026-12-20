package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;

/* loaded from: classes3.dex */
class a2 extends a0 {

    /* renamed from: g, reason: collision with root package name */
    private static final int f22974g = 31;

    /* renamed from: a, reason: collision with root package name */
    private String f22975a;

    /* renamed from: b, reason: collision with root package name */
    private final String f22976b;

    /* renamed from: c, reason: collision with root package name */
    private final String f22977c;

    /* renamed from: d, reason: collision with root package name */
    private final FormTriggerType f22978d;

    /* renamed from: e, reason: collision with root package name */
    private final long f22979e;

    /* renamed from: f, reason: collision with root package name */
    private int f22980f;

    a2(String str, String str2, String str3, FormTriggerType formTriggerType, long j10, int i10) {
        this.f22975a = str;
        this.f22976b = str2;
        this.f22977c = str3;
        this.f22978d = formTriggerType;
        this.f22979e = j10;
        this.f22980f = i10;
    }

    protected String a() {
        return this.f22975a;
    }

    protected String b() {
        return this.f22976b;
    }

    protected FormTriggerType c() {
        return this.f22978d;
    }

    public int d() {
        return this.f22980f;
    }

    protected long e() {
        return this.f22979e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a2 a2Var = (a2) obj;
        String str = this.f22975a;
        if (str == null ? a2Var.f22975a != null : !str.equals(a2Var.f22975a)) {
            return false;
        }
        String str2 = this.f22976b;
        if (str2 == null ? a2Var.f22976b != null : !str2.equals(a2Var.f22976b)) {
            return false;
        }
        String str3 = this.f22977c;
        if (str3 == null ? a2Var.f22977c == null : str3.equals(a2Var.f22977c)) {
            return this.f22979e == a2Var.f22979e && this.f22980f == a2Var.f22980f && this.f22978d.ordinal() == a2Var.f22978d.ordinal();
        }
        return false;
    }

    protected void f() {
        this.f22980f++;
    }

    @Override // com.medallia.digital.mobilesdk.a0
    protected a0.a getDataTableObjectType() {
        return a0.a.Feedback;
    }

    protected String getFormId() {
        return this.f22977c;
    }

    public int hashCode() {
        String str = this.f22977c;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f22975a;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f22976b;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f22977c;
        return ((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.f22978d.hashCode();
    }

    public void a(String str) {
        this.f22975a = str;
    }
}
