package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(androidx.versionedparcelable.a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2738a = aVar.p(iconCompat.f2738a, 1);
        iconCompat.f2740c = aVar.j(iconCompat.f2740c, 2);
        iconCompat.f2741d = aVar.r(iconCompat.f2741d, 3);
        iconCompat.f2742e = aVar.p(iconCompat.f2742e, 4);
        iconCompat.f2743f = aVar.p(iconCompat.f2743f, 5);
        iconCompat.f2744g = (ColorStateList) aVar.r(iconCompat.f2744g, 6);
        iconCompat.f2746i = aVar.t(iconCompat.f2746i, 7);
        iconCompat.f2747j = aVar.t(iconCompat.f2747j, 8);
        iconCompat.j();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(true, true);
        iconCompat.k(aVar.f());
        int i6 = iconCompat.f2738a;
        if (-1 != i6) {
            aVar.F(i6, 1);
        }
        byte[] bArr = iconCompat.f2740c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f2741d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i7 = iconCompat.f2742e;
        if (i7 != 0) {
            aVar.F(i7, 4);
        }
        int i8 = iconCompat.f2743f;
        if (i8 != 0) {
            aVar.F(i8, 5);
        }
        ColorStateList colorStateList = iconCompat.f2744g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f2746i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f2747j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
