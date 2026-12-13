package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;

/* loaded from: classes.dex */
public final class zzais implements Parcelable.Creator<zzait> {
    @Override // android.os.Parcelable.Creator
    public final zzait createFromParcel(Parcel parcel) {
        int Y3 = AbstractC1032b.Y(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        while (parcel.dataPosition() < Y3) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 2:
                    str = AbstractC1032b.k(readInt, parcel);
                    break;
                case 3:
                    str2 = AbstractC1032b.k(readInt, parcel);
                    break;
                case 4:
                    str3 = AbstractC1032b.k(readInt, parcel);
                    break;
                case 5:
                    str4 = AbstractC1032b.k(readInt, parcel);
                    break;
                case 6:
                    str5 = AbstractC1032b.k(readInt, parcel);
                    break;
                case 7:
                    str6 = AbstractC1032b.k(readInt, parcel);
                    break;
                case '\b':
                    str7 = AbstractC1032b.k(readInt, parcel);
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    str8 = AbstractC1032b.k(readInt, parcel);
                    break;
                case '\n':
                    z8 = AbstractC1032b.L(readInt, parcel);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    z9 = AbstractC1032b.L(readInt, parcel);
                    break;
                case '\f':
                    str9 = AbstractC1032b.k(readInt, parcel);
                    break;
                case '\r':
                    str10 = AbstractC1032b.k(readInt, parcel);
                    break;
                case 14:
                    str11 = AbstractC1032b.k(readInt, parcel);
                    break;
                case 15:
                    str12 = AbstractC1032b.k(readInt, parcel);
                    break;
                case 16:
                    z10 = AbstractC1032b.L(readInt, parcel);
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    str13 = AbstractC1032b.k(readInt, parcel);
                    break;
                default:
                    AbstractC1032b.W(readInt, parcel);
                    break;
            }
        }
        AbstractC1032b.p(Y3, parcel);
        return new zzait(str, str2, str3, str4, str5, str6, str7, str8, z8, z9, str9, str10, str11, str12, z10, str13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzait[] newArray(int i9) {
        return new zzait[i9];
    }
}
