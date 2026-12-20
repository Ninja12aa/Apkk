package com.medallia.digital.mobilesdk;

/* JADX INFO: loaded from: classes3.dex */
public class G0 extends A {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f23544g = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FormTriggerType f23548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f23549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f23550f;

    public G0(String str, String str2, String str3, FormTriggerType formTriggerType, long j10, int i10) {
        this.f23545a = str;
        this.f23546b = str2;
        this.f23547c = str3;
        this.f23548d = formTriggerType;
        this.f23549e = j10;
        this.f23550f = i10;
    }

    public String a() {
        return this.f23545a;
    }

    public void a(String str) {
        this.f23545a = str;
    }

    public String b() {
        return this.f23546b;
    }

    public FormTriggerType c() {
        return this.f23548d;
    }

    public int d() {
        return this.f23550f;
    }

    public long e() {
        return this.f23549e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            G0 g10 = (G0) obj;
            String str = this.f23545a;
            if (str == null ? g10.f23545a != null : !str.equals(g10.f23545a)) {
                return false;
            }
            String str2 = this.f23546b;
            if (str2 == null ? g10.f23546b != null : !str2.equals(g10.f23546b)) {
                return false;
            }
            String str3 = this.f23547c;
            if (str3 == null ? g10.f23547c != null : !str3.equals(g10.f23547c)) {
                return false;
            }
            if (this.f23549e == g10.f23549e && this.f23550f == g10.f23550f && this.f23548d.ordinal() == g10.f23548d.ordinal()) {
                return true;
            }
        }
        return false;
    }

    public void f() {
        this.f23550f++;
    }

    @Override // com.medallia.digital.mobilesdk.A
    public A.a getDataTableObjectType() {
        return A.a.Feedback;
    }

    public String getFormId() {
        return this.f23547c;
    }

    public int hashCode() {
        String str = this.f23547c;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f23545a;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f23546b;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f23547c;
        return this.f23548d.hashCode() + ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }
}
