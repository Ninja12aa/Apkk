package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.h6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0849h6 extends AbstractC0859i6 {

    /* renamed from: W, reason: collision with root package name */
    public volatile String f7360W;

    /* renamed from: X, reason: collision with root package name */
    public final String f7361X;

    public C0849h6(String str, C2.k kVar, String str2) {
        super(str, kVar);
        this.f7361X = str2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object a() {
        return this.f7361X;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object c(Object obj) {
        return (String) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ Object d() {
        return this.f7360W;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* synthetic */ void e(Object obj) {
        this.f7360W = (String) obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0859i6
    public final /* bridge */ /* synthetic */ Object b(String str) {
        return str;
    }
}
