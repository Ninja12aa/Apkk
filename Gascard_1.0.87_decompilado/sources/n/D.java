package n;

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D extends C {
    @Override // n.C, n.E
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // n.E
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
