package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import g1.AbstractC1343a;
import g1.C1344b;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(AbstractC1343a abstractC1343a) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f5607a = abstractC1343a.f(iconCompat.f5607a, 1);
        byte[] bArr = iconCompat.f5609c;
        if (abstractC1343a.e(2)) {
            Parcel parcel = ((C1344b) abstractC1343a).f8955e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f5609c = bArr;
        iconCompat.f5610d = abstractC1343a.g(iconCompat.f5610d, 3);
        iconCompat.f5611e = abstractC1343a.f(iconCompat.f5611e, 4);
        iconCompat.f5612f = abstractC1343a.f(iconCompat.f5612f, 5);
        iconCompat.f5613g = (ColorStateList) abstractC1343a.g(iconCompat.f5613g, 6);
        String str = iconCompat.f5615i;
        if (abstractC1343a.e(7)) {
            str = ((C1344b) abstractC1343a).f8955e.readString();
        }
        iconCompat.f5615i = str;
        String str2 = iconCompat.j;
        if (abstractC1343a.e(8)) {
            str2 = ((C1344b) abstractC1343a).f8955e.readString();
        }
        iconCompat.j = str2;
        iconCompat.f5614h = PorterDuff.Mode.valueOf(iconCompat.f5615i);
        switch (iconCompat.f5607a) {
            case -1:
                Parcelable parcelable = iconCompat.f5610d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f5608b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f5610d;
                if (parcelable2 != null) {
                    iconCompat.f5608b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f5609c;
                iconCompat.f5608b = bArr3;
                iconCompat.f5607a = 3;
                iconCompat.f5611e = 0;
                iconCompat.f5612f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f5609c, Charset.forName("UTF-16"));
                iconCompat.f5608b = str3;
                if (iconCompat.f5607a == 2 && iconCompat.j == null) {
                    iconCompat.j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f5608b = iconCompat.f5609c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC1343a abstractC1343a) {
        abstractC1343a.getClass();
        iconCompat.f5615i = iconCompat.f5614h.name();
        switch (iconCompat.f5607a) {
            case -1:
                iconCompat.f5610d = (Parcelable) iconCompat.f5608b;
                break;
            case 1:
            case 5:
                iconCompat.f5610d = (Parcelable) iconCompat.f5608b;
                break;
            case 2:
                iconCompat.f5609c = ((String) iconCompat.f5608b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f5609c = (byte[]) iconCompat.f5608b;
                break;
            case 4:
            case 6:
                iconCompat.f5609c = iconCompat.f5608b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i5 = iconCompat.f5607a;
        if (-1 != i5) {
            abstractC1343a.j(i5, 1);
        }
        byte[] bArr = iconCompat.f5609c;
        if (bArr != null) {
            abstractC1343a.i(2);
            int length = bArr.length;
            Parcel parcel = ((C1344b) abstractC1343a).f8955e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f5610d;
        if (parcelable != null) {
            abstractC1343a.k(parcelable, 3);
        }
        int i6 = iconCompat.f5611e;
        if (i6 != 0) {
            abstractC1343a.j(i6, 4);
        }
        int i7 = iconCompat.f5612f;
        if (i7 != 0) {
            abstractC1343a.j(i7, 5);
        }
        ColorStateList colorStateList = iconCompat.f5613g;
        if (colorStateList != null) {
            abstractC1343a.k(colorStateList, 6);
        }
        String str = iconCompat.f5615i;
        if (str != null) {
            abstractC1343a.i(7);
            ((C1344b) abstractC1343a).f8955e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            abstractC1343a.i(8);
            ((C1344b) abstractC1343a).f8955e.writeString(str2);
        }
    }
}
