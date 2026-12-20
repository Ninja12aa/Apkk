package p253q;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AppCompatTextClassifierHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f34557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextClassifier f34558b;

    /* JADX INFO: compiled from: AppCompatTextClassifierHelper.java */
    public static final class a {
        private a() {
        }

        @NonNull
        public static TextClassifier a(@NonNull TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    public A(@NonNull TextView textView) {
        textView.getClass();
        this.f34557a = textView;
    }
}
