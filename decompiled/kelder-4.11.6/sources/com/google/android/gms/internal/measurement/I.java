package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public enum I implements InterfaceC0883l0 {
    PURPOSE_RESTRICTION_NOT_ALLOWED(0),
    PURPOSE_RESTRICTION_REQUIRE_CONSENT(1),
    PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST(2),
    PURPOSE_RESTRICTION_UNDEFINED(3),
    UNRECOGNIZED(-1);


    /* renamed from: S, reason: collision with root package name */
    public final int f6886S;

    I(int i5) {
        this.f6886S = i5;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f6886S);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0883l0
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.f6886S;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
