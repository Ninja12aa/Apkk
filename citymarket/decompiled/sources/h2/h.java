package h2;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static String f28504a = "";

    public static v6.w a(Class cls, String str, Class cls2) {
        InputStream inputStream;
        String str2;
        BufferedInputStream bufferedInputStream;
        String str3;
        if (cls != null) {
            InputStream c10 = y0.c(cls, str);
            inputStream = c10 != null ? y0.c(cls, "crypto.cfg") : null;
            r1 = c10;
        } else {
            inputStream = null;
        }
        if (r1 == null && cls2 != null && (r1 = y0.c(cls2, str)) != null) {
            inputStream = y0.c(cls, "crypto.cfg");
        }
        if (r1 == null) {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(str));
            } catch (FileNotFoundException unused) {
            }
            try {
                r1 = bufferedInputStream;
                inputStream = new BufferedInputStream(new FileInputStream("crypto.cfg"));
            } catch (FileNotFoundException unused2) {
                r1 = bufferedInputStream;
                try {
                    if (new File(f28504a).isFile()) {
                        str2 = f28504a;
                    } else {
                        str2 = f28504a + str;
                    }
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(str2));
                    try {
                        inputStream = new BufferedInputStream(new FileInputStream(f28504a + "crypto.cfg"));
                    } catch (FileNotFoundException unused3) {
                    }
                    r1 = bufferedInputStream2;
                } catch (FileNotFoundException unused4) {
                }
                v6.w wVar = new v6.w(r1);
                wVar.r(inputStream);
                return wVar;
            }
        }
        try {
            v6.w wVar2 = new v6.w(r1);
            wVar2.r(inputStream);
            return wVar2;
        } catch (IOException e10) {
            try {
                str3 = System.getProperty("user.dir") + "\\";
            } catch (SecurityException unused5) {
                str3 = "";
            }
            throw new InternalError("Can't open " + str3 + str + " / " + e10.getMessage());
        }
    }

    public static v6.w b(String str) {
        String str2;
        String replace = str.replace(".", "_");
        int p10 = b2.a.f5233a.p(replace, "raw");
        try {
            return new v6.w(p10 != 0 ? b2.a.f5233a.o(p10) : b2.a.f5233a.r(replace, "raw"));
        } catch (IOException e10) {
            try {
                str2 = System.getProperty("user.dir") + "\\";
            } catch (SecurityException unused) {
                str2 = "";
            }
            throw new InternalError("Can't open " + str2 + replace + " / " + e10.getMessage());
        }
    }
}
