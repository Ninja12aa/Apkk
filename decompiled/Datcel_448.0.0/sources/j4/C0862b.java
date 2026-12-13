package j4;

import G.f;
import a0.AbstractC0347b;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* renamed from: j4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0862b extends AbstractC0347b {
    public static final Parcelable.Creator<C0862b> CREATOR = new f(6);

    /* renamed from: c, reason: collision with root package name */
    public final int f13385c;

    public C0862b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f13385c = parcel.readInt();
    }

    @Override // a0.AbstractC0347b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeInt(this.f13385c);
    }

    public C0862b(SideSheetBehavior sideSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f13385c = sideSheetBehavior.f10474h;
    }
}
