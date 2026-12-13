package androidx.core.app;

import U1.a;
import U1.b;
import U1.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVar = remoteActionCompat.f8807a;
        boolean z8 = true;
        if (aVar.e(1)) {
            cVar = aVar.h();
        }
        remoteActionCompat.f8807a = (IconCompat) cVar;
        CharSequence charSequence = remoteActionCompat.f8808b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f6752e);
        }
        remoteActionCompat.f8808b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f8809c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f6752e);
        }
        remoteActionCompat.f8809c = charSequence2;
        remoteActionCompat.f8810d = (PendingIntent) aVar.g(remoteActionCompat.f8810d, 4);
        boolean z9 = remoteActionCompat.f8811e;
        if (aVar.e(5)) {
            z9 = ((b) aVar).f6752e.readInt() != 0;
        }
        remoteActionCompat.f8811e = z9;
        boolean z10 = remoteActionCompat.f8812f;
        if (!aVar.e(6)) {
            z8 = z10;
        } else if (((b) aVar).f6752e.readInt() == 0) {
            z8 = false;
        }
        remoteActionCompat.f8812f = z8;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f8807a;
        aVar.i(1);
        aVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.f8808b;
        aVar.i(2);
        Parcel parcel = ((b) aVar).f6752e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f8809c;
        aVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        aVar.k(remoteActionCompat.f8810d, 4);
        boolean z8 = remoteActionCompat.f8811e;
        aVar.i(5);
        parcel.writeInt(z8 ? 1 : 0);
        boolean z9 = remoteActionCompat.f8812f;
        aVar.i(6);
        parcel.writeInt(z9 ? 1 : 0);
    }
}
