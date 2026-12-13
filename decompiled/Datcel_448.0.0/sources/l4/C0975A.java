package l4;

import a0.AbstractC0347b;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* renamed from: l4.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0975A extends AbstractC0347b {
    public static final Parcelable.Creator<C0975A> CREATOR = new G.f(7);

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f14036c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14037d;

    public C0975A(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f14036c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f14037d = parcel.readInt() == 1;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f14036c) + "}";
    }

    @Override // a0.AbstractC0347b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        TextUtils.writeToParcel(this.f14036c, parcel, i9);
        parcel.writeInt(this.f14037d ? 1 : 0);
    }
}
