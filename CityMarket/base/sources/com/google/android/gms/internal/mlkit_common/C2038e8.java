package com.google.android.gms.internal.mlkit_common;

import androidx.datastore.preferences.protobuf.C1443e;
import com.google.mlkit.common.sdkinternal.ModelType;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.e8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2038e8 extends q8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzmu f18792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ModelType f18796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final zzna f18797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f18798g;

    public /* synthetic */ C2038e8(zzmu zzmuVar, String str, boolean z10, boolean z11, ModelType modelType, zzna zznaVar, int i10, C2028d8 c2028d8) {
        this.f18792a = zzmuVar;
        this.f18793b = str;
        this.f18794c = z10;
        this.f18795d = z11;
        this.f18796e = modelType;
        this.f18797f = zznaVar;
        this.f18798g = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_common.q8
    public final int a() {
        return this.f18798g;
    }

    @Override // com.google.android.gms.internal.mlkit_common.q8
    public final ModelType b() {
        return this.f18796e;
    }

    @Override // com.google.android.gms.internal.mlkit_common.q8
    public final zzmu c() {
        return this.f18792a;
    }

    @Override // com.google.android.gms.internal.mlkit_common.q8
    public final zzna d() {
        return this.f18797f;
    }

    @Override // com.google.android.gms.internal.mlkit_common.q8
    public final String e() {
        return this.f18793b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q8) {
            q8 q8Var = (q8) obj;
            if (this.f18792a.equals(q8Var.c()) && this.f18793b.equals(q8Var.e()) && this.f18794c == q8Var.g() && this.f18795d == q8Var.f() && this.f18796e.equals(q8Var.b()) && this.f18797f.equals(q8Var.d()) && this.f18798g == q8Var.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_common.q8
    public final boolean f() {
        return this.f18795d;
    }

    @Override // com.google.android.gms.internal.mlkit_common.q8
    public final boolean g() {
        return this.f18794c;
    }

    public final int hashCode() {
        return ((((((((((((this.f18792a.hashCode() ^ 1000003) * 1000003) ^ this.f18793b.hashCode()) * 1000003) ^ (true != this.f18794c ? 1237 : 1231)) * 1000003) ^ (true != this.f18795d ? 1237 : 1231)) * 1000003) ^ this.f18796e.hashCode()) * 1000003) ^ this.f18797f.hashCode()) * 1000003) ^ this.f18798g;
    }

    public final String toString() {
        String string = this.f18792a.toString();
        String string2 = this.f18796e.toString();
        String string3 = this.f18797f.toString();
        StringBuilder sbQ = C1443e.q("RemoteModelLoggingOptions{errorCode=", string, ", tfliteSchemaVersion=");
        sbQ.append(this.f18793b);
        sbQ.append(", shouldLogRoughDownloadTime=");
        sbQ.append(this.f18794c);
        sbQ.append(", shouldLogExactDownloadTime=");
        sbQ.append(this.f18795d);
        sbQ.append(", modelType=");
        sbQ.append(string2);
        sbQ.append(", downloadStatus=");
        sbQ.append(string3);
        sbQ.append(", failureStatusCode=");
        return p183l7.h.g(sbQ, this.f18798g, "}");
    }
}
