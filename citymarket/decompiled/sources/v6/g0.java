package v6;

import com.genexus.android.websockets.WebSocketClient;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* loaded from: classes.dex */
public abstract class g0 {

    /* renamed from: a, reason: collision with root package name */
    static final Properties f34722a;

    /* renamed from: b, reason: collision with root package name */
    private static final String[][] f34723b;

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0045, code lost:
    
        if (r2 == false) goto L13;
     */
    static {
        Properties properties = new Properties();
        f34722a = properties;
        f34723b = new String[][]{new String[]{"Trace.Twofish_Algorithm", "true"}, new String[]{"Debug.Level.*", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED}, new String[]{"Debug.Level.Twofish_Algorithm", "9"}};
        try {
            InputStream resourceAsStream = g0.class.getResourceAsStream("Twofish.properties");
            boolean z10 = resourceAsStream != null;
            if (z10) {
                try {
                    try {
                        properties.load(resourceAsStream);
                        resourceAsStream.close();
                    } finally {
                    }
                } catch (Exception unused) {
                    int length = f34723b.length;
                    for (int i10 = 0; i10 < length; i10++) {
                        Properties properties2 = f34722a;
                        String[] strArr = f34723b[i10];
                        properties2.put(strArr[0], strArr[1]);
                    }
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
                }
            }
        } catch (IOException unused2) {
        }
    }

    public static String a(String str) {
        return f34722a.getProperty(str);
    }

    static boolean b(String str) {
        String a10 = a("Trace." + str);
        if (a10 == null) {
            return false;
        }
        return new Boolean(a10).booleanValue();
    }
}
