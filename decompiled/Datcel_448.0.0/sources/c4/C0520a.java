package c4;

import a0.AbstractC0347b;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: c4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0520a extends AbstractC0347b {
    public static final Parcelable.Creator<C0520a> CREATOR = new G.f(5);

    /* renamed from: c, reason: collision with root package name */
    public boolean f9748c;

    public C0520a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f9748c = parcel.readInt() == 1;
    }

    @Override // a0.AbstractC0347b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeInt(this.f9748c ? 1 : 0);
    }
}
