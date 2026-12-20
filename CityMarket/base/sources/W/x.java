package W;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;

/* JADX INFO: compiled from: TargetUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class x {
    private x() {
    }

    public static String a(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i10 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return String.join(HiAnalyticsConstant.REPORT_VAL_SEPARATOR, arrayList);
    }
}
