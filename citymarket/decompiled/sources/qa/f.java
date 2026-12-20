package qa;

import android.content.Context;
import java.io.File;

/* loaded from: classes3.dex */
public abstract class f {
    protected void a(Context context, String str, String str2) {
        pa.a.a(getClass(), 0, "entering saveConfigData");
        File file = new File(context.getFilesDir(), str2 + "_DATA");
        File file2 = new File(context.getFilesDir(), str2 + "_TIME");
        oa.b.b(file, str);
        oa.b.b(file2, String.valueOf(System.currentTimeMillis()));
    }

    protected String b(Context context, String str) {
        pa.a.a(getClass(), 0, "Loading loadCachedConfigData");
        return oa.b.a(new File(context.getFilesDir(), str + "_DATA"));
    }

    protected String c(Context context, String str) {
        pa.a.a(getClass(), 0, "Loading loadCachedConfigTime");
        return oa.b.a(new File(context.getFilesDir(), str + "_TIME"));
    }
}
