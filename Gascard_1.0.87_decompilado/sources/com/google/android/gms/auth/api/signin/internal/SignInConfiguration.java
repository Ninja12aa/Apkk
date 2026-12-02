package com.google.android.gms.auth.api.signin.internal;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import n2.C1483f;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SignInConfiguration extends AbstractC1868a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new C1483f(3);

    /* renamed from: H, reason: collision with root package name */
    public final String f6520H;

    /* renamed from: L, reason: collision with root package name */
    public final GoogleSignInOptions f6521L;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        v.d(str);
        this.f6520H = str;
        this.f6521L = googleSignInOptions;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        GoogleSignInOptions googleSignInOptions = signInConfiguration.f6521L;
        if (this.f6520H.equals(signInConfiguration.f6520H)) {
            GoogleSignInOptions googleSignInOptions2 = this.f6521L;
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
        int hashCode;
        int i6 = 1 * 31;
        int i7 = 0;
        String str = this.f6520H;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i8 = (i6 + hashCode) * 31;
        GoogleSignInOptions googleSignInOptions = this.f6521L;
        if (googleSignInOptions != null) {
            i7 = googleSignInOptions.hashCode();
        }
        return i8 + i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 2, this.f6520H);
        AbstractC0332r8.f(parcel, 5, this.f6521L, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
