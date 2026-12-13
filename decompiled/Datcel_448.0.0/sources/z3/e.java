package z3;

import android.os.Parcel;
import android.os.Parcelable;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;

/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y3 = AbstractC1032b.Y(parcel);
        String str = null;
        String str2 = null;
        y3.b bVar = null;
        int i9 = 0;
        int i10 = 0;
        boolean z8 = false;
        int i11 = 0;
        boolean z9 = false;
        int i12 = 0;
        while (parcel.dataPosition() < Y3) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i9 = AbstractC1032b.N(readInt, parcel);
                    break;
                case 2:
                    i10 = AbstractC1032b.N(readInt, parcel);
                    break;
                case 3:
                    z8 = AbstractC1032b.L(readInt, parcel);
                    break;
                case 4:
                    i11 = AbstractC1032b.N(readInt, parcel);
                    break;
                case 5:
                    z9 = AbstractC1032b.L(readInt, parcel);
                    break;
                case 6:
                    str = AbstractC1032b.k(readInt, parcel);
                    break;
                case 7:
                    i12 = AbstractC1032b.N(readInt, parcel);
                    break;
                case '\b':
                    str2 = AbstractC1032b.k(readInt, parcel);
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    bVar = (y3.b) AbstractC1032b.j(parcel, readInt, y3.b.CREATOR);
                    break;
                default:
                    AbstractC1032b.W(readInt, parcel);
                    break;
            }
        }
        AbstractC1032b.p(Y3, parcel);
        return new C1554a(i9, i10, z8, i11, z9, str, i12, str2, bVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i9) {
        return new C1554a[i9];
    }
}
