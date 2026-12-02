package O2;

import H.AbstractC0089n;
import H.C0091o;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class B0 {
    /* JADX WARN: Type inference failed for: r2v4, types: [H.n, java.lang.Object] */
    public static AbstractC0089n a(AbstractC0089n... abstractC0089nArr) {
        List asList = Arrays.asList(abstractC0089nArr);
        if (asList.isEmpty()) {
            return new Object();
        }
        if (asList.size() == 1) {
            return (AbstractC0089n) asList.get(0);
        }
        return new C0091o(asList);
    }
}
