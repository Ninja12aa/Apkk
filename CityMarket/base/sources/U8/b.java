package U8;

import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char[] f8340g;

    public b(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f8334a = name;
        this.f8335b = name.length();
    }

    public final int a(int i10) {
        int i11;
        int i12;
        int i13 = i10 + 1;
        int i14 = this.f8335b;
        String str = this.f8334a;
        if (i13 >= i14) {
            throw new IllegalStateException("Malformed DN: " + str);
        }
        char[] cArr = this.f8340g;
        char c10 = cArr[i10];
        if (c10 >= '0' && c10 <= '9') {
            i11 = c10 - '0';
        } else if (c10 >= 'a' && c10 <= 'f') {
            i11 = c10 - 'W';
        } else {
            if (c10 < 'A' || c10 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i11 = c10 - '7';
        }
        char c11 = cArr[i13];
        if (c11 >= '0' && c11 <= '9') {
            i12 = c11 - '0';
        } else if (c11 >= 'a' && c11 <= 'f') {
            i12 = c11 - 'W';
        } else {
            if (c11 < 'A' || c11 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i12 = c11 - '7';
        }
        return (i11 << 4) + i12;
    }

    public final char b() {
        int i10;
        int i11 = this.f8336c + 1;
        this.f8336c = i11;
        int i12 = this.f8335b;
        if (i11 == i12) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f8334a);
        }
        char c10 = this.f8340g[i11];
        if (c10 != ' ' && c10 != '%' && c10 != '\\' && c10 != '_' && c10 != '\"' && c10 != '#') {
            switch (c10) {
                default:
                    switch (c10) {
                        case ';':
                        case AbstractActivityC2525f2.f24701q /* 60 */:
                        case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                        case '>':
                            break;
                        default:
                            int iA = a(i11);
                            this.f8336c++;
                            if (iA >= 128) {
                                if (iA >= 192 && iA <= 247) {
                                    if (iA <= 223) {
                                        iA &= 31;
                                        i10 = 1;
                                    } else if (iA <= 239) {
                                        iA &= 15;
                                        i10 = 2;
                                    } else {
                                        iA &= 7;
                                        i10 = 3;
                                    }
                                    for (int i13 = 0; i13 < i10; i13++) {
                                        int i14 = this.f8336c;
                                        int i15 = i14 + 1;
                                        this.f8336c = i15;
                                        if (i15 != i12 && this.f8340g[i15] == '\\') {
                                            int i16 = i14 + 2;
                                            this.f8336c = i16;
                                            int iA2 = a(i16);
                                            this.f8336c++;
                                            if ((iA2 & 192) == 128) {
                                                iA = (iA << 6) + (iA2 & 63);
                                            }
                                        }
                                    }
                                }
                                return '?';
                            }
                            return (char) iA;
                    }
                case '*':
                case '+':
                case ',':
                    return c10;
            }
        }
        return c10;
    }

    public final String c() {
        int i10;
        int i11;
        int i12;
        char c10;
        char c11;
        char c12;
        int i13;
        char c13;
        char c14;
        while (true) {
            i10 = this.f8336c;
            i11 = this.f8335b;
            if (i10 >= i11 || this.f8340g[i10] != ' ') {
                break;
            }
            this.f8336c = i10 + 1;
        }
        if (i10 == i11) {
            return null;
        }
        this.f8337d = i10;
        this.f8336c = i10 + 1;
        while (true) {
            i12 = this.f8336c;
            if (i12 >= i11 || (c14 = this.f8340g[i12]) == '=' || c14 == ' ') {
                break;
            }
            this.f8336c = i12 + 1;
        }
        String str = this.f8334a;
        if (i12 >= i11) {
            throw new IllegalStateException("Unexpected end of DN: " + str);
        }
        this.f8338e = i12;
        if (this.f8340g[i12] == ' ') {
            while (true) {
                i13 = this.f8336c;
                if (i13 >= i11 || (c13 = this.f8340g[i13]) == '=' || c13 != ' ') {
                    break;
                }
                this.f8336c = i13 + 1;
            }
            if (this.f8340g[i13] != '=' || i13 == i11) {
                throw new IllegalStateException("Unexpected end of DN: " + str);
            }
        }
        this.f8336c++;
        while (true) {
            int i14 = this.f8336c;
            if (i14 >= i11 || this.f8340g[i14] != ' ') {
                break;
            }
            this.f8336c = i14 + 1;
        }
        int i15 = this.f8338e;
        int i16 = this.f8337d;
        if (i15 - i16 > 4) {
            char[] cArr = this.f8340g;
            if (cArr[i16 + 3] == '.' && (((c10 = cArr[i16]) == 'O' || c10 == 'o') && (((c11 = cArr[i16 + 1]) == 'I' || c11 == 'i') && ((c12 = cArr[i16 + 2]) == 'D' || c12 == 'd')))) {
                this.f8337d = i16 + 4;
            }
        }
        char[] cArr2 = this.f8340g;
        int i17 = this.f8337d;
        return new String(cArr2, i17, i15 - i17);
    }
}
