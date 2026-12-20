package m9;

import com.fasterxml.jackson.core.JsonFactory;
import com.genexus.android.websockets.WebSocketClient;
import com.google.maps.android.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
public class e implements m9.b, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f31288c = new b();

    /* renamed from: d, reason: collision with root package name */
    public static m9.a f31289d;

    /* renamed from: a, reason: collision with root package name */
    private HashMap f31290a;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList f31291b;

    private static final class b {
        private b() {
        }

        protected final Object clone() {
            return this;
        }

        public boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public String toString() {
            return BuildConfig.TRAVIS;
        }
    }

    public e() {
        this.f31290a = new HashMap();
        this.f31291b = new ArrayList();
    }

    public static String a(Date date) {
        return f31289d.a(date);
    }

    public static String h(Number number) {
        if (number == null) {
            throw new d("Null pointer");
        }
        n(number);
        String obj = number.toString();
        if (obj.indexOf(46) <= 0 || obj.indexOf(101) >= 0 || obj.indexOf(69) >= 0) {
            return obj;
        }
        while (obj.endsWith(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED)) {
            obj = obj.substring(0, obj.length() - 1);
        }
        return obj.endsWith(".") ? obj.substring(0, obj.length() - 1) : obj;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x002f. Please report as an issue. */
    public static String l(String str) {
        String str2;
        if (str == null || str.length() == 0) {
            return "\"\"";
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 4);
        stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '\f') {
                str2 = "\\f";
            } else if (charAt != '\r') {
                if (charAt == '\"' || charAt == '\\') {
                    stringBuffer.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                } else {
                    switch (charAt) {
                        case '\b':
                            str2 = "\\b";
                            break;
                        case '\t':
                            str2 = "\\t";
                            break;
                        case '\n':
                            str2 = "\\n";
                            break;
                        default:
                            if (charAt < ' ') {
                                str2 = "\\u" + ("000" + Integer.toHexString(charAt)).substring(r4.length() - 4);
                                break;
                            }
                            break;
                    }
                }
                stringBuffer.append(charAt);
            } else {
                str2 = "\\r";
            }
            stringBuffer.append(str2);
        }
        stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
        return stringBuffer.toString();
    }

    static void n(Object obj) {
        if (obj != null) {
            if (obj instanceof Double) {
                Double d10 = (Double) obj;
                if (d10.isInfinite() || d10.isNaN()) {
                    throw new d("JSON does not allow non-finite numbers");
                }
                return;
            }
            if (obj instanceof Float) {
                Float f10 = (Float) obj;
                if (f10.isInfinite() || f10.isNaN()) {
                    throw new d("JSON does not allow non-finite numbers.");
                }
            }
        }
    }

    static String o(Object obj) {
        if (obj == null) {
            return BuildConfig.TRAVIS;
        }
        if (obj instanceof Number) {
            return h((Number) obj);
        }
        if (!(obj instanceof Date)) {
            return ((obj instanceof Boolean) || (obj instanceof e) || (obj instanceof c)) ? obj.toString() : l(obj.toString());
        }
        return "\"" + a((Date) obj) + "\"";
    }

    public Object b(String str) {
        Object i10 = i(str);
        if (i10 != null) {
            return i10;
        }
        throw new d("JSONObject[" + l(str) + "] not found.");
    }

    public double c(String str) {
        Object b10 = b(str);
        try {
            return b10 instanceof Number ? ((Number) b10).doubleValue() : Double.valueOf((String) b10).doubleValue();
        } catch (Exception unused) {
            throw new d("JSONObject[" + l(str) + "] is not a number.");
        }
    }

    public int d(String str) {
        Object b10 = b(str);
        return b10 instanceof Number ? ((Number) b10).intValue() : (int) c(str);
    }

    public String e(String str) {
        return b(str).toString();
    }

    public boolean f(String str) {
        return this.f31290a.containsKey(str);
    }

    public Iterator g() {
        return this.f31291b.iterator();
    }

    public Object i(String str) {
        if (str == null) {
            return null;
        }
        return this.f31290a.get(str);
    }

    public String j(String str, String str2) {
        Object i10 = i(str);
        return i10 != null ? i10.toString() : str2;
    }

    public e k(String str, Object obj) {
        if (str == null) {
            throw new d("Null key.");
        }
        n(obj);
        if (!f(str)) {
            this.f31291b.add(str);
        }
        this.f31290a.put(str, obj);
        return this;
    }

    public Object m(String str) {
        if (this.f31291b.contains(str)) {
            this.f31291b.remove(str);
        }
        return this.f31290a.remove(str);
    }

    public String toString() {
        try {
            Iterator g10 = g();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (g10.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object next = g10.next();
                stringBuffer.append(l(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(o(this.f31290a.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public e(String str) {
        this(new f(str));
    }

    public e(f fVar) {
        this();
        if (fVar.e() != '{') {
            throw fVar.h("A JSONObject text must begin with '{'");
        }
        while (true) {
            char e10 = fVar.e();
            if (e10 == 0) {
                throw fVar.h("A JSONObject text must end with '}'");
            }
            if (e10 == '}') {
                return;
            }
            fVar.a();
            String obj = fVar.g().toString();
            char e11 = fVar.e();
            if (e11 == '=') {
                if (fVar.c() != '>') {
                    fVar.a();
                }
            } else if (e11 != ':') {
                throw fVar.h("Expected a ':' after a key");
            }
            k(obj, fVar.g());
            char e12 = fVar.e();
            if (e12 != ',' && e12 != ';') {
                if (e12 != '}') {
                    throw fVar.h("Expected a ',' or '}'");
                }
                return;
            } else if (fVar.e() == '}') {
                return;
            } else {
                fVar.a();
            }
        }
    }
}
