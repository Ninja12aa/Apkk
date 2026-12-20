package com.genexus.xml;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Stack;
import java.util.Vector;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import v6.y;

/* loaded from: classes.dex */
public class k {

    /* renamed from: w, reason: collision with root package name */
    private static boolean f7868w;

    /* renamed from: a, reason: collision with root package name */
    private String f7869a;

    /* renamed from: b, reason: collision with root package name */
    private String f7870b;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7876h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7877i;

    /* renamed from: t, reason: collision with root package name */
    private OutputStream f7888t;

    /* renamed from: c, reason: collision with root package name */
    private Stack f7871c = new Stack();

    /* renamed from: d, reason: collision with root package name */
    private Vector f7872d = new Vector();

    /* renamed from: e, reason: collision with root package name */
    private Hashtable f7873e = new Hashtable();

    /* renamed from: f, reason: collision with root package name */
    private StringWriter f7874f = null;

    /* renamed from: g, reason: collision with root package name */
    private int f7875g = 0;

    /* renamed from: j, reason: collision with root package name */
    private String f7878j = "\t";

    /* renamed from: k, reason: collision with root package name */
    private String f7879k = "";

    /* renamed from: l, reason: collision with root package name */
    private short f7880l = 1;

    /* renamed from: m, reason: collision with root package name */
    private int f7881m = 0;

    /* renamed from: n, reason: collision with root package name */
    private boolean f7882n = true;

    /* renamed from: o, reason: collision with root package name */
    private boolean f7883o = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f7884p = false;

    /* renamed from: q, reason: collision with root package name */
    private boolean f7885q = false;

    /* renamed from: r, reason: collision with root package name */
    private String f7886r = "";

    /* renamed from: s, reason: collision with root package name */
    private Writer f7887s = null;

    /* renamed from: u, reason: collision with root package name */
    private int f7889u = 0;

    /* renamed from: v, reason: collision with root package name */
    private StringBuffer f7890v = null;

    private boolean a() {
        String str;
        if (!this.f7877i) {
            return false;
        }
        y yVar = (y) this.f7871c.peek();
        String str2 = (String) this.f7873e.get(yVar.f34781b);
        if (yVar.f34781b.length() != 0 && (str2 == null || (this.f7870b.length() > 0 && !str2.equals(this.f7870b)))) {
            str2 = this.f7870b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("xmlns");
            if (str2.length() > 0) {
                str = ":" + str2;
            } else {
                str = "";
            }
            sb2.append(str);
            p(sb2.toString(), yVar.f34781b);
        }
        String str3 = str2 != null ? str2 : "";
        m(g() - 1);
        try {
            this.f7887s.write("<");
            if (str3.length() > 0) {
                this.f7887s.write(str3);
                this.f7887s.write(":");
            }
            this.f7887s.write(yVar.f34780a);
            Enumeration elements = this.f7872d.elements();
            while (elements.hasMoreElements()) {
                y yVar2 = (y) elements.nextElement();
                Writer writer = this.f7887s;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(" ");
                sb3.append(yVar2.f34780a);
                sb3.append("=\"");
                sb3.append(h2.g.H1(yVar2.f34781b, this.f7889u != 0, true));
                sb3.append("\"");
                writer.write(sb3.toString());
            }
            this.f7872d.removeAllElements();
            if (this.f7876h) {
                this.f7876h = false;
                if (b(this.f7869a)) {
                    this.f7887s.write("/>\n");
                } else {
                    this.f7887s.write(">");
                    this.f7887s.write(h2.g.H1(this.f7869a, this.f7889u != 0, false));
                    this.f7887s.write("</");
                    if (str3.length() > 0) {
                        this.f7887s.write(str3);
                        this.f7887s.write(":");
                    }
                    this.f7887s.write(yVar.f34780a);
                    this.f7887s.write(">\n");
                }
                this.f7871c.pop();
            } else if (this.f7885q && b(this.f7869a) && !f7868w) {
                this.f7887s.write("/>\n");
                this.f7885q = false;
            } else if (this.f7875g == 0) {
                this.f7887s.write(">\n");
            } else {
                this.f7887s.write(">");
            }
            this.f7877i = false;
        } catch (IOException | NullPointerException unused) {
            this.f7881m = 2;
        }
        return true;
    }

    private boolean b(String str) {
        return str == null || str.length() == 0;
    }

    private boolean c(String str, String str2) {
        a();
        this.f7871c.push(new y(str, str2));
        this.f7877i = true;
        return true;
    }

    private boolean d(String str) {
        this.f7876h = true;
        this.f7869a = str;
        return true;
    }

    private void e() {
        if (this.f7887s != null || this.f7888t == null) {
            return;
        }
        try {
            this.f7887s = new OutputStreamWriter(this.f7888t, this.f7886r);
        } catch (UnsupportedEncodingException unused) {
            this.f7887s = new OutputStreamWriter(this.f7888t);
        }
    }

    private int g() {
        return this.f7871c.size();
    }

    private void l() {
        m(g());
    }

    private void m(int i10) {
        try {
            int i11 = this.f7875g;
            if (i11 == 2) {
                return;
            }
            if (i11 == 1) {
                this.f7875g = 2;
            }
            if (this.f7884p) {
                this.f7887s.write(IOUtils.LINE_SEPARATOR_UNIX);
            }
            this.f7884p = false;
            short s10 = this.f7880l;
            if (s10 == 0 || i10 <= 0) {
                return;
            }
            this.f7887s.write(h2.g.R1(this.f7878j, i10 * s10));
        } catch (IOException | NullPointerException unused) {
            this.f7881m = 2;
        }
    }

