package H1;

import N1.AbstractC0166g;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import x1.W;

/* renamed from: H1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0155l implements Parcelable {
    public static final Parcelable.Creator<C0155l> CREATOR = new e3.H(17);

    /* renamed from: S, reason: collision with root package name */
    public final String f1942S;

    /* renamed from: T, reason: collision with root package name */
    public final String f1943T;

    /* renamed from: U, reason: collision with root package name */
    public final C0157n f1944U;

    /* renamed from: V, reason: collision with root package name */
    public final C0156m f1945V;

    /* renamed from: W, reason: collision with root package name */
    public final String f1946W;

    public C0155l(String str, String expectedNonce) {
        kotlin.jvm.internal.l.f(expectedNonce, "expectedNonce");
        AbstractC0166g.l(str, "token");
        AbstractC0166g.l(expectedNonce, "expectedNonce");
        boolean z2 = false;
        List m6 = a5.o.m(str, new String[]{"."}, 0, 6);
        if (m6.size() != 3) {
            throw new IllegalArgumentException("Invalid IdToken string");
        }
        String str2 = (String) m6.get(0);
        String str3 = (String) m6.get(1);
        String str4 = (String) m6.get(2);
        this.f1942S = str;
        this.f1943T = expectedNonce;
        C0157n c0157n = new C0157n(str2);
        this.f1944U = c0157n;
        this.f1945V = new C0156m(str3, expectedNonce);
        try {
            String b2 = U1.b.b(c0157n.f1969U);
            if (b2 != null) {
                z2 = U1.b.d(U1.b.a(b2), str2 + '.' + str3, str4);
            }
        } catch (IOException | InvalidKeySpecException unused) {
        }
        if (!z2) {
            throw new IllegalArgumentException("Invalid Signature");
        }
        this.f1946W = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0155l)) {
            return false;
        }
        C0155l c0155l = (C0155l) obj;
        return kotlin.jvm.internal.l.a(this.f1942S, c0155l.f1942S) && kotlin.jvm.internal.l.a(this.f1943T, c0155l.f1943T) && kotlin.jvm.internal.l.a(this.f1944U, c0155l.f1944U) && kotlin.jvm.internal.l.a(this.f1945V, c0155l.f1945V) && kotlin.jvm.internal.l.a(this.f1946W, c0155l.f1946W);
    }

    public final int hashCode() {
        return this.f1946W.hashCode() + ((this.f1945V.hashCode() + ((this.f1944U.hashCode() + W.a(W.a(527, this.f1942S, 31), this.f1943T, 31)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        dest.writeString(this.f1942S);
        dest.writeString(this.f1943T);
        dest.writeParcelable(this.f1944U, i5);
        dest.writeParcelable(this.f1945V, i5);
        dest.writeString(this.f1946W);
    }

    public C0155l(Parcel parcel) {
        String readString = parcel.readString();
        AbstractC0166g.n(readString, "token");
        this.f1942S = readString;
        String readString2 = parcel.readString();
        AbstractC0166g.n(readString2, "expectedNonce");
        this.f1943T = readString2;
        Parcelable readParcelable = parcel.readParcelable(C0157n.class.getClassLoader());
        if (readParcelable != null) {
            this.f1944U = (C0157n) readParcelable;
            Parcelable readParcelable2 = parcel.readParcelable(C0156m.class.getClassLoader());
            if (readParcelable2 != null) {
                this.f1945V = (C0156m) readParcelable2;
                String readString3 = parcel.readString();
                AbstractC0166g.n(readString3, "signature");
                this.f1946W = readString3;
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
