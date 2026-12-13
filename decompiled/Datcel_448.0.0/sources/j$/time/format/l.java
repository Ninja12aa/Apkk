package j$.time.format;

import java.text.ParsePosition;
import java.util.Iterator;
import java.util.Set;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes2.dex */
class l {

    /* renamed from: a, reason: collision with root package name */
    protected String f13118a;

    /* renamed from: b, reason: collision with root package name */
    protected String f13119b;

    /* renamed from: c, reason: collision with root package name */
    protected char f13120c;

    /* renamed from: d, reason: collision with root package name */
    protected l f13121d;

    /* renamed from: e, reason: collision with root package name */
    protected l f13122e;

    /* synthetic */ l(String str, String str2, l lVar, int i9) {
        this(str, str2, lVar);
    }

    protected boolean b(char c3, char c9) {
        return c3 == c9;
    }

    private l(String str, String str2, l lVar) {
        this.f13118a = str;
        this.f13119b = str2;
        this.f13121d = lVar;
        if (str.isEmpty()) {
            this.f13120c = (char) 65535;
        } else {
            this.f13120c = this.f13118a.charAt(0);
        }
    }

    public static l e(Set set, q qVar) {
        l lVar = qVar.j() ? new l(StringUtils.EMPTY, null, null) : new k(StringUtils.EMPTY, null, null);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            lVar.a(str, str);
        }
        return lVar;
    }

    public final String c(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!f(charSequence, index, length)) {
            return null;
        }
        int length2 = this.f13118a.length() + index;
        l lVar = this.f13121d;
        if (lVar != null && length2 != length) {
            while (true) {
                if (b(lVar.f13120c, charSequence.charAt(length2))) {
                    parsePosition.setIndex(length2);
                    String c3 = lVar.c(charSequence, parsePosition);
                    if (c3 != null) {
                        return c3;
                    }
                } else {
                    lVar = lVar.f13122e;
                    if (lVar == null) {
                        break;
                    }
                }
            }
        }
        parsePosition.setIndex(length2);
        return this.f13119b;
    }

    protected l d(String str, String str2, l lVar) {
        return new l(str, str2, lVar);
    }

    protected boolean f(CharSequence charSequence, int i9, int i10) {
        if (charSequence instanceof String) {
            return ((String) charSequence).startsWith(this.f13118a, i9);
        }
        int length = this.f13118a.length();
        if (length > i10 - i9) {
            return false;
        }
        int i11 = 0;
        while (true) {
            int i12 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i13 = i11 + 1;
            int i14 = i9 + 1;
            if (!b(this.f13118a.charAt(i11), charSequence.charAt(i9))) {
                return false;
            }
            i9 = i14;
            length = i12;
            i11 = i13;
        }
    }

    private boolean a(String str, String str2) {
        int i9 = 0;
        while (i9 < str.length() && i9 < this.f13118a.length() && b(str.charAt(i9), this.f13118a.charAt(i9))) {
            i9++;
        }
        if (i9 == this.f13118a.length()) {
            if (i9 < str.length()) {
                String substring = str.substring(i9);
                for (l lVar = this.f13121d; lVar != null; lVar = lVar.f13122e) {
                    if (b(lVar.f13120c, substring.charAt(0))) {
                        return lVar.a(substring, str2);
                    }
                }
                l d4 = d(substring, str2, null);
                d4.f13122e = this.f13121d;
                this.f13121d = d4;
                return true;
            }
            this.f13119b = str2;
            return true;
        }
        l d7 = d(this.f13118a.substring(i9), this.f13119b, this.f13121d);
        this.f13118a = str.substring(0, i9);
        this.f13121d = d7;
        if (i9 < str.length()) {
            this.f13121d.f13122e = d(str.substring(i9), str2, null);
            this.f13119b = null;
            return true;
        }
        this.f13119b = str2;
        return true;
    }
}
