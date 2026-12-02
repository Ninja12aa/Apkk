package n;

import android.widget.TextView;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1439u {
    public static int a(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    public static void b(TextView textView, int i6, int i7, int i8, int i9) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
    }

    public static void c(TextView textView, int[] iArr, int i6) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
    }

    public static boolean d(TextView textView, String str) {
        return textView.setFontVariationSettings(str);
    }
}
