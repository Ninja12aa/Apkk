package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(androidx.versionedparcelable.a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2825a = aVar.p(iconCompat.f2825a, 1);
        iconCompat.f2827c = aVar.j(iconCompat.f2827c, 2);
        iconCompat.f2828d = aVar.r(iconCompat.f2828d, 3);
        iconCompat.f2829e = aVar.p(iconCompat.f2829e, 4);
        iconCompat.f2830f = aVar.p(iconCompat.f2830f, 5);
        iconCompat.f2831g = (ColorStateList) aVar.r(iconCompat.f2831g, 6);
        iconCompat.f2833i = aVar.t(iconCompat.f2833i, 7);
        iconCompat.f2834j = aVar.t(iconCompat.f2834j, 8);
        iconCompat.j();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(true, true);
        iconCompat.k(aVar.f());
        int i10 = iconCompat.f2825a;
        if (-1 != i10) {
            aVar.F(i10, 1);
        }
        byte[] bArr = iconCompat.f2827c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f2828d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i11 = iconCompat.f2829e;
        if (i11 != 0) {
            aVar.F(i11, 4);
        }
        int i12 = iconCompat.f2830f;
        if (i12 != 0) {
            aVar.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f2831g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f2833i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f2834j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
