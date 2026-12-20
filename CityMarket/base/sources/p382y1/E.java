package p382y1;

import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: ViewUtilsBase.java */
/* JADX INFO: loaded from: classes.dex */
public class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f37667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f37668b;

    public void a(int i10, @NonNull View view) {
        if (!f37668b) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f37667a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f37668b = true;
        }
        Field field = f37667a;
        if (field != null) {
            try {
                f37667a.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }
}
