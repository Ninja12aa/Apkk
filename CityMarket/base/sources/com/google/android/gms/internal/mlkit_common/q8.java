package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.sdkinternal.ModelType;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q8 {
    public static C2018c8 h() {
        C2018c8 c2018c8 = new C2018c8();
        c2018c8.f18777b = "NA";
        c2018c8.f18778c = false;
        byte b10 = (byte) (c2018c8.f18783h | 1);
        c2018c8.f18779d = false;
        byte b11 = (byte) (b10 | 2);
        c2018c8.f18783h = b11;
        ModelType modelType = ModelType.UNKNOWN;
        if (modelType == null) {
            throw new NullPointerException("Null modelType");
        }
        c2018c8.f18780e = modelType;
        zzmu zzmuVar = zzmu.NO_ERROR;
        if (zzmuVar == null) {
            throw new NullPointerException("Null errorCode");
        }
        c2018c8.f18776a = zzmuVar;
        zzna zznaVar = zzna.UNKNOWN_STATUS;
        if (zznaVar == null) {
            throw new NullPointerException("Null downloadStatus");
        }
        c2018c8.f18781f = zznaVar;
        c2018c8.f18782g = 0;
        c2018c8.f18783h = (byte) (b11 | 4);
        return c2018c8;
    }

    public abstract int a();

    public abstract ModelType b();

    public abstract zzmu c();

    public abstract zzna d();

    public abstract String e();

    public abstract boolean f();

    public abstract boolean g();
}
