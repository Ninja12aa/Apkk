package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;

/* loaded from: classes3.dex */
class w8 extends a0 {

    /* renamed from: c, reason: collision with root package name */
    private static final int f24736c = 31;

    /* renamed from: a, reason: collision with root package name */
    private final String f24737a;

    /* renamed from: b, reason: collision with root package name */
    private final String f24738b;

    public w8(String str, String str2) {
        this.f24737a = str;
        this.f24738b = str2;
    }

    public String a() {
        return this.f24737a;
    }

    public String b() {
        return this.f24738b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        w8 w8Var = (w8) obj;
        String str = this.f24738b;
        if (str == null ? w8Var.f24738b != null : !str.equals(w8Var.f24737a)) {
            return false;
        }
        String str2 = this.f24737a;
        String str3 = w8Var.f24737a;
        if (str2 != null) {
            if (!str2.equals(str3)) {
                return true;
            }
        } else if (str3 != null) {
            return true;
        }
        return false;
    }

    @Override // com.medallia.digital.mobilesdk.a0
    protected a0.a getDataTableObjectType() {
        return a0.a.WorkerManager;
    }

    public int hashCode() {
        String str = this.f24737a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f24738b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    String toJsonString() {
        try {
            return "{\"mediaCaptureClientCorrelationId\":" + j3.c(this.f24737a) + "\"requestId\":" + j3.c(this.f24738b) + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }
}
