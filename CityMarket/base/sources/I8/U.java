package I8;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.C2527f4;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<C0637e> f3009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3012d;

    public U(List<C0637e> list, String str, String str2, String str3) {
        this.f3009a = list;
        this.f3010b = str;
        this.f3011c = str2;
        this.f3012d = str3;
    }

    public final void a(String str, String str2, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = (list.size() / 500) + 1;
        for (int i10 = 0; i10 < size; i10++) {
            int i11 = i10 * 500;
            List<C0637e> listSubList = list.subList(i11, Math.min(list.size(), i11 + 500));
            String strReplace = UUID.randomUUID().toString().replace("-", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            P pR = AbstractC0635c.r(str2, str);
            long j10 = ((long) (pR != null ? pR.f2996h : 7)) * C2527f4.b.f24738d;
            ArrayList arrayList = new ArrayList();
            for (C0637e c0637e : listSubList) {
                String str3 = c0637e.f3043d;
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        if (jCurrentTimeMillis - Long.parseLong(str3) <= j10) {
                            arrayList.add(c0637e);
                        }
                    } catch (NumberFormatException unused) {
                        W.f("hmsSdk", "isTimeExpired(): Data type conversion error : number format !");
                    }
                }
            }
            if (arrayList.size() > 0) {
                new B(str2, str, this.f3012d, arrayList, strReplace).a();
            } else {
                W.e("hmsSdk", "No data to report handler");
            }
        }
    }
}
