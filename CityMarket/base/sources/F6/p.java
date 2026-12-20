package F6;

import android.widget.EditText;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EditTextUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class p {
    private p() {
    }

    public static boolean a(@NonNull EditText editText) {
        return editText.getInputType() != 0;
    }
}
