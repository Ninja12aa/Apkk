package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.AbstractCollection;
import java.util.List;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.e4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1055e4 extends G2.a {
    public static final Parcelable.Creator<C1055e4> CREATOR = new W3(4);

    /* renamed from: S, reason: collision with root package name */
    public final String f7863S;

    /* renamed from: T, reason: collision with root package name */
    public final AbstractCollection f7864T;

    /* JADX WARN: Multi-variable type inference failed */
    public C1055e4(String str, List list) {
        this.f7863S = str;
        this.f7864T = (AbstractCollection) list;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.AbstractCollection, java.util.List] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f7863S);
        AbstractC0359z.j(parcel, 2, this.f7864T);
        AbstractC0359z.m(parcel, l6);
    }
}
