package Y2;

import android.hardware.camera2.CameraCharacteristics;
import com.facebook.appevents.AppEventsConstants;
import java.util.List;
import v.C1806o;

/* renamed from: Y2.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0581y0 {
    public static String a(C1806o c1806o, Integer num, List list) {
        if (num != null && list.contains(AppEventsConstants.EVENT_PARAM_VALUE_NO) && list.contains(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
            if (num.intValue() == 1) {
                if (((Integer) c1806o.b(AppEventsConstants.EVENT_PARAM_VALUE_NO).a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return AppEventsConstants.EVENT_PARAM_VALUE_YES;
                }
            } else if (num.intValue() == 0 && ((Integer) c1806o.b(AppEventsConstants.EVENT_PARAM_VALUE_YES).a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return AppEventsConstants.EVENT_PARAM_VALUE_NO;
            }
        }
        return null;
    }
}
