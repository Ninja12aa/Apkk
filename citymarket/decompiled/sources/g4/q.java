package g4;

import android.os.Build;
import android.widget.TextView;
import androidx.appcompat.widget.f0;
import k3.w;
import u3.g0;

/* loaded from: classes.dex */
public abstract class q {
    public static void a(f0 f0Var) {
        if (Build.VERSION.SDK_INT >= 23) {
            f0Var.setBreakStrategy(0);
        }
    }

    public static void b(TextView textView, String str, w wVar) {
        textView.setText(c(str, wVar));
    }

    public static CharSequence c(String str, w wVar) {
        return wVar.z1() ? g0.f34473r.w(str) : str;
    }
}
