package HTTPClient;

import com.fasterxml.jackson.core.JsonFactory;

/* loaded from: classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private String f267a;

    /* renamed from: b, reason: collision with root package name */
    private String f268b;

    /* renamed from: c, reason: collision with root package name */
    private h0[] f269c;

    public u(String str) {
        this.f267a = str;
        this.f268b = null;
        this.f269c = new h0[0];
    }

    public void a(StringBuffer stringBuffer) {
        stringBuffer.append(this.f267a);
        String str = this.f268b;
        if (str != null) {
            if (b1.k(str)) {
                stringBuffer.append("=\"");
                stringBuffer.append(b1.o(this.f268b, "\\\""));
                stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            } else {
                stringBuffer.append('=');
                stringBuffer.append(this.f268b);
            }
        }
        for (int i10 = 0; i10 < this.f269c.length; i10++) {
            stringBuffer.append(";");
            stringBuffer.append(this.f269c[i10].a());
            String b10 = this.f269c[i10].b();
            if (b10 != null) {
                if (b1.k(b10)) {
                    stringBuffer.append("=\"");
                    stringBuffer.append(b1.o(b10, "\\\""));
                    stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
                } else {
                    stringBuffer.append('=');
                    stringBuffer.append(b10);
                }
            }
        }
    }

    public String b() {
        return this.f267a;
    }

    public h0[] c() {
        return this.f269c;
    }

    public String d() {
        return this.f268b;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof u)) {
            return false;
        }
        return this.f267a.equalsIgnoreCase(((u) obj).f267a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        a(stringBuffer);
        return stringBuffer.toString();
    }

    public u(String str, String str2, h0[] h0VarArr) {
        this.f267a = str;
        this.f268b = str2;
        if (h0VarArr == null) {
            this.f269c = new h0[0];
            return;
        }
        h0[] h0VarArr2 = new h0[h0VarArr.length];
        this.f269c = h0VarArr2;
        System.arraycopy(h0VarArr, 0, h0VarArr2, 0, h0VarArr.length);
    }
}
