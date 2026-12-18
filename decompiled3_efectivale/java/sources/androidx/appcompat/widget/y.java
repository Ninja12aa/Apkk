package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class y {

    /* renamed from: a, reason: collision with root package name */
    private TextView f1656a;

    /* renamed from: b, reason: collision with root package name */
    private TextClassifier f1657b;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static final class a {
        @NonNull
        @DoNotInline
        static TextClassifier a(@NonNull TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            if (textClassificationManager != null) {
                return textClassificationManager.getTextClassifier();
            }
            return TextClassifier.NO_OP;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(TextView textView) {
        this.f1656a = (TextView) androidx.core.util.f.f(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1657b;
        if (textClassifier == null) {
            return a.a(this.f1656a);
        }
        return textClassifier;
    }

    public void b(TextClassifier textClassifier) {
        this.f1657b = textClassifier;
    }
}
