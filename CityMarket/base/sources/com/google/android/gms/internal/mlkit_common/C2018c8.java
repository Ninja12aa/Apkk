package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.sdkinternal.ModelType;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.c8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2018c8 extends p8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zzmu f18776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ModelType f18780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public zzna f18781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f18783h;

    public final C2038e8 a() {
        zzmu zzmuVar;
        String str;
        ModelType modelType;
        zzna zznaVar;
        if (this.f18783h == 7 && (zzmuVar = this.f18776a) != null && (str = this.f18777b) != null && (modelType = this.f18780e) != null && (zznaVar = this.f18781f) != null) {
            return new C2038e8(zzmuVar, str, this.f18778c, this.f18779d, modelType, zznaVar, this.f18782g, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f18776a == null) {
            sb2.append(" errorCode");
        }
        if (this.f18777b == null) {
            sb2.append(" tfliteSchemaVersion");
        }
        if ((this.f18783h & 1) == 0) {
            sb2.append(" shouldLogRoughDownloadTime");
        }
        if ((this.f18783h & 2) == 0) {
            sb2.append(" shouldLogExactDownloadTime");
        }
        if (this.f18780e == null) {
            sb2.append(" modelType");
        }
        if (this.f18781f == null) {
            sb2.append(" downloadStatus");
        }
        if ((this.f18783h & 4) == 0) {
            sb2.append(" failureStatusCode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
