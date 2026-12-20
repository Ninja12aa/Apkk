package com.google.android.gms.internal.mlkit_common;

import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2059h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18818c;

    public C2059h(Object obj, Object obj2, Object obj3) {
        this.f18816a = obj;
        this.f18817b = obj2;
        this.f18818c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f18816a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.f18817b);
        return new IllegalArgumentException(Dc.a.m(B.l.m("Multiple entries with same key: ", strValueOf, ContainerUtils.KEY_VALUE_DELIMITER, strValueOf2, " and "), String.valueOf(obj), ContainerUtils.KEY_VALUE_DELIMITER, String.valueOf(this.f18818c)));
    }
}
