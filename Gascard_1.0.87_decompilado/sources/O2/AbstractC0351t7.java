package O2;

import android.util.Log;
import java.util.ArrayList;
import p5.C1548b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.t7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0351t7 {
    public static ArrayList a(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof C1548b) {
            C1548b c1548b = (C1548b) th;
            arrayList.add(c1548b.f12367H);
            arrayList.add(c1548b.getMessage());
            arrayList.add(null);
            return arrayList;
        }
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }
}
