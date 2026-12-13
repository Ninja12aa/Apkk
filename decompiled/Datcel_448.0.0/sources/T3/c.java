package T3;

import G.f;
import a0.AbstractC0347b;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes.dex */
public final class c extends AbstractC0347b {
    public static final Parcelable.Creator<c> CREATOR = new f(2);

    /* renamed from: c, reason: collision with root package name */
    public final int f6514c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6515d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6516e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6517f;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f6518t;

    public c(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f6514c = parcel.readInt();
        this.f6515d = parcel.readInt();
        this.f6516e = parcel.readInt() == 1;
        this.f6517f = parcel.readInt() == 1;
        this.f6518t = parcel.readInt() == 1;
    }

    @Override // a0.AbstractC0347b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeInt(this.f6514c);
        parcel.writeInt(this.f6515d);
        parcel.writeInt(this.f6516e ? 1 : 0);
        parcel.writeInt(this.f6517f ? 1 : 0);
        parcel.writeInt(this.f6518t ? 1 : 0);
    }

    public c(BottomSheetBehavior bottomSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f6514c = bottomSheetBehavior.f10270L;
        this.f6515d = bottomSheetBehavior.f10291e;
        this.f6516e = bottomSheetBehavior.f10286b;
        this.f6517f = bottomSheetBehavior.f10267I;
        this.f6518t = bottomSheetBehavior.f10268J;
    }
}
