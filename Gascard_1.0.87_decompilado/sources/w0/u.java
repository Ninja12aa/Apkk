package w0;

import android.text.PrecomputedText;
import l0.AbstractC1379b;
import o4.C1501b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u extends C1501b {
    @Override // o4.C1501b
    public final boolean p(CharSequence charSequence) {
        if (!(charSequence instanceof PrecomputedText) && !(charSequence instanceof AbstractC1379b)) {
            return false;
        }
        return true;
    }
}
