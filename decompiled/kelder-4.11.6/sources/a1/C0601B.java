package a1;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: a1.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0601B extends A0.c {
    public static final Parcelable.Creator<C0601B> CREATOR = new A0.b(1);

    /* renamed from: U, reason: collision with root package name */
    public Parcelable f5118U;

    public C0601B(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f5118U = parcel.readParcelable(classLoader == null ? t.class.getClassLoader() : classLoader);
    }

    @Override // A0.c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        super.writeToParcel(parcel, i5);
        parcel.writeParcelable(this.f5118U, 0);
    }
}
