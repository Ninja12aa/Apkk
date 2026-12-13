package Q4;

import com.google.android.gms.common.internal.D;

/* loaded from: classes.dex */
public class j extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str) {
        super(str);
        D.e(str, "Detail message must not be empty");
    }
}
