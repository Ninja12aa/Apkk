package wb;

/* loaded from: classes3.dex */
public class c0 implements lc.t {

    /* renamed from: f, reason: collision with root package name */
    public static final String f35508f = null;

    /* renamed from: c, reason: collision with root package name */
    public String[] f35511c;

    /* renamed from: a, reason: collision with root package name */
    public short f35509a = 1;

    /* renamed from: b, reason: collision with root package name */
    public short f35510b = 1;

    /* renamed from: d, reason: collision with root package name */
    public lc.q f35512d = null;

    /* renamed from: e, reason: collision with root package name */
    private String f35513e = null;

    private boolean k(c0 c0Var) {
        short s10 = this.f35509a;
        if (s10 == c0Var.f35509a) {
            if (s10 == 1) {
                return true;
            }
            if (s10 == 2) {
                return this.f35511c[0] == c0Var.f35511c[0];
            }
            if (this.f35511c.length == c0Var.f35511c.length) {
                int i10 = 0;
                while (true) {
                    String[] strArr = this.f35511c;
                    if (i10 >= strArr.length) {
                        return true;
                    }
                    if (!l(strArr[i10], c0Var.f35511c)) {
                        return false;
                    }
                    i10++;
                }
            }
        }
        return false;
    }

    @Override // lc.p
    public String getName() {
        return null;
    }

    @Override // lc.p
    public String i() {
        return null;
    }

    public boolean j(String str) {
        short s10 = this.f35509a;
        if (s10 == 1) {
            return true;
        }
        if (s10 == 2) {
            int length = this.f35511c.length;
            boolean z10 = false;
            for (int i10 = 0; i10 < length && !z10; i10++) {
                if (str == this.f35511c[i10]) {
                    z10 = true;
                }
            }
            if (!z10) {
                return true;
            }
        }
        if (this.f35509a == 3) {
            int length2 = this.f35511c.length;
            for (int i11 = 0; i11 < length2; i11++) {
                if (str == this.f35511c[i11]) {
                    return true;
                }
            }
        }
        return false;
    }

    boolean l(String str, String[] strArr) {
        boolean z10 = false;
        for (int i10 = 0; i10 < strArr.length && !z10; i10++) {
            if (str == strArr[i10]) {
                z10 = true;
            }
        }
        return z10;
    }

    public String m() {
        short s10 = this.f35510b;
        return s10 != 1 ? s10 != 2 ? s10 != 3 ? "invalid value" : "lax" : "skip" : "strict";
    }

