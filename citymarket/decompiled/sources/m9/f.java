package m9;

import com.google.maps.android.BuildConfig;
import org.apache.commons.lang.CharUtils;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private int f31292a = 0;

    /* renamed from: b, reason: collision with root package name */
    private String f31293b;

    public f(String str) {
        this.f31293b = str;
    }

    public void a() {
        int i10 = this.f31292a;
        if (i10 > 0) {
            this.f31292a = i10 - 1;
        }
    }

    public boolean b() {
        return this.f31292a < this.f31293b.length();
    }

    public char c() {
        if (!b()) {
            return (char) 0;
        }
        char charAt = this.f31293b.charAt(this.f31292a);
        this.f31292a++;
        return charAt;
    }

    public String d(int i10) {
        int i11 = this.f31292a;
        int i12 = i11 + i10;
        if (i12 >= this.f31293b.length()) {
            throw h("Substring bounds error");
        }
        this.f31292a += i10;
        return this.f31293b.substring(i11, i12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0054, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public char e() {
        char c10;
        char c11;
        while (true) {
            char c12 = c();
            if (c12 == '/') {
                char c13 = c();
                if (c13 == '*') {
                    while (true) {
                        char c14 = c();
                        if (c14 == 0) {
                            throw h("Unclosed comment.");
                        }
                        if (c14 == '*') {
                            if (c() == '/') {
                                break;
                            }
                            a();
                        }
                    }
                } else {
                    if (c13 != '/') {
                        a();
                        return '/';
                    }
                    do {
                        c10 = c();
                        if (c10 != '\n' && c10 != '\r') {
                        }
                    } while (c10 != 0);
                }
            } else if (c12 == '#') {
                do {
                    c11 = c();
                    if (c11 != '\n' && c11 != '\r') {
                    }
                } while (c11 != 0);
            } else if (c12 == 0 || c12 > ' ') {
                break;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0069, code lost:
    
        throw h("Unterminated string");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String f(char c10) {
        int i10;
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            char c11 = c();
            if (c11 == 0 || c11 == '\n' || c11 == '\r') {
                break;
            }
            if (c11 == '\\') {
                c11 = c();
                if (c11 == 'b') {
                    c11 = '\b';
                } else if (c11 == 'f') {
                    c11 = '\f';
                } else if (c11 == 'n') {
                    stringBuffer.append('\n');
                } else if (c11 != 'r') {
                    if (c11 != 'x') {
                        if (c11 != 't') {
                            i10 = c11 == 'u' ? 4 : 2;
                        } else {
                            c11 = '\t';
                        }
                    }
                    c11 = (char) Integer.parseInt(d(i10), 16);
                } else {
                    stringBuffer.append(CharUtils.CR);
                }
            } else if (c11 == c10) {
                return stringBuffer.toString();
            }
            stringBuffer.append(c11);
        }
    }

    public Object g() {
        char e10 = e();
        if (e10 == '\"' || e10 == '\'') {
            return f(e10);
        }
        if (e10 == '[') {
            a();
            return new c(this);
        }
        if (e10 == '{') {
            a();
            return new e(this);
        }
        StringBuffer stringBuffer = new StringBuffer();
        char c10 = e10;
        while (c10 >= ' ' && ",:]}/\\\"[{;=#".indexOf(c10) < 0) {
            stringBuffer.append(c10);
            c10 = c();
        }
        a();
        String trim = stringBuffer.toString().trim();
        if (trim.equals("")) {
            throw h("Missing value.");
        }
        if (trim.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (trim.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        if (trim.equalsIgnoreCase(BuildConfig.TRAVIS)) {
            return e.f31288c;
        }
        if ((e10 < '0' || e10 > '9') && e10 != '.' && e10 != '-' && e10 != '+') {
            return trim;
        }
        if (e10 == '0') {
            try {
                return (trim.length() <= 2 || !(trim.charAt(1) == 'x' || trim.charAt(1) == 'X')) ? new Integer(Integer.parseInt(trim, 8)) : new Integer(Integer.parseInt(trim.substring(2), 16));
            } catch (Exception unused) {
            }
        }
        try {
            try {
                try {
                    return new Integer(trim);
                } catch (Exception unused2) {
                    return trim;
                }
            } catch (Exception unused3) {
                return new Double(trim);
            }
        } catch (Exception unused4) {
            return new Long(trim);
        }
    }

    public d h(String str) {
        return new d(str + toString());
    }

    public String toString() {
        return " at character " + this.f31292a + " of " + this.f31293b;
    }
}
