package androidx.core.app;

import R0.a;
import R0.b;
import R0.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVar = remoteActionCompat.f5791a;
        boolean z3 = true;
        if (aVar.e(1)) {
            cVar = aVar.h();
        }
        remoteActionCompat.f5791a = (IconCompat) cVar;
        CharSequence charSequence = remoteActionCompat.f5792b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f3914e);
        }
        remoteActionCompat.f5792b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f5793c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f3914e);
        }
        remoteActionCompat.f5793c = charSequence2;
        remoteActionCompat.f5794d = (PendingIntent) aVar.g(remoteActionCompat.f5794d, 4);
        boolean z4 = remoteActionCompat.f5795e;
        if (aVar.e(5)) {
            if (((b) aVar).f3914e.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        remoteActionCompat.f5795e = z4;
        boolean z6 = remoteActionCompat.f5796f;
        if (!aVar.e(6)) {
            z3 = z6;
        } else if (((b) aVar).f3914e.readInt() == 0) {
            z3 = false;
        }
        remoteActionCompat.f5796f = z3;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f5791a;
        aVar.i(1);
        aVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.f5792b;
        aVar.i(2);
        Parcel parcel = ((b) aVar).f3914e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f5793c;
        aVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        aVar.k(remoteActionCompat.f5794d, 4);
        boolean z3 = remoteActionCompat.f5795e;
        aVar.i(5);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = remoteActionCompat.f5796f;
        aVar.i(6);
        parcel.writeInt(z4 ? 1 : 0);
    }
}
