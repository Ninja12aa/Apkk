package C0;

import android.hardware.camera2.params.SessionConfiguration;
import android.text.PrecomputedText;
import android.text.TextPaint;
import android.view.DisplayCutout;
import androidx.camera.camera2.pipe.compat.C1378j;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d {
    public static /* synthetic */ SessionConfiguration g(int i10, ArrayList arrayList, Executor executor, C1378j c1378j) {
        return new SessionConfiguration(i10, arrayList, executor, c1378j);
    }

    public static /* synthetic */ PrecomputedText.Params.Builder k(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }

    public static /* bridge */ /* synthetic */ PrecomputedText l(Object obj) {
        return (PrecomputedText) obj;
    }

    public static /* bridge */ /* synthetic */ DisplayCutout n(Object obj) {
        return (DisplayCutout) obj;
    }
}
