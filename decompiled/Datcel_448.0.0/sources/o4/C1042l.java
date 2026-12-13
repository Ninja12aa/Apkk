package o4;

import android.content.Context;
import java.io.File;

/* renamed from: o4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1042l {

    /* renamed from: a, reason: collision with root package name */
    public final Context f14656a;

    public C1042l(Context context) {
        this.f14656a = context;
    }

    public static long a(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        long j9 = 0;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                j9 += a(file2);
            }
        }
        return j9;
    }
}
