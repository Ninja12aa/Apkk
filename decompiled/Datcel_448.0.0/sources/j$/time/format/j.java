package j$.time.format;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;

/* loaded from: classes2.dex */
final class j implements f {

    /* renamed from: d, reason: collision with root package name */
    static final String[] f13112d = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS", "+HHmmss", "+HH:mm:ss", "+H", "+Hmm", "+H:mm", "+HMM", "+H:MM", "+HMMss", "+H:MM:ss", "+HMMSS", "+H:MM:SS", "+Hmmss", "+H:mm:ss"};

    /* renamed from: e, reason: collision with root package name */
    static final j f13113e = new j("+HH:MM:ss", "Z");

    /* renamed from: f, reason: collision with root package name */
    static final j f13114f = new j("+HH:MM:ss", "0");

    /* renamed from: a, reason: collision with root package name */
    private final String f13115a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13116b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13117c;

    j(String str, String str2) {
        int i9 = 0;
        while (true) {
            String[] strArr = f13112d;
            if (i9 < 22) {
                if (strArr[i9].equals(str)) {
                    this.f13116b = i9;
                    this.f13117c = i9 % 11;
                    this.f13115a = str2;
                    return;
                }
                i9++;
            } else {
                throw new IllegalArgumentException("Invalid zone offset pattern: ".concat(str));
            }
        }
    }

    @Override // j$.time.format.f
    public final boolean q(t tVar, StringBuilder sb) {
        Long e9 = tVar.e(j$.time.temporal.a.OFFSET_SECONDS);
        boolean z8 = false;
        if (e9 == null) {
            return false;
        }
        int intExact = Math.toIntExact(e9.longValue());
        String str = this.f13115a;
        if (intExact == 0) {
            sb.append(str);
            return true;
        }
        int abs = Math.abs((intExact / 3600) % 100);
        int abs2 = Math.abs((intExact / 60) % 60);
        int abs3 = Math.abs(intExact % 60);
        int length = sb.length();
        sb.append(intExact < 0 ? "-" : "+");
        if (this.f13116b < 11 || abs >= 10) {
            a(false, abs, sb);
        } else {
            sb.append((char) (abs + 48));
        }
        int i9 = this.f13117c;
        if ((i9 >= 3 && i9 <= 8) || ((i9 >= 9 && abs3 > 0) || (i9 >= 1 && abs2 > 0))) {
            a(i9 > 0 && i9 % 2 == 0, abs2, sb);
            abs += abs2;
            if (i9 == 7 || i9 == 8 || (i9 >= 5 && abs3 > 0)) {
                if (i9 > 0 && i9 % 2 == 0) {
                    z8 = true;
                }
                a(z8, abs3, sb);
                abs += abs3;
            }
        }
        if (abs == 0) {
            sb.setLength(length);
            sb.append(str);
        }
        return true;
    }

    private static void a(boolean z8, int i9, StringBuilder sb) {
        sb.append(z8 ? TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER : StringUtils.EMPTY);
        sb.append((char) ((i9 / 10) + 48));
        sb.append((char) ((i9 % 10) + 48));
    }

