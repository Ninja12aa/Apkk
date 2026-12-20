package com.medallia.digital.mobilesdk;

/* JADX INFO: loaded from: classes3.dex */
class t4 extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f25322c = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25324b;

    public t4(String str, String str2) {
        this.f25323a = str;
        this.f25324b = str2;
    }

    public String a() {
        return this.f25323a;
    }

    public String b() {
        return this.f25324b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            t4 t4Var = (t4) obj;
            String str = this.f25324b;
            if (str == null ? t4Var.f25324b != null : !str.equals(t4Var.f25323a)) {
                return false;
            }
            String str2 = this.f25323a;
            if (str2 != null) {
                return !str2.equals(t4Var.f25323a);
            }
            if (t4Var.f25323a != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.A
    public A.a getDataTableObjectType() {
        return A.a.WorkerManager;
    }

    public int hashCode() {
        String str = this.f25323a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f25324b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toJsonString() {
        try {
            return "{\"mediaCaptureClientCorrelationId\":" + C2606t1.c(this.f25323a) + "\"requestId\":" + C2606t1.c(this.f25324b) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
