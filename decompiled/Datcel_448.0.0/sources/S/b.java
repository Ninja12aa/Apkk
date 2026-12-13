package S;

import D2.p;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.Locale;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final String f5858b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f5859c;

    /* renamed from: d, reason: collision with root package name */
    public static final b f5860d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f5861e;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5862a;

    static {
        p pVar = g.f5870c;
        f5858b = Character.toString((char) 8206);
        f5859c = Character.toString((char) 8207);
        f5860d = new b(false);
        f5861e = new b(true);
    }

    public b(boolean z8) {
        p pVar = g.f5868a;
        this.f5862a = z8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x006e, code lost:
    
        if (r1 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0071, code lost:
    
        if (r2 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0073, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0076, code lost:
    
        if (r0.f5856c <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x007c, code lost:
    
        switch(r0.a()) {
            case 14: goto L66;
            case 15: goto L66;
            case 16: goto L65;
            case 17: goto L65;
            case 18: goto L64;
            default: goto L70;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0080, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0083, code lost:
    
        if (r1 != r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0086, code lost:
    
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0089, code lost:
    
        if (r1 != r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x008c, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(CharSequence charSequence) {
        byte directionality;
        a aVar = new a(charSequence);
        aVar.f5856c = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = aVar.f5856c;
            if (i12 < aVar.f5855b && i9 == 0) {
                CharSequence charSequence2 = aVar.f5854a;
                char charAt = charSequence2.charAt(i12);
                aVar.f5857d = charAt;
                if (Character.isHighSurrogate(charAt)) {
                    int codePointAt = Character.codePointAt(charSequence2, aVar.f5856c);
                    aVar.f5856c = Character.charCount(codePointAt) + aVar.f5856c;
                    directionality = Character.getDirectionality(codePointAt);
                } else {
                    aVar.f5856c++;
                    char c3 = aVar.f5857d;
                    directionality = c3 < 1792 ? a.f5853e[c3] : Character.getDirectionality(c3);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i11 == 0) {
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i11++;
                                i10 = -1;
                                continue;
                            case 16:
                            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                i11++;
                                i10 = 1;
                                continue;
                            case 18:
                                i11--;
                                i10 = 0;
                                continue;
                        }
                    }
                } else if (i11 == 0) {
                }
                i9 = i11;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0034, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(CharSequence charSequence) {
        a aVar = new a(charSequence);
        aVar.f5856c = aVar.f5855b;
        int i9 = 0;
        while (true) {
            int i10 = i9;
            while (aVar.f5856c > 0) {
                byte a2 = aVar.a();
                if (a2 != 0) {
                    if (a2 == 1 || a2 == 2) {
                        if (i9 != 0) {
                            if (i10 == 0) {
                                break;
                            }
                        }
                    } else if (a2 != 9) {
                        switch (a2) {
                            case 14:
                            case 15:
                                if (i10 == i9) {
                                    return -1;
                                }
                                i9--;
                                break;
                            case 16:
                            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                if (i10 == i9) {
                                    break;
                                }
                                i9--;
                                break;
                            case 18:
                                i9++;
                                break;
                            default:
                                if (i10 != 0) {
                                    break;
                                } else {
                                    break;
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i9 == 0) {
                        return -1;
                    }
                    if (i10 == 0) {
                        break;
                    }
                }
            }
            return 0;
        }
    }

    public static b c() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? f5861e : f5860d;
    }

    public final SpannableStringBuilder d(CharSequence charSequence) {
        p pVar = g.f5870c;
        if (charSequence == null) {
            return null;
        }
        boolean g2 = pVar.g(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean g9 = (g2 ? g.f5869b : g.f5868a).g(charSequence.length(), charSequence);
        String str = StringUtils.EMPTY;
        String str2 = f5859c;
        String str3 = f5858b;
        boolean z8 = this.f5862a;
        spannableStringBuilder.append((CharSequence) ((z8 || !(g9 || a(charSequence) == 1)) ? (!z8 || (g9 && a(charSequence) != -1)) ? StringUtils.EMPTY : str2 : str3));
        if (g2 != z8) {
            spannableStringBuilder.append(g2 ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean g10 = (g2 ? g.f5869b : g.f5868a).g(charSequence.length(), charSequence);
        if (!z8 && (g10 || b(charSequence) == 1)) {
            str = str3;
        } else if (z8 && (!g10 || b(charSequence) == -1)) {
            str = str2;
        }
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }
}
