package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class A extends AbstractC1390a {
    public static final Parcelable.Creator<A> CREATOR = new H3.b(11);

    /* renamed from: a, reason: collision with root package name */
    public final E f3661a;

    /* renamed from: b, reason: collision with root package name */
    public final r f3662b;

    public A(String str, int i9) {
        com.google.android.gms.common.internal.D.g(str);
        try {
            this.f3661a = E.a(str);
            try {
                this.f3662b = r.a(i9);
            } catch (C0114q e9) {
                throw new IllegalArgumentException(e9);
            }
        } catch (D e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return this.f3661a.equals(a2.f3661a) && this.f3662b.equals(a2.f3662b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3661a, this.f3662b});
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [J3.a, java.lang.Enum] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        this.f3661a.getClass();
        p8.a.L(parcel, 2, "public-key", false);
        p8.a.I(parcel, 3, Integer.valueOf(this.f3662b.f3754a.a()));
        p8.a.S(R8, parcel);
    }
}
