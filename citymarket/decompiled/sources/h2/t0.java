package h2;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.text.MessageFormat;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Properties;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public class t0 {

    /* renamed from: c, reason: collision with root package name */
    static Hashtable f28566c = new Hashtable();

    /* renamed from: a, reason: collision with root package name */
    Properties f28567a = new Properties();

    /* renamed from: b, reason: collision with root package name */
    MessageFormat f28568b;

    private t0(String str, Locale locale) {
        e(str);
        MessageFormat messageFormat = new MessageFormat("");
        this.f28568b = messageFormat;
        messageFormat.setLocale(locale);
    }

    private String a(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 0;
        while (true) {
            if (i10 >= str.length()) {
                break;
            }
            if (str.charAt(i10) != ' ') {
                stringBuffer.append(str2);
                break;
            }
            stringBuffer.append(PolyshapeWriter.KEY_SEPERATOR);
            i10++;
        }
        for (int length = str.length() - 1; length >= 0 && str.charAt(length) == ' '; length--) {
            stringBuffer.append(PolyshapeWriter.KEY_SEPERATOR);
        }
        return stringBuffer.toString();
    }

    public static t0 d(String str, Locale locale) {
        t0 t0Var = (t0) f28566c.get(str);
        if (t0Var != null) {
            return t0Var;
        }
        t0 t0Var2 = new t0(str, locale);
        f28566c.put(str, t0Var2);
        return t0Var2;
    }

    private void e(String str) {
        try {
            InputStream a10 = l6.v.f30566n.a(str);
            if (a10 != null) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a10, "UTF8"));
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            } else {
                                f(readLine);
                            }
                        } finally {
                        }
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        a10.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            if (a10 != null) {
                a10.close();
            }
        } catch (FileNotFoundException e10) {
            e = e10;
            System.err.println(e.toString());
        } catch (UnsupportedEncodingException e11) {
            e = e11;
            System.err.println(e.toString());
        } catch (IOException e12) {
            e = e12;
            System.err.println(e.toString());
        }
    }

    private void f(String str) {
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer();
        String str2 = null;
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if ((charAt != '=' && charAt != '\\') || ((charAt == '=' && z11) || (charAt == '\\' && z11))) {
                stringBuffer.append(charAt);
            }
            if (charAt == '=' && !z11) {
                z10 = true;
                str2 = stringBuffer.toString();
                stringBuffer = new StringBuffer();
            }
            if (z11) {
                z11 = false;
            } else if (charAt == '\\') {
                z11 = true;
            }
        }
        if (length <= 0 || str2 == null || !z10 || stringBuffer.length() <= 0) {
            return;
        }
        this.f28567a.put(str2, stringBuffer.toString());
    }

    public String b(String str) {
        boolean z10 = false;
        if (str != null && str.length() > 0 && (str.charAt(0) == ' ' || str.charAt(str.length() - 1) == ' ')) {
            z10 = true;
        }
        String property = this.f28567a.getProperty(z10 ? str.trim() : str);
        return property != null ? z10 ? a(str, property) : property : str;
    }

    public String c(String str, Object[] objArr) {
        String format;
        boolean z10 = false;
        if (str != null && str.length() > 0 && (str.charAt(0) == ' ' || str.charAt(str.length() - 1) == ' ')) {
            z10 = true;
        }
        String property = this.f28567a.getProperty(z10 ? str.trim() : str);
        if (property == null) {
            return str;
        }
        synchronized (this) {
            this.f28568b.applyPattern(property);
            format = this.f28568b.format(objArr);
        }
        return z10 ? a(str, format) : format;
    }
}