    public byte A(String str) {
        e();
        a();
        return !c(str, "") ? (byte) 1 : (byte) 0;
    }

    public byte B() {
        while (!this.f7871c.empty()) {
            t();
        }
        try {
            Writer writer = this.f7887s;
            if (writer == null) {
                return (byte) 0;
            }
            writer.close();
            this.f7887s = null;
            return (byte) 0;
        } catch (IOException unused) {
            return (byte) 0;
        }
    }

    public byte C() {
        e();
        this.f7885q = true;
        a();
        if (this.f7871c.empty()) {
            this.f7881m = 1;
            this.f7879k = "Stack underflow";
            this.f7885q = false;
            return (byte) 1;
        }
        y yVar = (y) this.f7871c.pop();
        if (this.f7885q) {
            l();
            String str = (String) this.f7873e.get(yVar.f34781b);
            if (str == null) {
                str = "";
            }
            try {
                if (StringUtils.isNotEmpty(str)) {
                    this.f7887s.write("</" + str + ":" + yVar.f34780a + ">\n");
                } else {
                    this.f7887s.write("</" + yVar.f34780a + ">\n");
                }
            } catch (IOException | NullPointerException unused) {
                this.f7881m = 2;
            }
            this.f7885q = false;
        }
        this.f7875g = 0;
        return (byte) this.f7881m;
    }

    public byte D(String str) {
        e();
        a();
        try {
            this.f7887s.write(str);
            this.f7884p = true;
        } catch (IOException | NullPointerException unused) {
            this.f7881m = 2;
        }
        return (byte) this.f7881m;
    }

    public byte E(String str) {
        e();
        a();
        try {
            this.f7887s.write(h2.g.H1(str, this.f7889u != 0, false));
        } catch (IOException | NullPointerException unused) {
            this.f7881m = 2;
        }
        return (byte) this.f7881m;
    }

    public byte F(String str, String str2) {
        A(str);
        return !d(str2) ? (byte) 1 : (byte) 0;
    }

    public byte f() {
        B();
        return (byte) 0;
    }

    public short h() {
        return (short) this.f7881m;
    }

    public String i(String str) {
        String trim = str.trim();
        if (trim.startsWith("xmlns:")) {
            return trim.substring(6);
        }
        return null;
    }

    public String j() {
        StringWriter stringWriter = this.f7874f;
        return stringWriter == null ? "" : stringWriter.toString();
    }

    public byte k() {
        this.f7874f = new StringWriter();
        this.f7871c.removeAllElements();
        B();
        this.f7884p = false;
        this.f7887s = new PrintWriter(this.f7874f);
        return (byte) 0;
    }

    public void n(String str) {
        this.f7886r = h2.g.x1(str);
    }

    public void o(Writer writer) {
        this.f7887s = writer;
    }

    public byte p(String str, String str2) {
        if (this.f7877i || this.f7876h) {
            this.f7872d.addElement(new y(str, str2));
            String i10 = i(str);
            if (i10 != null) {
                this.f7873e.put(str2.trim(), i10);
            }
        } else {
            this.f7881m = 1;
        }
        return (byte) this.f7881m;
    }

    public void q(String str) {
        e();
        a();
        l();
        try {
            this.f7887s.write("<![CDATA[" + str + "]]>\n");
        } catch (IOException | NullPointerException unused) {
            this.f7881m = 2;
        }
    }

    public void r(String str) {
        e();
        a();
        l();
        try {
            this.f7887s.write("<!--" + str + "-->\n");
        } catch (IOException | NullPointerException unused) {
            this.f7881m = 2;
        }
    }

    public byte s(String str, String str2) {
        a();
        this.f7883o = true;
        F(str, str2);
        return (byte) 0;
    }

    public byte t() {
        return C();
    }

    public void u(String str, String str2) {
        e();
        a();
        l();
        try {
            this.f7887s.write("<?" + str + " " + str2 + "?>\n");
        } catch (IOException | NullPointerException unused) {
            this.f7881m = 2;
        }
    }

    public byte v(String str) {
        a();
        return D(str);
    }

    public void w(String str) {
        x(str, 0);
    }

    public void x(String str, int i10) {
        String x12;
        n(str);
        StringBuffer stringBuffer = this.f7890v;
        int i11 = 0;
        if (stringBuffer != null) {
            stringBuffer.setLength(0);
            this.f7890v.append(this.f7886r);
        }
        e();
        try {
            try {
                h2.g.z1(str);
                x12 = h2.g.Y0(str.trim());
            } catch (Throwable unused) {
                x12 = h2.g.x1(str);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("<?xml version=\"1.0\" encoding=\"");
            sb2.append(x12);
            sb2.append("\"");
            sb2.append(i10 != 0 ? " standalone=\"yes\"" : "");
            sb2.append("?>\n");
            String sb3 = sb2.toString();
            if (this.f7888t != null) {
                while (i11 < sb3.length()) {
                    this.f7888t.write((byte) sb3.charAt(i11));
                    i11++;
                }
            } else {
                while (i11 < sb3.length()) {
                    this.f7887s.write((byte) sb3.charAt(i11));
                    i11++;
                }
            }
        } catch (IOException | NullPointerException unused2) {
            this.f7881m = 2;
        }
    }

    public byte y(String str) {
        return A(str);
    }

    public byte z(String str) {
        this.f7875g = 1;
        a();
        return E(str);
    }
}
