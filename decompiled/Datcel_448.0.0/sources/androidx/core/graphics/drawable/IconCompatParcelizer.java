package androidx.core.graphics.drawable;

import U1.a;
import U1.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import org.apache.tika.metadata.TikaCoreProperties;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f8820a = aVar.f(iconCompat.f8820a, 1);
        byte[] bArr = iconCompat.f8822c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f6752e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f8822c = bArr;
        iconCompat.f8823d = aVar.g(iconCompat.f8823d, 3);
        iconCompat.f8824e = aVar.f(iconCompat.f8824e, 4);
        iconCompat.f8825f = aVar.f(iconCompat.f8825f, 5);
        iconCompat.f8826g = (ColorStateList) aVar.g(iconCompat.f8826g, 6);
        String str = iconCompat.f8828i;
        if (aVar.e(7)) {
            str = ((b) aVar).f6752e.readString();
        }
        iconCompat.f8828i = str;
        String str2 = iconCompat.f8829j;
        if (aVar.e(8)) {
            str2 = ((b) aVar).f6752e.readString();
        }
        iconCompat.f8829j = str2;
        iconCompat.f8827h = PorterDuff.Mode.valueOf(iconCompat.f8828i);
        switch (iconCompat.f8820a) {
            case -1:
                Parcelable parcelable = iconCompat.f8823d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f8821b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f8823d;
                if (parcelable2 != null) {
                    iconCompat.f8821b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f8822c;
                iconCompat.f8821b = bArr3;
                iconCompat.f8820a = 3;
                iconCompat.f8824e = 0;
                iconCompat.f8825f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f8822c, Charset.forName("UTF-16"));
                iconCompat.f8821b = str3;
                if (iconCompat.f8820a == 2 && iconCompat.f8829j == null) {
                    iconCompat.f8829j = str3.split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f8821b = iconCompat.f8822c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f8828i = iconCompat.f8827h.name();
        switch (iconCompat.f8820a) {
            case -1:
                iconCompat.f8823d = (Parcelable) iconCompat.f8821b;
                break;
            case 1:
            case 5:
                iconCompat.f8823d = (Parcelable) iconCompat.f8821b;
                break;
            case 2:
                iconCompat.f8822c = ((String) iconCompat.f8821b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f8822c = (byte[]) iconCompat.f8821b;
                break;
            case 4:
            case 6:
                iconCompat.f8822c = iconCompat.f8821b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i9 = iconCompat.f8820a;
        if (-1 != i9) {
            aVar.j(i9, 1);
        }
        byte[] bArr = iconCompat.f8822c;
        if (bArr != null) {
            aVar.i(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).f6752e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f8823d;
        if (parcelable != null) {
            aVar.k(parcelable, 3);
        }
        int i10 = iconCompat.f8824e;
        if (i10 != 0) {
            aVar.j(i10, 4);
        }
        int i11 = iconCompat.f8825f;
        if (i11 != 0) {
            aVar.j(i11, 5);
        }
        ColorStateList colorStateList = iconCompat.f8826g;
        if (colorStateList != null) {
            aVar.k(colorStateList, 6);
        }
        String str = iconCompat.f8828i;
        if (str != null) {
            aVar.i(7);
            ((b) aVar).f6752e.writeString(str);
        }
        String str2 = iconCompat.f8829j;
        if (str2 != null) {
            aVar.i(8);
            ((b) aVar).f6752e.writeString(str2);
        }
    }
}
