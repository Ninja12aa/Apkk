package r2;

import O2.AbstractC0332r8;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: r2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1634a extends AbstractC1868a {
    public static final Parcelable.Creator<C1634a> CREATOR = new c(0);

    /* renamed from: H, reason: collision with root package name */
    public final Intent f12490H;

    public C1634a(Intent intent) {
        this.f12490H = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f12490H, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
