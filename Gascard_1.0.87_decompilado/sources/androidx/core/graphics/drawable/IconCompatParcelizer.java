package androidx.core.graphics.drawable;

import R0.a;
import R0.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f5798a = aVar.f(iconCompat.f5798a, 1);
        byte[] bArr = iconCompat.f5800c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f3914e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f5800c = bArr;
        iconCompat.f5801d = aVar.g(iconCompat.f5801d, 3);
        iconCompat.f5802e = aVar.f(iconCompat.f5802e, 4);
        iconCompat.f5803f = aVar.f(iconCompat.f5803f, 5);
        iconCompat.f5804g = (ColorStateList) aVar.g(iconCompat.f5804g, 6);
        String str = iconCompat.f5806i;
        if (aVar.e(7)) {
            str = ((b) aVar).f3914e.readString();
        }
        iconCompat.f5806i = str;
        String str2 = iconCompat.j;
        if (aVar.e(8)) {
            str2 = ((b) aVar).f3914e.readString();
        }
        iconCompat.j = str2;
        iconCompat.f5805h = PorterDuff.Mode.valueOf(iconCompat.f5806i);
        switch (iconCompat.f5798a) {
            case -1:
                Parcelable parcelable = iconCompat.f5801d;
                if (parcelable != null) {
                    iconCompat.f5799b = parcelable;
                    return iconCompat;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f5801d;
                if (parcelable2 != null) {
                    iconCompat.f5799b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f5800c;
                iconCompat.f5799b = bArr3;
                iconCompat.f5798a = 3;
                iconCompat.f5802e = 0;
                iconCompat.f5803f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                String str3 = new String(iconCompat.f5800c, Charset.forName("UTF-16"));
                iconCompat.f5799b = str3;
                if (iconCompat.f5798a == 2 && iconCompat.j == null) {
                    iconCompat.j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f5799b = iconCompat.f5800c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f5806i = iconCompat.f5805h.name();
        switch (iconCompat.f5798a) {
            case -1:
                iconCompat.f5801d = (Parcelable) iconCompat.f5799b;
                break;
            case 1:
            case 5:
                iconCompat.f5801d = (Parcelable) iconCompat.f5799b;
                break;
            case 2:
                iconCompat.f5800c = ((String) iconCompat.f5799b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f5800c = (byte[]) iconCompat.f5799b;
                break;
            case 4:
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                iconCompat.f5800c = iconCompat.f5799b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i6 = iconCompat.f5798a;
        if (-1 != i6) {
            aVar.j(i6, 1);
        }
        byte[] bArr = iconCompat.f5800c;
        if (bArr != null) {
            aVar.i(2);
            Parcel parcel = ((b) aVar).f3914e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f5801d;
        if (parcelable != null) {
            aVar.k(parcelable, 3);
        }
        int i7 = iconCompat.f5802e;
        if (i7 != 0) {
            aVar.j(i7, 4);
        }
        int i8 = iconCompat.f5803f;
        if (i8 != 0) {
            aVar.j(i8, 5);
        }
        ColorStateList colorStateList = iconCompat.f5804g;
        if (colorStateList != null) {
            aVar.k(colorStateList, 6);
        }
        String str = iconCompat.f5806i;
        if (str != null) {
            aVar.i(7);
            ((b) aVar).f3914e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            aVar.i(8);
            ((b) aVar).f3914e.writeString(str2);
        }
    }
}
