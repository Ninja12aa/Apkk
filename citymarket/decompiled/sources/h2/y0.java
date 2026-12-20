package h2;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* loaded from: classes.dex */
public abstract class y0 {
    public static InputStream a(String str) {
        String str2;
        try {
            if (c.b().h() && !new File(str).isAbsolute()) {
                try {
                    String d10 = c.b().d();
                    if (!d10.equals("")) {
                        String str3 = File.separator;
                        if (!d10.endsWith(str3)) {
                            str2 = d10 + str3 + "WEB-INF" + str3 + str;
                            return new FileInputStream(str2);
                        }
                    }
                    str2 = d10 + "WEB-INF" + File.separator + str;
                    return new FileInputStream(str2);
                } catch (Exception unused) {
                }
            }
            return new FileInputStream(str);
        } catch (IOException unused2) {
            return b(str);
        }
    }

    public static InputStream b(String str) {
        return d(str);
    }

    public static InputStream c(Class cls, String str) {
        int lastIndexOf = str.lastIndexOf(92);
        if (lastIndexOf >= 0 || (lastIndexOf = str.lastIndexOf(47)) >= 0) {
            str = str.substring(lastIndexOf + 1);
        }
        InputStream inputStream = null;
        if (t.b(str.toLowerCase()) || (str.length() > 3 && str.substring(str.length() - 3, str.length()).equals("dll"))) {
            try {
                inputStream = y0.class.getResourceAsStream(str.toLowerCase());
            } catch (SecurityException unused) {
                System.err.println("Unable to read " + str + " form resources");
            }
            if (inputStream == null) {
                try {
                    URL resource = y0.class.getResource(str.toLowerCase());
                    if (resource != null) {
                        inputStream = resource.openStream();
                    }
                } catch (IOException unused2) {
                } catch (SecurityException unused3) {
                    System.err.println("Unable to read " + str + " form resources");
                }
            }
        }
        if (inputStream != null || cls == null) {
            return inputStream;
        }
        e0 e0Var = new e0(str, cls);
        try {
            e0Var.run();
        } catch (SecurityException unused4) {
            l6.v.f30558f.getInstance().b(e0Var, 2);
        }
        return e0Var.a();
    }

    public static InputStream d(String str) {
        return c(l6.v.f30554b.n(), str);
    }
}
