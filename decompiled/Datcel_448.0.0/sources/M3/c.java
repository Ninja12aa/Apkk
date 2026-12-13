package M3;

import android.os.Parcel;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.internal.T;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.internal.base.zac;
import org.apache.tika.fork.ContentHandlerProxy;

/* loaded from: classes.dex */
public abstract class c extends zab {
    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int i9, Parcel parcel, Parcel parcel2, int i10) {
        switch (i9) {
            case 3:
                zac.zad(parcel);
                break;
            case 4:
                zac.zad(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                zac.zad(parcel);
                break;
            case 7:
                zac.zad(parcel);
                break;
            case 8:
                g gVar = (g) zac.zaa(parcel, g.CREATOR);
                zac.zad(parcel);
                I i11 = (I) this;
                i11.f10013b.post(new T(i11, gVar));
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                zac.zad(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
