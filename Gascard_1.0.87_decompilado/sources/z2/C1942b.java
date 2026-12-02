package z2;

import O2.AbstractC0332r8;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: z2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1942b extends AbstractC1868a {
    public static final Parcelable.Creator<C1942b> CREATOR = new C1483f(25);

    /* renamed from: H, reason: collision with root package name */
    public final PendingIntent f14215H;

    public C1942b(PendingIntent pendingIntent) {
        this.f14215H = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f14215H, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
