package p382y1;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ViewUtilsApi19.java */
/* JADX INFO: loaded from: classes.dex */
public class z extends E {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f37793c = true;

    @SuppressLint({"NewApi"})
    public float b(@NonNull View view) {
        if (f37793c) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f37793c = false;
            }
        }
        return view.getAlpha();
    }

    @SuppressLint({"NewApi"})
    public void c(@NonNull View view, float f10) {
        if (f37793c) {
            try {
                view.setTransitionAlpha(f10);
                return;
            } catch (NoSuchMethodError unused) {
                f37793c = false;
            }
        }
        view.setAlpha(f10);
    }
}
