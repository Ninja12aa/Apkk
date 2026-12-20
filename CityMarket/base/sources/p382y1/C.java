package p382y1;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ViewUtilsApi23.java */
/* JADX INFO: loaded from: classes.dex */
public class C extends B {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f37666g = true;

    @Override // p382y1.E
    @SuppressLint({"NewApi"})
    public void a(int i10, @NonNull View view) {
        if (Build.VERSION.SDK_INT == 28) {
            super.a(i10, view);
        } else if (f37666g) {
            try {
                view.setTransitionVisibility(i10);
            } catch (NoSuchMethodError unused) {
                f37666g = false;
            }
        }
    }
}
