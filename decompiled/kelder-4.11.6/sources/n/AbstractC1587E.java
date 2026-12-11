package n;

import android.text.StaticLayout;
import android.widget.TextView;

/* renamed from: n.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1587E {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) C1588F.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
    }
}
