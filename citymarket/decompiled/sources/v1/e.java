package v1;

import com.google.android.gms.location.places.Place;
import com.google.maps.android.BuildConfig;
import java.io.EOFException;
import kb.f;
import kb.h;
import kb.i;
import org.apache.commons.lang.CharUtils;
import v1.c;

/* loaded from: classes.dex */
final class e extends c {

    /* renamed from: n, reason: collision with root package name */
    private static final i f34599n = i.d("'\\");

    /* renamed from: o, reason: collision with root package name */
    private static final i f34600o = i.d("\"\\");

    /* renamed from: p, reason: collision with root package name */
    private static final i f34601p = i.d("{}[]:, \n\t\r\f/\\;#=");

    /* renamed from: q, reason: collision with root package name */
    private static final i f34602q = i.d("\n\r");

    /* renamed from: r, reason: collision with root package name */
    private static final i f34603r = i.d("*/");

    /* renamed from: h, reason: collision with root package name */
    private final h f34604h;

    /* renamed from: i, reason: collision with root package name */
    private final f f34605i;

    /* renamed from: j, reason: collision with root package name */
    private int f34606j = 0;

    /* renamed from: k, reason: collision with root package name */
    private long f34607k;

    /* renamed from: l, reason: collision with root package name */
    private int f34608l;

    /* renamed from: m, reason: collision with root package name */
    private String f34609m;

    e(h hVar) {
        if (hVar == null) {
            throw new NullPointerException("source == null");
        }
        this.f34604h = hVar;
        this.f34605i = hVar.t();
        r(6);
    }

