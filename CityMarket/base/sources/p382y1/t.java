package p382y1;

import android.os.Build;

/* JADX INFO: compiled from: TransitionUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f37779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f37780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f37781c;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f37779a = true;
        f37780b = true;
        f37781c = i10 >= 28;
    }

    private t() {
    }
}