    String[] n(String[] strArr, String[] strArr2) {
        String[] strArr3 = new String[Math.min(strArr.length, strArr2.length)];
        int i10 = 0;
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (l(strArr[i11], strArr2)) {
                strArr3[i10] = strArr[i11];
                i10++;
            }
        }
        String[] strArr4 = new String[i10];
        System.arraycopy(strArr3, 0, strArr4, 0, i10);
        return strArr4;
    }

    public boolean o(c0 c0Var) {
        if (c0Var == null) {
            return false;
        }
        short s10 = c0Var.f35509a;
        if (s10 == 1) {
            return true;
        }
        short s11 = this.f35509a;
        if (s11 == 2 && s10 == 2 && this.f35511c[0] == c0Var.f35511c[0]) {
            return true;
        }
        if (s11 == 3) {
            if (s10 == 3 && r(this.f35511c, c0Var.f35511c)) {
                return true;
            }
            if (c0Var.f35509a == 2 && !l(c0Var.f35511c[0], this.f35511c) && !l(f35508f, this.f35511c)) {
                return true;
            }
        }
        return false;
    }

    public c0 p(c0 c0Var, short s10) {
        short s11;
        String[] strArr;
        String[] strArr2;
        if (c0Var == null) {
            return null;
        }
        c0 c0Var2 = new c0();
        c0Var2.f35510b = s10;
        if (k(c0Var)) {
            c0Var2.f35509a = this.f35509a;
            c0Var2.f35511c = this.f35511c;
        } else {
            short s12 = this.f35509a;
            if (s12 == 1 || (s11 = c0Var.f35509a) == 1) {
                if (s12 != 1) {
                    c0Var = this;
                }
                c0Var2.f35509a = c0Var.f35509a;
                c0Var2.f35511c = c0Var.f35511c;
            } else if ((s12 == 2 && s11 == 3) || (s12 == 3 && s11 == 2)) {
                if (s12 == 2) {
                    strArr = this.f35511c;
                    strArr2 = c0Var.f35511c;
                } else {
                    strArr = c0Var.f35511c;
                    strArr2 = this.f35511c;
                }
                String[] strArr3 = new String[strArr2.length];
                int i10 = 0;
                for (String str : strArr2) {
                    if (str != strArr[0] && str != f35508f) {
                        strArr3[i10] = str;
                        i10++;
                    }
                }
                c0Var2.f35509a = (short) 3;
                String[] strArr4 = new String[i10];
                c0Var2.f35511c = strArr4;
                System.arraycopy(strArr3, 0, strArr4, 0, i10);
            } else if (s12 == 3 && s11 == 3) {
                c0Var2.f35509a = (short) 3;
                c0Var2.f35511c = n(this.f35511c, c0Var.f35511c);
            } else if (s12 == 2 && s11 == 2) {
                String str2 = this.f35511c[0];
                String str3 = f35508f;
                if (str2 != str3 && c0Var.f35511c[0] != str3) {
                    return null;
                }
                if (str2 != str3) {
                    c0Var = this;
                }
                c0Var2.f35509a = c0Var.f35509a;
                c0Var2.f35511c = c0Var.f35511c;
            }
        }
        return c0Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        if (r4 != false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c0 q(c0 c0Var, short s10) {
        short s11;
        String[] strArr;
        String[] strArr2;
        if (c0Var == null) {
            return null;
        }
        c0 c0Var2 = new c0();
        c0Var2.f35510b = s10;
        if (k(c0Var)) {
            c0Var2.f35509a = this.f35509a;
            c0Var2.f35511c = this.f35511c;
        } else {
            short s12 = this.f35509a;
            if (s12 != 1 && (s11 = c0Var.f35509a) != 1) {
                if (s12 == 3 && s11 == 3) {
                    c0Var2.f35509a = (short) 3;
                    c0Var2.f35511c = s(this.f35511c, c0Var.f35511c);
                } else if (s12 == 2 && s11 == 2) {
                    c0Var2.f35509a = (short) 2;
                    c0Var2.f35511c = new String[]{r10, r10};
                    String str = f35508f;
                } else if ((s12 == 2 && s11 == 3) || (s12 == 3 && s11 == 2)) {
                    if (s12 == 2) {
                        strArr = this.f35511c;
                        strArr2 = c0Var.f35511c;
                    } else {
                        strArr = c0Var.f35511c;
                        strArr2 = this.f35511c;
                    }
                    String str2 = f35508f;
                    boolean l10 = l(str2, strArr2);
                    String str3 = strArr[0];
                    if (str3 != str2) {
                        boolean l11 = l(str3, strArr2);
                        if (!l11 || !l10) {
                            if (!l11 || l10) {
                                if (!l11 && l10) {
                                    return null;
                                }
                                c0Var2.f35509a = (short) 2;
                                c0Var2.f35511c = strArr;
                            } else {
                                c0Var2.f35509a = (short) 2;
                                c0Var2.f35511c = new String[]{str2, str2};
                            }
                        }
                    }
                }
            }
            c0Var2.f35509a = (short) 1;
        }
        return c0Var2;
    }

    boolean r(String[] strArr, String[] strArr2) {
        for (String str : strArr) {
            if (!l(str, strArr2)) {
                return false;
            }
        }
        return true;
    }

    String[] s(String[] strArr, String[] strArr2) {
        String[] strArr3 = new String[strArr.length];
        int i10 = 0;
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (!l(strArr[i11], strArr2)) {
                strArr3[i10] = strArr[i11];
                i10++;
            }
        }
        String[] strArr4 = new String[strArr2.length + i10];
        System.arraycopy(strArr3, 0, strArr4, 0, i10);
        System.arraycopy(strArr2, 0, strArr4, i10, strArr2.length);
        return strArr4;
    }

    public boolean t(c0 c0Var) {
        short s10 = this.f35510b;
        if (s10 == 3 && c0Var.f35510b == 1) {
            return true;
        }
        return s10 == 2 && c0Var.f35510b != 2;
    }

    public String toString() {
        if (this.f35513e == null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("WC[");
            short s10 = this.f35509a;
            if (s10 == 1) {
                stringBuffer.append("##any");
            } else if (s10 == 2) {
                stringBuffer.append("##other");
                stringBuffer.append(":\"");
                String str = this.f35511c[0];
                if (str != null) {
                    stringBuffer.append(str);
                }
                stringBuffer.append("\"");
            } else if (s10 == 3 && this.f35511c.length != 0) {
                stringBuffer.append("\"");
                String str2 = this.f35511c[0];
                if (str2 != null) {
                    stringBuffer.append(str2);
                }
                stringBuffer.append("\"");
                for (int i10 = 1; i10 < this.f35511c.length; i10++) {
                    stringBuffer.append(",\"");
                    String str3 = this.f35511c[i10];
                    if (str3 != null) {
                        stringBuffer.append(str3);
                    }
                    stringBuffer.append("\"");
                }
            }
            stringBuffer.append(']');
            this.f35513e = stringBuffer.toString();
        }
        return this.f35513e;
    }
}
