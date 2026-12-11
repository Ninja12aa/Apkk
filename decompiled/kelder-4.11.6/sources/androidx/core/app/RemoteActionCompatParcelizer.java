package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import g1.AbstractC1343a;
import g1.C1344b;
import g1.InterfaceC1345c;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC1343a abstractC1343a) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC1345c interfaceC1345c = remoteActionCompat.f5600a;
        boolean z2 = true;
        if (abstractC1343a.e(1)) {
            interfaceC1345c = abstractC1343a.h();
        }
        remoteActionCompat.f5600a = (IconCompat) interfaceC1345c;
        CharSequence charSequence = remoteActionCompat.f5601b;
        if (abstractC1343a.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C1344b) abstractC1343a).f8955e);
        }
        remoteActionCompat.f5601b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f5602c;
        if (abstractC1343a.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C1344b) abstractC1343a).f8955e);
        }
        remoteActionCompat.f5602c = charSequence2;
        remoteActionCompat.f5603d = (PendingIntent) abstractC1343a.g(remoteActionCompat.f5603d, 4);
        boolean z6 = remoteActionCompat.f5604e;
        if (abstractC1343a.e(5)) {
            z6 = ((C1344b) abstractC1343a).f8955e.readInt() != 0;
        }
        remoteActionCompat.f5604e = z6;
        boolean z7 = remoteActionCompat.f5605f;
        if (!abstractC1343a.e(6)) {
            z2 = z7;
        } else if (((C1344b) abstractC1343a).f8955e.readInt() == 0) {
            z2 = false;
        }
        remoteActionCompat.f5605f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC1343a abstractC1343a) {
        abstractC1343a.getClass();
        IconCompat iconCompat = remoteActionCompat.f5600a;
        abstractC1343a.i(1);
        abstractC1343a.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.f5601b;
        abstractC1343a.i(2);
        Parcel parcel = ((C1344b) abstractC1343a).f8955e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f5602c;
        abstractC1343a.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        abstractC1343a.k(remoteActionCompat.f5603d, 4);
        boolean z2 = remoteActionCompat.f5604e;
        abstractC1343a.i(5);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z6 = remoteActionCompat.f5605f;
        abstractC1343a.i(6);
        parcel.writeInt(z6 ? 1 : 0);
    }
}
