package ic;

import com.fasterxml.jackson.core.JsonFactory;

/* loaded from: classes3.dex */
public class c implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public String f29468a;

    /* renamed from: b, reason: collision with root package name */
    public String f29469b;

    /* renamed from: c, reason: collision with root package name */
    public String f29470c;

    /* renamed from: d, reason: collision with root package name */
    public String f29471d;

    public c() {
        a();
    }

    public void a() {
        this.f29468a = null;
        this.f29469b = null;
        this.f29470c = null;
        this.f29471d = null;
    }

    public void b(c cVar) {
        this.f29468a = cVar.f29468a;
        this.f29469b = cVar.f29469b;
        this.f29470c = cVar.f29470c;
        this.f29471d = cVar.f29471d;
    }

    public void c(String str, String str2, String str3, String str4) {
        this.f29468a = str;
        this.f29469b = str2;
        this.f29470c = str3;
        this.f29471d = str4;
    }

    public Object clone() {
        return new c(this);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        String str = cVar.f29471d;
        return str != null ? this.f29471d == str && this.f29469b == cVar.f29469b : this.f29471d == null && this.f29470c == cVar.f29470c;
    }

    public int hashCode() {
        String str = this.f29471d;
        if (str != null) {
            int hashCode = str.hashCode();
            String str2 = this.f29469b;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }
        String str3 = this.f29470c;
        if (str3 != null) {
            return str3.hashCode();
        }
        return 0;
    }

    public String toString() {
        boolean z10;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z11 = true;
        if (this.f29468a != null) {
            stringBuffer.append("prefix=\"");
            stringBuffer.append(this.f29468a);
            stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f29469b != null) {
            if (z10) {
                stringBuffer.append(',');
            }
            stringBuffer.append("localpart=\"");
            stringBuffer.append(this.f29469b);
            stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            z10 = true;
        }
        if (this.f29470c != null) {
            if (z10) {
                stringBuffer.append(',');
            }
            stringBuffer.append("rawname=\"");
            stringBuffer.append(this.f29470c);
            stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
        } else {
            z11 = z10;
        }
        if (this.f29471d != null) {
            if (z11) {
                stringBuffer.append(',');
            }
            stringBuffer.append("uri=\"");
            stringBuffer.append(this.f29471d);
            stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
        }
        return stringBuffer.toString();
    }

    public c(c cVar) {
        b(cVar);
    }

    public c(String str, String str2, String str3, String str4) {
        c(str, str2, str3, str4);
    }
}
