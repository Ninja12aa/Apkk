package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class f extends CrashlyticsReport.d.b {

    /* renamed from: a, reason: collision with root package name */
    private final String f10723a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f10724b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends CrashlyticsReport.d.b.a {

        /* renamed from: a, reason: collision with root package name */
        private String f10725a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f10726b;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.d.b.a
        public CrashlyticsReport.d.b a() {
            String str = "";
            if (this.f10725a == null) {
                str = " filename";
            }
            if (this.f10726b == null) {
                str = str + " contents";
            }
            if (str.isEmpty()) {
                return new f(this.f10725a, this.f10726b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.d.b.a
        public CrashlyticsReport.d.b.a b(byte[] bArr) {
            if (bArr != null) {
                this.f10726b = bArr;
                return this;
            }
            throw new NullPointerException("Null contents");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.d.b.a
        public CrashlyticsReport.d.b.a c(String str) {
            if (str != null) {
                this.f10725a = str;
                return this;
            }
            throw new NullPointerException("Null filename");
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.d.b
    public byte[] b() {
        return this.f10724b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.d.b
    public String c() {
        return this.f10723a;
    }

    public boolean equals(Object obj) {
        byte[] b7;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.d.b) {
            CrashlyticsReport.d.b bVar = (CrashlyticsReport.d.b) obj;
            if (this.f10723a.equals(bVar.c())) {
                byte[] bArr = this.f10724b;
                if (bVar instanceof f) {
                    b7 = ((f) bVar).f10724b;
                } else {
                    b7 = bVar.b();
                }
                if (Arrays.equals(bArr, b7)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f10723a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f10724b);
    }

    public String toString() {
        return "File{filename=" + this.f10723a + ", contents=" + Arrays.toString(this.f10724b) + "}";
    }

    private f(String str, byte[] bArr) {
        this.f10723a = str;
        this.f10724b = bArr;
    }
}
