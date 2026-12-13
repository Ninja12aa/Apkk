package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.ReflectedParcelable;
import o3.s;
import p8.a;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class SignInConfiguration extends AbstractC1390a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new s(18);

    /* renamed from: a, reason: collision with root package name */
    public final String f9963a;

    /* renamed from: b, reason: collision with root package name */
    public final GoogleSignInOptions f9964b;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        D.d(str);
        this.f9963a = str;
        this.f9964b = googleSignInOptions;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f9963a.equals(signInConfiguration.f9963a)) {
            GoogleSignInOptions googleSignInOptions = signInConfiguration.f9964b;
            GoogleSignInOptions googleSignInOptions2 = this.f9964b;
            if (googleSignInOptions2 == null) {
                if (googleSignInOptions == null) {
                    return true;
                }
            } else if (googleSignInOptions2.equals(googleSignInOptions)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = 1 * 31;
        String str = this.f9963a;
        int hashCode = (i9 + (str == null ? 0 : str.hashCode())) * 31;
        GoogleSignInOptions googleSignInOptions = this.f9964b;
        return hashCode + (googleSignInOptions != null ? googleSignInOptions.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        a.L(parcel, 2, this.f9963a, false);
        a.K(parcel, 5, this.f9964b, i9, false);
        a.S(R8, parcel);
    }
}
