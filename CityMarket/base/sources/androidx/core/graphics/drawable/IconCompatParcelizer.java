package androidx.core.graphics.drawable;

import A1.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(b bVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f14561a = bVar.j(iconCompat.f14561a, 1);
        byte[] bArrF = iconCompat.f14563c;
        if (bVar.h(2)) {
            bArrF = bVar.f();
        }
        iconCompat.f14563c = bArrF;
        Parcelable parcelableK = iconCompat.f14564d;
        if (bVar.h(3)) {
            parcelableK = bVar.k();
        }
        iconCompat.f14564d = parcelableK;
        iconCompat.f14565e = bVar.j(iconCompat.f14565e, 4);
        iconCompat.f14566f = bVar.j(iconCompat.f14566f, 5);
        Parcelable parcelableK2 = iconCompat.f14567g;
        if (bVar.h(6)) {
            parcelableK2 = bVar.k();
        }
        iconCompat.f14567g = (ColorStateList) parcelableK2;
        String strL = iconCompat.f14569i;
        if (bVar.h(7)) {
            strL = bVar.l();
        }
        iconCompat.f14569i = strL;
        String strL2 = iconCompat.f14570j;
        if (bVar.h(8)) {
            strL2 = bVar.l();
        }
        iconCompat.f14570j = strL2;
        iconCompat.f14568h = PorterDuff.Mode.valueOf(iconCompat.f14569i);
        switch (iconCompat.f14561a) {
            case -1:
                Parcelable parcelable = iconCompat.f14564d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f14562b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f14564d;
                if (parcelable2 != null) {
                    iconCompat.f14562b = parcelable2;
                } else {
                    byte[] bArr = iconCompat.f14563c;
                    iconCompat.f14562b = bArr;
                    iconCompat.f14561a = 3;
                    iconCompat.f14565e = 0;
                    iconCompat.f14566f = bArr.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f14563c, Charset.forName("UTF-16"));
                iconCompat.f14562b = str;
                if (iconCompat.f14561a == 2 && iconCompat.f14570j == null) {
                    iconCompat.f14570j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f14562b = iconCompat.f14563c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, b bVar) {
        bVar.getClass();
        iconCompat.f14569i = iconCompat.f14568h.name();
        switch (iconCompat.f14561a) {
            case -1:
                iconCompat.f14564d = (Parcelable) iconCompat.f14562b;
                break;
            case 1:
            case 5:
                iconCompat.f14564d = (Parcelable) iconCompat.f14562b;
                break;
            case 2:
                iconCompat.f14563c = ((String) iconCompat.f14562b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f14563c = (byte[]) iconCompat.f14562b;
                break;
            case 4:
            case 6:
                iconCompat.f14563c = iconCompat.f14562b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i10 = iconCompat.f14561a;
        if (-1 != i10) {
            bVar.s(i10, 1);
        }
        byte[] bArr = iconCompat.f14563c;
        if (bArr != null) {
            bVar.n(2);
            bVar.p(bArr);
        }
        Parcelable parcelable = iconCompat.f14564d;
        if (parcelable != null) {
            bVar.n(3);
            bVar.t(parcelable);
        }
        int i11 = iconCompat.f14565e;
        if (i11 != 0) {
            bVar.s(i11, 4);
        }
        int i12 = iconCompat.f14566f;
        if (i12 != 0) {
            bVar.s(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f14567g;
        if (colorStateList != null) {
            bVar.n(6);
            bVar.t(colorStateList);
        }
        String str = iconCompat.f14569i;
        if (str != null) {
            bVar.n(7);
            bVar.u(str);
        }
        String str2 = iconCompat.f14570j;
        if (str2 != null) {
            bVar.n(8);
            bVar.u(str2);
        }
    }
}