    @Override // j$.time.format.f
    public final int s(q qVar, CharSequence charSequence, int i9) {
        CharSequence charSequence2;
        int i10;
        int i11;
        int i12;
        int i13;
        int length = charSequence.length();
        int length2 = this.f13115a.length();
        if (length2 == 0) {
            if (i9 == length) {
                return qVar.n(j$.time.temporal.a.OFFSET_SECONDS, 0L, i9, i9);
            }
            charSequence2 = charSequence;
        } else {
            if (i9 == length) {
                return ~i9;
            }
            charSequence2 = charSequence;
            if (qVar.r(charSequence2, i9, this.f13115a, 0, length2)) {
                return qVar.n(j$.time.temporal.a.OFFSET_SECONDS, 0L, i9, i9 + length2);
            }
        }
        char charAt = charSequence.charAt(i9);
        if (charAt == '+' || charAt == '-') {
            int i14 = charAt == '-' ? -1 : 1;
            int i15 = this.f13117c;
            boolean z8 = i15 > 0 && i15 % 2 == 0;
            int i16 = this.f13116b;
            boolean z9 = i16 < 11;
            int[] iArr = new int[4];
            iArr[0] = i9 + 1;
            if (!qVar.k()) {
                if (z9) {
                    if (z8 || (i16 == 0 && length > (i13 = i9 + 3) && charSequence2.charAt(i13) == ':')) {
                        i16 = 10;
                        z8 = true;
                    } else {
                        i16 = 9;
                    }
                } else if (z8 || (i16 == 11 && length > (i12 = i9 + 3) && (charSequence2.charAt(i9 + 2) == ':' || charSequence2.charAt(i12) == ':'))) {
                    i16 = 21;
                    z8 = true;
                } else {
                    i16 = 20;
                }
            }
            switch (i16) {
                case 0:
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    c(charSequence2, z9, iArr);
                    break;
                case 1:
                case 2:
                case 13:
                    c(charSequence2, z9, iArr);
                    d(charSequence2, z8, false, iArr);
                    break;
                case 3:
                case 4:
                case 15:
                    c(charSequence2, z9, iArr);
                    d(charSequence2, z8, true, iArr);
                    break;
                case 5:
                case 6:
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    c(charSequence2, z9, iArr);
                    d(charSequence2, z8, true, iArr);
                    b(charSequence2, z8, 3, iArr);
                    break;
                case 7:
                case 8:
                case 19:
                    c(charSequence2, z9, iArr);
                    d(charSequence2, z8, true, iArr);
                    if (!b(charSequence2, z8, 3, iArr)) {
                        iArr[0] = ~iArr[0];
                        break;
                    }
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                case 10:
                case 21:
                    c(charSequence2, z9, iArr);
                    if (b(charSequence2, z8, 2, iArr)) {
                        b(charSequence2, z8, 3, iArr);
                        break;
                    }
                    break;
                case 12:
                    e(charSequence2, 1, 4, iArr);
                    break;
                case 14:
                    e(charSequence2, 3, 4, iArr);
                    break;
                case 16:
                    e(charSequence2, 3, 6, iArr);
                    break;
                case 18:
                    e(charSequence2, 5, 6, iArr);
                    break;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    e(charSequence2, 1, 6, iArr);
                    break;
            }
            int i17 = iArr[0];
            if (i17 > 0) {
                int i18 = iArr[1];
                if (i18 > 23 || (i10 = iArr[2]) > 59 || (i11 = iArr[3]) > 59) {
                    throw new j$.time.c("Value out of range: Hour[0-23], Minute[0-59], Second[0-59]");
                }
                return qVar.n(j$.time.temporal.a.OFFSET_SECONDS, ((i10 * 60) + (i18 * 3600) + i11) * i14, i9, i17);
            }
        }
        return length2 == 0 ? qVar.n(j$.time.temporal.a.OFFSET_SECONDS, 0L, i9, i9) : ~i9;
    }

    private static void c(CharSequence charSequence, boolean z8, int[] iArr) {
        if (z8) {
            if (b(charSequence, false, 1, iArr)) {
                return;
            }
            iArr[0] = ~iArr[0];
            return;
        }
        e(charSequence, 1, 2, iArr);
    }

    private static void d(CharSequence charSequence, boolean z8, boolean z9, int[] iArr) {
        if (b(charSequence, z8, 2, iArr) || !z9) {
            return;
        }
        iArr[0] = ~iArr[0];
    }

    private static boolean b(CharSequence charSequence, boolean z8, int i9, int[] iArr) {
        int i10 = iArr[0];
        if (i10 < 0) {
            return true;
        }
        if (z8 && i9 != 1) {
            int i11 = i10 + 1;
            if (i11 <= charSequence.length() && charSequence.charAt(i10) == ':') {
                i10 = i11;
            }
            return false;
        }
        int i12 = i10 + 2;
        if (i12 <= charSequence.length()) {
            int i13 = i10 + 1;
            char charAt = charSequence.charAt(i10);
            char charAt2 = charSequence.charAt(i13);
            if (charAt >= '0' && charAt <= '9' && charAt2 >= '0' && charAt2 <= '9') {
                int i14 = (charAt2 - '0') + ((charAt - '0') * 10);
                if (i14 >= 0 && i14 <= 59) {
                    iArr[i9] = i14;
                    iArr[0] = i12;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r12[0] = ~r12[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void e(CharSequence charSequence, int i9, int i10, int[] iArr) {
        int i11;
        char charAt;
        int i12 = iArr[0];
        char[] cArr = new char[i10];
        int i13 = 0;
        int i14 = 0;
        while (i13 < i10 && (i11 = i12 + 1) <= charSequence.length() && (charAt = charSequence.charAt(i12)) >= '0' && charAt <= '9') {
            cArr[i13] = charAt;
            i14++;
            i13++;
            i12 = i11;
        }
        switch (i14) {
            case 1:
                iArr[1] = cArr[0] - '0';
                break;
            case 2:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                break;
            case 3:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                break;
            case 4:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                break;
            case 5:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                iArr[3] = (cArr[4] - '0') + ((cArr[3] - '0') * 10);
                break;
            case 6:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                iArr[3] = (cArr[5] - '0') + ((cArr[4] - '0') * 10);
                break;
        }
        iArr[0] = i12;
    }

    public final String toString() {
        String replace = this.f13115a.replace("'", "''");
        return "Offset(" + f13112d[this.f13116b] + ",'" + replace + "')";
    }
}