    private void G() {
        if (!this.f34584e) {
            throw F("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int J() {
        int i10;
        int[] iArr = this.f34581b;
        int i11 = this.f34580a;
        int i12 = iArr[i11 - 1];
        if (i12 == 1) {
            iArr[i11 - 1] = 2;
        } else {
            if (i12 != 2) {
                if (i12 == 3 || i12 == 5) {
                    iArr[i11 - 1] = 4;
                    if (i12 == 5) {
                        int O = O(true);
                        this.f34605i.readByte();
                        if (O != 44) {
                            if (O != 59) {
                                if (O != 125) {
                                    throw F("Unterminated object");
                                }
                                i10 = 2;
                            } else {
                                G();
                            }
                        }
                    }
                    int O2 = O(true);
                    if (O2 == 34) {
                        this.f34605i.readByte();
                        i10 = 13;
                    } else if (O2 == 39) {
                        this.f34605i.readByte();
                        G();
                        i10 = 12;
                    } else if (O2 != 125) {
                        G();
                        if (!N((char) O2)) {
                            throw F("Expected name");
                        }
                        i10 = 14;
                    } else {
                        if (i12 == 5) {
                            throw F("Expected name");
                        }
                        this.f34605i.readByte();
                        i10 = 2;
                    }
                } else if (i12 == 4) {
                    iArr[i11 - 1] = 5;
                    int O3 = O(true);
                    this.f34605i.readByte();
                    if (O3 != 58) {
                        if (O3 != 61) {
                            throw F("Expected ':'");
                        }
                        G();
                        if (this.f34604h.t0(1L) && this.f34605i.h(0L) == 62) {
                            this.f34605i.readByte();
                        }
                    }
                } else if (i12 == 6) {
                    iArr[i11 - 1] = 7;
                } else if (i12 == 7) {
                    if (O(false) == -1) {
                        i10 = 18;
                    }
                    G();
                } else if (i12 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                this.f34606j = i10;
                return i10;
            }
            int O4 = O(true);
            this.f34605i.readByte();
            if (O4 != 44) {
                if (O4 != 59) {
                    if (O4 != 93) {
                        throw F("Unterminated array");
                    }
                    this.f34606j = 4;
                    return 4;
                }
                G();
            }
        }
        int O5 = O(true);
        if (O5 != 34) {
            if (O5 == 39) {
                G();
                this.f34605i.readByte();
                this.f34606j = 8;
                return 8;
            }
            if (O5 != 44 && O5 != 59) {
                if (O5 == 91) {
                    this.f34605i.readByte();
                    this.f34606j = 3;
                    return 3;
                }
                if (O5 != 93) {
                    if (O5 == 123) {
                        this.f34605i.readByte();
                        this.f34606j = 1;
                        return 1;
                    }
                    int X = X();
                    if (X != 0) {
                        return X;
                    }
                    int Y = Y();
                    if (Y != 0) {
                        return Y;
                    }
                    if (!N(this.f34605i.h(0L))) {
                        throw F("Expected value");
                    }
                    G();
                    i10 = 10;
                } else if (i12 == 1) {
                    this.f34605i.readByte();
                    i10 = 4;
                }
            }
            if (i12 != 1 && i12 != 2) {
                throw F("Unexpected value");
            }
            G();
            this.f34606j = 7;
            return 7;
        }
        this.f34605i.readByte();
        i10 = 9;
        this.f34606j = i10;
        return i10;
    }

    private int M(String str, c.a aVar) {
        int length = aVar.f34586a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f34586a[i10])) {
                this.f34606j = 0;
                this.f34582c[this.f34580a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    private boolean N(int i10) {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case Place.TYPE_TAXI_STAND /* 91 */:
                        case Place.TYPE_TRAVEL_AGENCY /* 93 */:
                            return false;
                        case Place.TYPE_TRAIN_STATION /* 92 */:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        G();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
    
        r6.f34605i.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r2 != 47) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        if (r6.f34604h.t0(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        G();
        r3 = r6.f34605i.h(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (r3 == 42) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        r6.f34605i.readByte();
        r6.f34605i.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        if (d0() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0071, code lost:
    
        throw F("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
    
        r6.f34605i.readByte();
        r6.f34605i.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0056, code lost:
    
        l0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0039, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0074, code lost:
    
        if (r2 != 35) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0076, code lost:
    
        G();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007a, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int O(boolean z10) {
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (!this.f34604h.t0(i11)) {
                    if (z10) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                byte h10 = this.f34605i.h(i10);
                if (h10 != 10 && h10 != 32 && h10 != 13 && h10 != 9) {
                    break;
                }
                i10 = i11;
            }
        }
    }

    private String P(i iVar) {
        StringBuilder sb2 = null;
        while (true) {
            long H0 = this.f34604h.H0(iVar);
            if (H0 == -1) {
                throw F("Unterminated string");
            }
            if (this.f34605i.h(H0) != 92) {
                String G = this.f34605i.G(H0);
                if (sb2 == null) {
                    this.f34605i.readByte();
                    return G;
                }
                sb2.append(G);
                this.f34605i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f34605i.G(H0));
            this.f34605i.readByte();
            sb2.append(a0());
        }
    }

    private String V() {
        long H0 = this.f34604h.H0(f34601p);
        return H0 != -1 ? this.f34605i.G(H0) : this.f34605i.F();
    }

    private int X() {
        String str;
        String str2;
        int i10;
        byte h10 = this.f34605i.h(0L);
        if (h10 == 116 || h10 == 84) {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (h10 == 102 || h10 == 70) {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (h10 != 110 && h10 != 78) {
                return 0;
            }
            str = BuildConfig.TRAVIS;
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        int i11 = 1;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (!this.f34604h.t0(i12)) {
                return 0;
            }
            byte h11 = this.f34605i.h(i11);
            if (h11 != str.charAt(i11) && h11 != str2.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
        if (this.f34604h.t0(length + 1) && N(this.f34605i.h(length))) {
            return 0;
        }
        this.f34605i.skip(length);
        this.f34606j = i10;
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0081, code lost:
    
        if (N(r11) != false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0083, code lost:
    
        if (r6 != 2) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0085, code lost:
    
        if (r7 == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x008b, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        if (r10 == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0091, code lost:
    
        if (r8 != 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0093, code lost:
    
        if (r10 != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0095, code lost:
    
        if (r10 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0098, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0099, code lost:
    
        r16.f34607k = r8;
        r16.f34605i.skip(r5);
        r1 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a3, code lost:
    
        r16.f34606j = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a5, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00a6, code lost:
    
        if (r6 == 2) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00a9, code lost:
    
        if (r6 == 4) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ac, code lost:
    
        if (r6 != 7) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00af, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b0, code lost:
    
        r16.f34608l = r5;
        r1 = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00b5, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int Y() {
        boolean z10 = true;
        long j10 = 0;
        int i10 = 0;
        char c10 = 0;
        boolean z11 = true;
        boolean z12 = false;
        while (true) {
            int i11 = i10 + 1;
            if (!this.f34604h.t0(i11)) {
                break;
            }
            byte h10 = this.f34605i.h(i10);
            if (h10 != 43) {
                if (h10 == 69 || h10 == 101) {
                    if (c10 != 2 && c10 != 4) {
                        return 0;
                    }
                    c10 = 5;
                } else if (h10 != 45) {
                    if (h10 != 46) {
                        if (h10 < 48 || h10 > 57) {
                            break;
                        }
                        if (c10 == z10 || c10 == 0) {
                            j10 = -(h10 - 48);
                            c10 = 2;
                        } else if (c10 == 2) {
                            if (j10 == 0) {
                                return 0;
                            }
                            long j11 = (10 * j10) - (h10 - 48);
                            z11 &= j10 > -922337203685477580L || (j10 == -922337203685477580L && j11 < j10);
                            j10 = j11;
                        } else if (c10 == 3) {
                            c10 = 4;
                        } else if (c10 == 5 || c10 == 6) {
                            c10 = 7;
                        }
                    } else {
                        if (c10 != 2) {
                            return 0;
                        }
                        c10 = 3;
                    }
                } else if (c10 == 0) {
                    c10 = 1;
                    z12 = true;
                } else if (c10 != 5) {
                    return 0;
                }
                i10 = i11;
                z10 = true;
            } else if (c10 != 5) {
                return 0;
            }
            c10 = 6;
            i10 = i11;
            z10 = true;
        }
    }

    private char a0() {
        int i10;
        if (!this.f34604h.t0(1L)) {
            throw F("Unterminated escape sequence");
        }
        byte readByte = this.f34605i.readByte();
        if (readByte == 10 || readByte == 34 || readByte == 39 || readByte == 47 || readByte == 92) {
            return (char) readByte;
        }
        if (readByte == 98) {
            return '\b';
        }
        if (readByte == 102) {
            return '\f';
        }
        if (readByte == 110) {
            return '\n';
        }
        if (readByte == 114) {
            return CharUtils.CR;
        }
        if (readByte == 116) {
            return '\t';
        }
        if (readByte != 117) {
            if (this.f34584e) {
                return (char) readByte;
            }
            throw F("Invalid escape sequence: \\" + ((char) readByte));
        }
        if (!this.f34604h.t0(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte h10 = this.f34605i.h(i11);
            char c11 = (char) (c10 << 4);
            if (h10 >= 48 && h10 <= 57) {
                i10 = h10 - 48;
            } else if (h10 >= 97 && h10 <= 102) {
                i10 = h10 - 87;
            } else {
                if (h10 < 65 || h10 > 70) {
                    throw F("\\u" + this.f34605i.G(4L));
                }
                i10 = h10 - 55;
            }
            c10 = (char) (c11 + i10);
        }
        this.f34605i.skip(4L);
        return c10;
    }

    private void b0(i iVar) {
        while (true) {
            long H0 = this.f34604h.H0(iVar);
            if (H0 == -1) {
                throw F("Unterminated string");
            }
            if (this.f34605i.h(H0) != 92) {
                this.f34605i.skip(H0 + 1);
                return;
            } else {
                this.f34605i.skip(H0 + 1);
                a0();
            }
        }
    }

    private boolean d0() {
        long J0 = this.f34604h.J0(f34603r);
        boolean z10 = J0 != -1;
        f fVar = this.f34605i;
        fVar.skip(z10 ? J0 + r1.t() : fVar.N());
        return z10;
    }

    private void l0() {
        long H0 = this.f34604h.H0(f34602q);
        f fVar = this.f34605i;
        fVar.skip(H0 != -1 ? H0 + 1 : fVar.N());
    }

    private void r0() {
        long H0 = this.f34604h.H0(f34601p);
        f fVar = this.f34605i;
        if (H0 == -1) {
            H0 = fVar.N();
        }
        fVar.skip(H0);
    }

    @Override // v1.c
    public void b() {
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        if (i10 == 3) {
            r(1);
            this.f34583d[this.f34580a - 1] = 0;
            this.f34606j = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + p() + " at path " + getPath());
        }
    }

    @Override // v1.c
    public void c() {
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        if (i10 == 1) {
            r(3);
            this.f34606j = 0;
            return;
        }
        throw new a("Expected BEGIN_OBJECT but was " + p() + " at path " + getPath());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34606j = 0;
        this.f34581b[0] = 8;
        this.f34580a = 1;
        this.f34605i.a();
        this.f34604h.close();
    }

    @Override // v1.c
    public void d() {
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        if (i10 != 4) {
            throw new a("Expected END_ARRAY but was " + p() + " at path " + getPath());
        }
        int i11 = this.f34580a;
        this.f34580a = i11 - 1;
        int[] iArr = this.f34583d;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f34606j = 0;
    }

    @Override // v1.c
    public void e() {
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        if (i10 != 2) {
            throw new a("Expected END_OBJECT but was " + p() + " at path " + getPath());
        }
        int i11 = this.f34580a;
        int i12 = i11 - 1;
        this.f34580a = i12;
        this.f34582c[i12] = null;
        int[] iArr = this.f34583d;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f34606j = 0;
    }

    @Override // v1.c
    public boolean f() {
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        return (i10 == 2 || i10 == 4 || i10 == 18) ? false : true;
    }

    @Override // v1.c
    public boolean g() {
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        if (i10 == 5) {
            this.f34606j = 0;
            int[] iArr = this.f34583d;
            int i11 = this.f34580a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (i10 == 6) {
            this.f34606j = 0;
            int[] iArr2 = this.f34583d;
            int i12 = this.f34580a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + p() + " at path " + getPath());
    }

    @Override // v1.c
    public double h() {
        String V;
        i iVar;
        double parseDouble;
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        if (i10 == 16) {
            this.f34606j = 0;
            int[] iArr = this.f34583d;
            int i11 = this.f34580a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f34607k;
        }
        try {
            if (i10 == 17) {
                V = this.f34605i.G(this.f34608l);
            } else {
                if (i10 == 9) {
                    iVar = f34600o;
                } else if (i10 == 8) {
                    iVar = f34599n;
                } else {
                    if (i10 != 10) {
                        if (i10 != 11) {
                            throw new a("Expected a double but was " + p() + " at path " + getPath());
                        }
                        this.f34606j = 11;
                        parseDouble = Double.parseDouble(this.f34609m);
                        if (this.f34584e && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
                            throw new b("JSON forbids NaN and infinities: " + parseDouble + " at path " + getPath());
                        }
                        this.f34609m = null;
                        this.f34606j = 0;
                        int[] iArr2 = this.f34583d;
                        int i12 = this.f34580a - 1;
                        iArr2[i12] = iArr2[i12] + 1;
                        return parseDouble;
                    }
                    V = V();
                }
                V = P(iVar);
            }
            parseDouble = Double.parseDouble(this.f34609m);
            if (this.f34584e) {
            }
            this.f34609m = null;
            this.f34606j = 0;
            int[] iArr22 = this.f34583d;
            int i122 = this.f34580a - 1;
            iArr22[i122] = iArr22[i122] + 1;
            return parseDouble;
        } catch (NumberFormatException unused) {
            throw new a("Expected a double but was " + this.f34609m + " at path " + getPath());
        }
        this.f34609m = V;
        this.f34606j = 11;
    }

    @Override // v1.c
    public int i() {
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        if (i10 == 16) {
            long j10 = this.f34607k;
            int i11 = (int) j10;
            if (j10 == i11) {
                this.f34606j = 0;
                int[] iArr = this.f34583d;
                int i12 = this.f34580a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new a("Expected an int but was " + this.f34607k + " at path " + getPath());
        }
        if (i10 == 17) {
            this.f34609m = this.f34605i.G(this.f34608l);
        } else if (i10 == 9 || i10 == 8) {
            String P = P(i10 == 9 ? f34600o : f34599n);
            this.f34609m = P;
            try {
                int parseInt = Integer.parseInt(P);
                this.f34606j = 0;
                int[] iArr2 = this.f34583d;
                int i13 = this.f34580a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else if (i10 != 11) {
            throw new a("Expected an int but was " + p() + " at path " + getPath());
        }
        this.f34606j = 11;
        try {
            double parseDouble = Double.parseDouble(this.f34609m);
            int i14 = (int) parseDouble;
            if (i14 == parseDouble) {
                this.f34609m = null;
                this.f34606j = 0;
                int[] iArr3 = this.f34583d;
                int i15 = this.f34580a - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new a("Expected an int but was " + this.f34609m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new a("Expected an int but was " + this.f34609m + " at path " + getPath());
        }
    }

    @Override // v1.c
    public String j() {
        String str;
        i iVar;
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        if (i10 == 14) {
            str = V();
        } else {
            if (i10 == 13) {
                iVar = f34600o;
            } else if (i10 == 12) {
                iVar = f34599n;
            } else {
                if (i10 != 15) {
                    throw new a("Expected a name but was " + p() + " at path " + getPath());
                }
                str = this.f34609m;
            }
            str = P(iVar);
        }
        this.f34606j = 0;
        this.f34582c[this.f34580a - 1] = str;
        return str;
    }

    @Override // v1.c
    public String k() {
        String G;
        i iVar;
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        if (i10 == 10) {
            G = V();
        } else {
            if (i10 == 9) {
                iVar = f34600o;
            } else if (i10 == 8) {
                iVar = f34599n;
            } else if (i10 == 11) {
                G = this.f34609m;
                this.f34609m = null;
            } else if (i10 == 16) {
                G = Long.toString(this.f34607k);
            } else {
                if (i10 != 17) {
                    throw new a("Expected a string but was " + p() + " at path " + getPath());
                }
                G = this.f34605i.G(this.f34608l);
            }
            G = P(iVar);
        }
        this.f34606j = 0;
        int[] iArr = this.f34583d;
        int i11 = this.f34580a - 1;
        iArr[i11] = iArr[i11] + 1;
        return G;
    }

    @Override // v1.c
    public c.b p() {
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        switch (i10) {
            case 1:
                return c.b.BEGIN_OBJECT;
            case 2:
                return c.b.END_OBJECT;
            case 3:
                return c.b.BEGIN_ARRAY;
            case 4:
                return c.b.END_ARRAY;
            case 5:
            case 6:
                return c.b.BOOLEAN;
            case 7:
                return c.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return c.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return c.b.NAME;
            case 16:
            case 17:
                return c.b.NUMBER;
            case 18:
                return c.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public String toString() {
        return "JsonReader(" + this.f34604h + ")";
    }

    @Override // v1.c
    public int u(c.a aVar) {
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        if (i10 < 12 || i10 > 15) {
            return -1;
        }
        if (i10 == 15) {
            return M(this.f34609m, aVar);
        }
        int o10 = this.f34604h.o(aVar.f34587b);
        if (o10 != -1) {
            this.f34606j = 0;
            this.f34582c[this.f34580a - 1] = aVar.f34586a[o10];
            return o10;
        }
        String str = this.f34582c[this.f34580a - 1];
        String j10 = j();
        int M = M(j10, aVar);
        if (M == -1) {
            this.f34606j = 15;
            this.f34609m = j10;
            this.f34582c[this.f34580a - 1] = str;
        }
        return M;
    }

    @Override // v1.c
    public void v() {
        i iVar;
        if (this.f34585f) {
            throw new a("Cannot skip unexpected " + p() + " at " + getPath());
        }
        int i10 = this.f34606j;
        if (i10 == 0) {
            i10 = J();
        }
        if (i10 == 14) {
            r0();
        } else {
            if (i10 == 13) {
                iVar = f34600o;
            } else if (i10 == 12) {
                iVar = f34599n;
            } else if (i10 != 15) {
                throw new a("Expected a name but was " + p() + " at path " + getPath());
            }
            b0(iVar);
        }
        this.f34606j = 0;
        this.f34582c[this.f34580a - 1] = BuildConfig.TRAVIS;
    }

    @Override // v1.c
    public void w() {
        i iVar;
        if (this.f34585f) {
            throw new a("Cannot skip unexpected " + p() + " at " + getPath());
        }
        int i10 = 0;
        do {
            int i11 = this.f34606j;
            if (i11 == 0) {
                i11 = J();
            }
            if (i11 == 3) {
                r(1);
            } else if (i11 == 1) {
                r(3);
            } else {
                if (i11 == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new a("Expected a value but was " + p() + " at path " + getPath());
                    }
                } else if (i11 == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new a("Expected a value but was " + p() + " at path " + getPath());
                    }
                } else {
                    if (i11 == 14 || i11 == 10) {
                        r0();
                    } else {
                        if (i11 == 9 || i11 == 13) {
                            iVar = f34600o;
                        } else if (i11 == 8 || i11 == 12) {
                            iVar = f34599n;
                        } else if (i11 == 17) {
                            this.f34605i.skip(this.f34608l);
                        } else if (i11 == 18) {
                            throw new a("Expected a value but was " + p() + " at path " + getPath());
                        }
                        b0(iVar);
                    }
                    this.f34606j = 0;
                }
                this.f34580a--;
                this.f34606j = 0;
            }
            i10++;
            this.f34606j = 0;
        } while (i10 != 0);
        int[] iArr = this.f34583d;
        int i12 = this.f34580a;
        int i13 = i12 - 1;
        iArr[i13] = iArr[i13] + 1;
        this.f34582c[i12 - 1] = BuildConfig.TRAVIS;
    }
}
