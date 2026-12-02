package j$.time.format;

import java.text.ParsePosition;

/* loaded from: classes2.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public String f10611a;

    /* renamed from: b, reason: collision with root package name */
    public String f10612b;

    /* renamed from: c, reason: collision with root package name */
    public final char f10613c;

    /* renamed from: d, reason: collision with root package name */
    public k f10614d;

    /* renamed from: e, reason: collision with root package name */
    public k f10615e;

    public boolean b(char c6, char c7) {
        return c6 == c7;
    }

    public k(String str, String str2, k kVar) {
        this.f10611a = str;
        this.f10612b = str2;
        this.f10614d = kVar;
        if (str.isEmpty()) {
            this.f10613c = (char) 65535;
        } else {
            this.f10613c = this.f10611a.charAt(0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        r0 = r0.f10615e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r0 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        r6.setIndex(r2);
        r5 = r0.c(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if (r5 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r2 != r1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (b(r0.f10613c, r5.charAt(r2)) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!e(charSequence, index, length)) {
            return null;
        }
        int length2 = this.f10611a.length() + index;
        k kVar = this.f10614d;
        if (kVar != null) {
        }
        parsePosition.setIndex(length2);
        return this.f10612b;
    }

    public k d(String str, String str2, k kVar) {
        return new k(str, str2, kVar);
    }

    public boolean e(CharSequence charSequence, int i6, int i7) {
        if (charSequence instanceof String) {
            return ((String) charSequence).startsWith(this.f10611a, i6);
        }
        int length = this.f10611a.length();
        if (length > i7 - i6) {
            return false;
        }
        int i8 = 0;
        while (true) {
            int i9 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i10 = i8 + 1;
            int i11 = i6 + 1;
            if (!b(this.f10611a.charAt(i8), charSequence.charAt(i6))) {
                return false;
            }
            i6 = i11;
            length = i9;
            i8 = i10;
        }
    }

    public final boolean a(String str, String str2) {
        int i6 = 0;
        while (i6 < str.length() && i6 < this.f10611a.length() && b(str.charAt(i6), this.f10611a.charAt(i6))) {
            i6++;
        }
        if (i6 == this.f10611a.length()) {
            if (i6 < str.length()) {
                String substring = str.substring(i6);
                for (k kVar = this.f10614d; kVar != null; kVar = kVar.f10615e) {
                    if (b(kVar.f10613c, substring.charAt(0))) {
                        return kVar.a(substring, str2);
                    }
                }
                k d6 = d(substring, str2, null);
                d6.f10615e = this.f10614d;
                this.f10614d = d6;
                return true;
            }
            this.f10612b = str2;
            return true;
        }
        k d7 = d(this.f10611a.substring(i6), this.f10612b, this.f10614d);
        this.f10611a = str.substring(0, i6);
        this.f10614d = d7;
        if (i6 < str.length()) {
            this.f10614d.f10615e = d(str.substring(i6), str2, null);
            this.f10612b = null;
            return true;
        }
        this.f10612b = str2;
        return true;
    }
}
