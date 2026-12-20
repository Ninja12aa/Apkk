package HTTPClient;

/* loaded from: classes.dex */
class p implements m {

    /* renamed from: a, reason: collision with root package name */
    private String[] f207a = new String[0];

    /* renamed from: b, reason: collision with root package name */
    private String[] f208b = new String[0];

    p() {
        String str;
        String str2 = null;
        try {
            str = System.getProperty("HTTPClient.cookies.hosts.accept");
        } catch (Exception unused) {
            str = null;
        }
        for (String str3 : b1.y(str)) {
            c(str3.toLowerCase());
        }
        try {
            str2 = System.getProperty("HTTPClient.cookies.hosts.reject");
        } catch (Exception unused2) {
        }
        for (String str4 : b1.y(str2)) {
            d(str4.toLowerCase());
        }
    }

    @Override // HTTPClient.m
    public boolean a(l lVar, p0 p0Var) {
        return true;
    }

    @Override // HTTPClient.m
    public boolean b(l lVar, p0 p0Var, q0 q0Var) {
        String G = p0Var.getConnection().G();
        if (G.indexOf(46) == -1) {
            G = G + ".local";
        }
        int i10 = 0;
        while (true) {
            String[] strArr = this.f208b;
            if (i10 >= strArr.length) {
                int i11 = 0;
                while (true) {
                    String[] strArr2 = this.f207a;
                    if (i11 >= strArr2.length || strArr2[i11].length() == 0 || ((this.f207a[i11].charAt(0) == '.' && G.endsWith(this.f207a[i11])) || (this.f207a[i11].charAt(0) != '.' && G.equals(this.f207a[i11])))) {
                        break;
                    }
                    i11++;
                }
                return true;
            }
            if (strArr[i10].length() == 0 || ((this.f208b[i10].charAt(0) == '.' && G.endsWith(this.f208b[i10])) || (this.f208b[i10].charAt(0) != '.' && G.equals(this.f208b[i10])))) {
                break;
            }
            i10++;
        }
        return false;
    }

    void c(String str) {
        if (str.indexOf(46) == -1 && str.length() > 0) {
            str = str + ".local";
        }
        int i10 = 0;
        while (true) {
            String[] strArr = this.f207a;
            if (i10 >= strArr.length) {
                String[] v10 = b1.v(strArr, strArr.length + 1);
                this.f207a = v10;
                v10[v10.length - 1] = str;
                return;
            } else {
                if (str.endsWith(strArr[i10])) {
                    return;
                }
                if (this.f207a[i10].endsWith(str)) {
                    this.f207a[i10] = str;
                    return;
                }
                i10++;
            }
        }
    }

    void d(String str) {
        if (str.indexOf(46) == -1 && str.length() > 0) {
            str = str + ".local";
        }
        int i10 = 0;
        while (true) {
            String[] strArr = this.f208b;
            if (i10 >= strArr.length) {
                String[] v10 = b1.v(strArr, strArr.length + 1);
                this.f208b = v10;
                v10[v10.length - 1] = str;
                return;
            } else {
                if (str.endsWith(strArr[i10])) {
                    return;
                }
                if (this.f208b[i10].endsWith(str)) {
                    this.f208b[i10] = str;
                    return;
                }
                i10++;
            }
        }
    }
}
