package t1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import org.apache.commons.io.IOUtils;

/* loaded from: classes.dex */
public class a implements d {

    /* renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f34218a;

    public a(HttpURLConnection httpURLConnection) {
        this.f34218a = httpURLConnection;
    }

    private String a(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb2.append(readLine);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb2.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34218a.disconnect();
    }

    @Override // t1.d
    public String f0() {
        return this.f34218a.getContentType();
    }

    @Override // t1.d
    public String i0() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f34218a.getURL() + ". Failed with " + this.f34218a.getResponseCode() + IOUtils.LINE_SEPARATOR_UNIX + a(this.f34218a);
        } catch (IOException e10) {
            w1.f.d("get error failed ", e10);
            return e10.getMessage();
        }
    }

    @Override // t1.d
    public boolean isSuccessful() {
        try {
            return this.f34218a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // t1.d
    public InputStream n0() {
        return this.f34218a.getInputStream();
    }
}
