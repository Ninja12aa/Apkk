package Z2;

import O2.RunnableC0225h0;
import android.os.Parcel;
import u0.j;
import u2.BinderC1794D;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class c extends H2.c {
    @Override // H2.c
    public final boolean n(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 3:
                I2.a.b(parcel);
                break;
            case 4:
                I2.a.b(parcel);
                break;
            case 5:
            default:
                return false;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                I2.a.b(parcel);
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                I2.a.b(parcel);
                break;
            case 8:
                g gVar = (g) I2.a.a(parcel, g.CREATOR);
                I2.a.b(parcel);
                BinderC1794D binderC1794D = (BinderC1794D) this;
                binderC1794D.f13488g.post(new RunnableC0225h0(binderC1794D, gVar, 11, false));
                break;
            case 9:
                I2.a.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
