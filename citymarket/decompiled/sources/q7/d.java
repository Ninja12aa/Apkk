package q7;

import aa.k;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import o9.w;
import org.apache.commons.io.IOUtils;
import x9.p;

/* loaded from: classes3.dex */
public abstract class d {
    public static final String a(InputStream inputStream) {
        String H;
        k.f(inputStream, "inputStream");
        try {
            try {
                H = w.H(p.e(new BufferedReader(new InputStreamReader(inputStream, "utf-8"))), IOUtils.LINE_SEPARATOR_UNIX, null, null, 0, null, null, 62, null);
                x9.c.a(inputStream, null);
                return H;
            } catch (Exception unused) {
                throw new RuntimeException("Can't parse HTML file.");
            }
        } finally {
        }
    }
}
