package M6;

import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class a extends p243p5.b {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(int i10) {
        String str;
        Locale locale = Locale.getDefault();
        Integer numValueOf = Integer.valueOf(i10);
        HashMap map = O6.a.f5514a;
        Integer numValueOf2 = Integer.valueOf(i10);
        if (map.containsKey(numValueOf2)) {
            str = ((String) map.get(numValueOf2)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) O6.a.f5515b.get(numValueOf2)) + ")";
        } else {
            str = "";
        }
        super(new Status(i10, String.format(locale, "Review Error(%d): %s", numValueOf, str)));
    }
}
