package v6;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: b, reason: collision with root package name */
    private static volatile z f34782b;

    /* renamed from: c, reason: collision with root package name */
    private static Object f34783c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private Hashtable f34784a = new Hashtable();

    private z() {
    }

    public static z b() {
        if (f34782b == null) {
            synchronized (f34783c) {
                try {
                    if (f34782b == null) {
                        f34782b = new z();
                    }
                } finally {
                }
            }
        }
        return f34782b;
    }

    public void a() {
        Enumeration keys = this.f34784a.keys();
        while (keys.hasMoreElements()) {
            String str = (String) keys.nextElement();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                try {
                    ((Properties) this.f34784a.get(str)).store(fileOutputStream, "");
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                System.err.println("Exception writing " + str);
            }
        }
    }
}
