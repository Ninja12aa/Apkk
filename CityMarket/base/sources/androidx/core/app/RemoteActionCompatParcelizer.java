package androidx.core.app;

import A1.b;
import A1.d;
import android.app.PendingIntent;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(b bVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        d dVarM = remoteActionCompat.f14554a;
        if (bVar.h(1)) {
            dVarM = bVar.m();
        }
        remoteActionCompat.f14554a = (IconCompat) dVarM;
        CharSequence charSequenceG = remoteActionCompat.f14555b;
        if (bVar.h(2)) {
            charSequenceG = bVar.g();
        }
        remoteActionCompat.f14555b = charSequenceG;
        CharSequence charSequenceG2 = remoteActionCompat.f14556c;
        if (bVar.h(3)) {
            charSequenceG2 = bVar.g();
        }
        remoteActionCompat.f14556c = charSequenceG2;
        Parcelable parcelableK = remoteActionCompat.f14557d;
        if (bVar.h(4)) {
            parcelableK = bVar.k();
        }
        remoteActionCompat.f14557d = (PendingIntent) parcelableK;
        boolean zE = remoteActionCompat.f14558e;
        if (bVar.h(5)) {
            zE = bVar.e();
        }
        remoteActionCompat.f14558e = zE;
        boolean zE2 = remoteActionCompat.f14559f;
        if (bVar.h(6)) {
            zE2 = bVar.e();
        }
        remoteActionCompat.f14559f = zE2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, b bVar) {
        bVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f14554a;
        bVar.n(1);
        bVar.v(iconCompat);
        CharSequence charSequence = remoteActionCompat.f14555b;
        bVar.n(2);
        bVar.q(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f14556c;
        bVar.n(3);
        bVar.q(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f14557d;
        bVar.n(4);
        bVar.t(pendingIntent);
        boolean z10 = remoteActionCompat.f14558e;
        bVar.n(5);
        bVar.o(z10);
        boolean z11 = remoteActionCompat.f14559f;
        bVar.n(6);
        bVar.o(z11);
    }
}
