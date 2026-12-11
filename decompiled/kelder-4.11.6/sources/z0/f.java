package z0;

import B.AbstractC0020i;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import g3.C1409v;

/* loaded from: classes.dex */
public final class f extends View.BaseSavedState {
    public static final Parcelable.Creator<f> CREATOR = new C1409v(11);

    /* renamed from: S, reason: collision with root package name */
    public int f12701S;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return AbstractC0020i.k(sb, this.f12701S, "}");
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        super.writeToParcel(parcel, i5);
        parcel.writeInt(this.f12701S);
    }
}
