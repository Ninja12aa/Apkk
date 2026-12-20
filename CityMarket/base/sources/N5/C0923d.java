package N5;

import android.content.Intent;
import android.location.Location;
import android.os.Parcel;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.identity.b0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: N5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class C0923d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f5020b;

    private C0923d(int i10, int i11, List list, Location location) {
        this.f5019a = i11;
        this.f5020b = list;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static C0923d a(@NonNull Intent intent) {
        ArrayList arrayList;
        if (intent != null) {
            int intExtra = intent.getIntExtra("gms_error_code", -1);
            int intExtra2 = intent.getIntExtra("com.google.android.location.intent.extra.transition", -1);
            if (intExtra2 == -1) {
                intExtra2 = -1;
            } else if (intExtra2 != 1 && intExtra2 != 2) {
                if (intExtra2 == 4) {
                    intExtra2 = 4;
                } else {
                    intExtra2 = -1;
                }
            }
            ArrayList arrayList2 = (ArrayList) intent.getSerializableExtra("com.google.android.location.intent.extra.geofence_list");
            if (arrayList2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList2.size());
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    byte[] bArr = (byte[]) arrayList2.get(i10);
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(bArr, 0, bArr.length);
                    parcelObtain.setDataPosition(0);
                    b0 b0VarCreateFromParcel = b0.CREATOR.createFromParcel(parcelObtain);
                    parcelObtain.recycle();
                    arrayList.add(b0VarCreateFromParcel);
                }
            }
            Location location = (Location) intent.getParcelableExtra("com.google.android.location.intent.extra.triggering_location");
            if (arrayList != null || intExtra != -1) {
                return new C0923d(intExtra, intExtra2, arrayList, location);
            }
        }
        return null;
    }
}
