package O2;

import android.os.Parcel;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class C7 {
    public static final Exception a(String str, FileNotFoundException fileNotFoundException) {
        int i6;
        boolean z3 = false;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            G5.i.e("getMethod(...)", method);
            try {
                Parcel obtain = Parcel.obtain();
                G5.i.e("obtain(...)", obtain);
                Process.myUserHandle().writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                i6 = obtain.readInt();
            } catch (Throwable unused) {
                Log.d("DirectBootExceptionUtil", "Error when reading current user id. Selected default user id `0`.");
                i6 = 0;
            }
            Object invoke = method.invoke(null, "sys.user." + i6 + ".ce_available", "false");
            G5.i.d("null cannot be cast to non-null type kotlin.String", invoke);
            z3 = ((String) invoke).equals("true");
        } catch (Throwable th) {
            H7.a(fileNotFoundException, th);
        }
        if (z3 || str == null) {
            return fileNotFoundException;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return fileNotFoundException;
        } catch (IOException unused2) {
            return new s0.E(fileNotFoundException);
        } finally {
            file.delete();
        }
    }
}
