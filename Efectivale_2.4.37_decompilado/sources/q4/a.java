package q4;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import k4.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    private final Reader f14408b;

    /* renamed from: l, reason: collision with root package name */
    private long f14416l;

    /* renamed from: m, reason: collision with root package name */
    private int f14417m;

    /* renamed from: n, reason: collision with root package name */
    private String f14418n;

    /* renamed from: o, reason: collision with root package name */
    private int[] f14419o;

    /* renamed from: q, reason: collision with root package name */
    private String[] f14421q;

    /* renamed from: r, reason: collision with root package name */
    private int[] f14422r;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14409e = false;

    /* renamed from: f, reason: collision with root package name */
    private final char[] f14410f = new char[1024];

    /* renamed from: g, reason: collision with root package name */
    private int f14411g = 0;

    /* renamed from: h, reason: collision with root package name */
    private int f14412h = 0;

    /* renamed from: i, reason: collision with root package name */
    private int f14413i = 0;

    /* renamed from: j, reason: collision with root package name */
    private int f14414j = 0;

    /* renamed from: k, reason: collision with root package name */
    int f14415k = 0;

    /* renamed from: p, reason: collision with root package name */
    private int f14420p = 1;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: q4.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0165a extends f {
        C0165a() {
        }

        @Override // k4.f
        public void a(a aVar) {
            int i6 = aVar.f14415k;
            if (i6 == 0) {
                i6 = aVar.y();
            }
            if (i6 == 13) {
                aVar.f14415k = 9;
                return;
            }
            if (i6 == 12) {
                aVar.f14415k = 8;
                return;
            }
            if (i6 == 14) {
                aVar.f14415k = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + aVar.B0() + aVar.d0());
        }
    }

    static {
        f.f13267a = new C0165a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f14419o = iArr;
        iArr[0] = 6;
        this.f14421q = new String[32];
        this.f14422r = new int[32];
        if (reader != null) {
            this.f14408b = reader;
            return;
        }
        throw new NullPointerException("in == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        j();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String A0() {
        String sb;
        StringBuilder sb2 = null;
        int i6 = 0;
        do {
            int i7 = 0;
            while (true) {
                int i8 = this.f14411g;
                if (i8 + i7 < this.f14412h) {
                    char c7 = this.f14410f[i8 + i7];
                    if (c7 != '\t' && c7 != '\n' && c7 != '\f' && c7 != '\r' && c7 != ' ') {
                        if (c7 != '#') {
                            if (c7 != ',') {
                                if (c7 != '/' && c7 != '=') {
                                    if (c7 != '{' && c7 != '}' && c7 != ':') {
                                        if (c7 != ';') {
                                            switch (c7) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i7++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i7 < this.f14410f.length) {
                    if (S(i7 + 1)) {
                    }
                } else {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i7, 16));
                    }
                    sb2.append(this.f14410f, this.f14411g, i7);
                    this.f14411g += i7;
                }
            }
            i6 = i7;
            if (sb2 != null) {
                sb = new String(this.f14410f, this.f14411g, i6);
            } else {
                sb2.append(this.f14410f, this.f14411g, i6);
                sb = sb2.toString();
            }
            this.f14411g += i6;
            return sb;
        } while (S(1));
        if (sb2 != null) {
        }
        this.f14411g += i6;
        return sb;
    }

    private int C0() {
        String str;
        String str2;
        int i6;
        char c7 = this.f14410f[this.f14411g];
        if (c7 != 't' && c7 != 'T') {
            if (c7 != 'f' && c7 != 'F') {
                if (c7 != 'n' && c7 != 'N') {
                    return 0;
                }
                str = "null";
                str2 = "NULL";
                i6 = 7;
            } else {
                str = "false";
                str2 = "FALSE";
                i6 = 6;
            }
        } else {
            str = "true";
            str2 = "TRUE";
            i6 = 5;
        }
        int length = str.length();
        for (int i7 = 1; i7 < length; i7++) {
            if (this.f14411g + i7 >= this.f14412h && !S(i7 + 1)) {
                return 0;
            }
            char c8 = this.f14410f[this.f14411g + i7];
            if (c8 != str.charAt(i7) && c8 != str2.charAt(i7)) {
                return 0;
            }
        }
        if ((this.f14411g + length < this.f14412h || S(length + 1)) && b0(this.f14410f[this.f14411g + length])) {
            return 0;
        }
        this.f14411g += length;
        this.f14415k = i6;
        return i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0095, code lost:
    
        if (r9 != 2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0097, code lost:
    
        if (r10 == 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x009d, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x009f, code lost:
    
        if (r13 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a3, code lost:
    
        if (r11 != 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a5, code lost:
    
        if (r13 != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a7, code lost:
    
        if (r13 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00aa, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ab, code lost:
    
        r19.f14416l = r11;
        r19.f14411g += r8;
        r19.f14415k = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b6, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b7, code lost:
    
        if (r9 == 2) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ba, code lost:
    
        if (r9 == 4) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bd, code lost:
    
        if (r9 != 7) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c0, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c1, code lost:
    
        r19.f14417m = r8;
        r19.f14415k = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c7, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0093, code lost:
    
        if (b0(r14) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00c8, code lost:
    
        return r18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int D0() {
        int i6;
        int i7;
        char[] cArr = this.f14410f;
        int i8 = this.f14411g;
        int i9 = this.f14412h;
        int i10 = 0;
        int i11 = 0;
        char c7 = 0;
        boolean z6 = false;
        int i12 = 1;
        long j6 = 0;
        while (true) {
            char c8 = 2;
            if (i8 + i11 == i9) {
                if (i11 == cArr.length) {
                    return i10;
                }
                if (!S(i11 + 1)) {
                    i6 = i10;
                    break;
                }
                i8 = this.f14411g;
                i9 = this.f14412h;
            }
            char c9 = cArr[i8 + i11];
            i6 = i10;
            if (c9 != '+') {
                if (c9 != 'E' && c9 != 'e') {
                    if (c9 != '-') {
                        if (c9 != '.') {
                            if (c9 < '0' || c9 > '9') {
                                break;
                            }
                            if (c7 != 1 && c7 != 0) {
                                if (c7 == 2) {
                                    if (j6 == 0) {
                                        return i6;
                                    }
                                    long j7 = (10 * j6) - (c9 - '0');
                                    if (j6 <= -922337203685477580L && (j6 != -922337203685477580L || j7 >= j6)) {
                                        i7 = i6;
                                    } else {
                                        i7 = 1;
                                    }
                                    i12 &= i7;
                                    j6 = j7;
                                } else if (c7 == 3) {
                                    c7 = 4;
                                } else if (c7 == 5 || c7 == 6) {
                                    c7 = 7;
                                }
                            } else {
                                j6 = -(c9 - '0');
                            }
                        } else if (c7 == 2) {
                            c7 = 3;
                        } else {
                            return i6;
                        }
                    } else {
                        c8 = 6;
                        if (c7 == 0) {
                            c7 = 1;
                            z6 = true;
                        } else if (c7 != 5) {
                            return i6;
                        }
                    }
                } else {
                    if (c7 != 2 && c7 != 4) {
                        return i6;
                    }
                    c7 = 5;
                }
                i11++;
                i10 = i6;
            } else {
                c8 = 6;
                if (c7 != 5) {
                    return i6;
                }
            }
            c7 = c8;
            i11++;
            i10 = i6;
        }
    }

    private void E0(int i6) {
        int i7 = this.f14420p;
        int[] iArr = this.f14419o;
        if (i7 == iArr.length) {
            int i8 = i7 * 2;
            this.f14419o = Arrays.copyOf(iArr, i8);
            this.f14422r = Arrays.copyOf(this.f14422r, i8);
            this.f14421q = (String[]) Arrays.copyOf(this.f14421q, i8);
        }
        int[] iArr2 = this.f14419o;
        int i9 = this.f14420p;
        this.f14420p = i9 + 1;
        iArr2[i9] = i6;
    }

    private char F0() {
        int i6;
        if (this.f14411g == this.f14412h && !S(1)) {
            throw M0("Unterminated escape sequence");
        }
        char[] cArr = this.f14410f;
        int i7 = this.f14411g;
        int i8 = i7 + 1;
        this.f14411g = i8;
        char c7 = cArr[i7];
        if (c7 != '\n') {
            if (c7 != '\"' && c7 != '\'' && c7 != '/' && c7 != '\\') {
                if (c7 != 'b') {
                    if (c7 != 'f') {
                        if (c7 == 'n') {
                            return '\n';
                        }
                        if (c7 != 'r') {
                            if (c7 != 't') {
                                if (c7 == 'u') {
                                    if (i7 + 5 > this.f14412h && !S(4)) {
                                        throw M0("Unterminated escape sequence");
                                    }
                                    int i9 = this.f14411g;
                                    int i10 = i9 + 4;
                                    char c8 = 0;
                                    while (i9 < i10) {
                                        char c9 = this.f14410f[i9];
                                        char c10 = (char) (c8 << 4);
                                        if (c9 >= '0' && c9 <= '9') {
                                            i6 = c9 - '0';
                                        } else if (c9 >= 'a' && c9 <= 'f') {
                                            i6 = c9 - 'W';
                                        } else if (c9 >= 'A' && c9 <= 'F') {
                                            i6 = c9 - '7';
                                        } else {
                                            throw new NumberFormatException("\\u" + new String(this.f14410f, this.f14411g, 4));
                                        }
                                        c8 = (char) (c10 + i6);
                                        i9++;
                                    }
                                    this.f14411g += 4;
                                    return c8;
                                }
                                throw M0("Invalid escape sequence");
                            }
                            return '\t';
                        }
                        return '\r';
                    }
                    return '\f';
                }
                return '\b';
            }
            return c7;
        }
        this.f14413i++;
        this.f14414j = i8;
        return c7;
    }

    private void H0(char c7) {
        char[] cArr = this.f14410f;
        do {
            int i6 = this.f14411g;
            int i7 = this.f14412h;
            while (i6 < i7) {
                int i8 = i6 + 1;
                char c8 = cArr[i6];
                if (c8 == c7) {
                    this.f14411g = i8;
                    return;
                }
                if (c8 == '\\') {
                    this.f14411g = i8;
                    F0();
                    i6 = this.f14411g;
                    i7 = this.f14412h;
                } else {
                    if (c8 == '\n') {
                        this.f14413i++;
                        this.f14414j = i8;
                    }
                    i6 = i8;
                }
            }
            this.f14411g = i6;
        } while (S(1));
        throw M0("Unterminated string");
    }

    private boolean I0(String str) {
        int length = str.length();
        while (true) {
            if (this.f14411g + length > this.f14412h && !S(length)) {
                return false;
            }
            char[] cArr = this.f14410f;
            int i6 = this.f14411g;
            if (cArr[i6] == '\n') {
                this.f14413i++;
                this.f14414j = i6 + 1;
            } else {
                for (int i7 = 0; i7 < length; i7++) {
                    if (this.f14410f[this.f14411g + i7] != str.charAt(i7)) {
                        break;
                    }
                }
                return true;
            }
            this.f14411g++;
        }
    }

    private void J0() {
        char c7;
        do {
            if (this.f14411g < this.f14412h || S(1)) {
                char[] cArr = this.f14410f;
                int i6 = this.f14411g;
                int i7 = i6 + 1;
                this.f14411g = i7;
                c7 = cArr[i6];
                if (c7 == '\n') {
                    this.f14413i++;
                    this.f14414j = i7;
                    return;
                }
            } else {
                return;
            }
        } while (c7 != '\r');
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.RegionMaker.calcSwitchOut(RegionMaker.java:923)
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:797)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:157)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:411)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:201)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:242)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    private void K0() {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f14411g
            int r2 = r1 + r0
            int r3 = r4.f14412h
            if (r2 >= r3) goto L51
            char[] r2 = r4.f14410f
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.j()
        L4b:
            int r1 = r4.f14411g
            int r1 = r1 + r0
            r4.f14411g = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f14411g = r1
            r0 = 1
            boolean r0 = r4.S(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q4.a.K0():void");
    }

    private IOException M0(String str) {
        throw new d(str + d0());
    }

    private boolean S(int i6) {
        int i7;
        int i8;
        char[] cArr = this.f14410f;
        int i9 = this.f14414j;
        int i10 = this.f14411g;
        this.f14414j = i9 - i10;
        int i11 = this.f14412h;
        if (i11 != i10) {
            int i12 = i11 - i10;
            this.f14412h = i12;
            System.arraycopy(cArr, i10, cArr, 0, i12);
        } else {
            this.f14412h = 0;
        }
        this.f14411g = 0;
        do {
            Reader reader = this.f14408b;
            int i13 = this.f14412h;
            int read = reader.read(cArr, i13, cArr.length - i13);
            if (read == -1) {
                return false;
            }
            i7 = this.f14412h + read;
            this.f14412h = i7;
            if (this.f14413i == 0 && (i8 = this.f14414j) == 0 && i7 > 0 && cArr[0] == 65279) {
                this.f14411g++;
                this.f14414j = i8 + 1;
                i6++;
            }
        } while (i7 < i6);
        return true;
    }

    private boolean b0(char c7) {
        if (c7 != '\t' && c7 != '\n' && c7 != '\f' && c7 != '\r' && c7 != ' ') {
            if (c7 != '#') {
                if (c7 != ',') {
                    if (c7 != '/' && c7 != '=') {
                        if (c7 != '{' && c7 != '}' && c7 != ':') {
                            if (c7 != ';') {
                                switch (c7) {
                                    case '[':
                                    case ']':
                                        return false;
                                    case '\\':
                                        break;
                                    default:
                                        return true;
                                }
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
            j();
            return false;
        }
        return false;
    }

    private void j() {
        if (this.f14409e) {
        } else {
            throw M0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void m() {
        w0(true);
        int i6 = this.f14411g;
        int i7 = i6 - 1;
        this.f14411g = i7;
        if (i6 + 4 <= this.f14412h || S(5)) {
            char[] cArr = this.f14410f;
            if (cArr[i7] == ')' && cArr[i6] == ']' && cArr[i6 + 1] == '}' && cArr[i6 + 2] == '\'' && cArr[i6 + 3] == '\n') {
                this.f14411g += 5;
            }
        }
    }

    private int w0(boolean z6) {
        char c7;
        char[] cArr = this.f14410f;
        int i6 = this.f14411g;
        int i7 = this.f14412h;
        while (true) {
            if (i6 == i7) {
                this.f14411g = i6;
                if (!S(1)) {
                    if (!z6) {
                        return -1;
                    }
                    throw new EOFException("End of input" + d0());
                }
                i6 = this.f14411g;
                i7 = this.f14412h;
            }
            int i8 = i6 + 1;
            c7 = cArr[i6];
            if (c7 == '\n') {
                this.f14413i++;
                this.f14414j = i8;
            } else if (c7 != ' ' && c7 != '\r' && c7 != '\t') {
                if (c7 == '/') {
                    this.f14411g = i8;
                    if (i8 == i7) {
                        this.f14411g = i6;
                        boolean S = S(2);
                        this.f14411g++;
                        if (!S) {
                            break;
                        }
                    }
                    j();
                    int i9 = this.f14411g;
                    char c8 = cArr[i9];
                    if (c8 != '*') {
                        if (c8 != '/') {
                            break;
                        }
                        this.f14411g = i9 + 1;
                        J0();
                        i6 = this.f14411g;
                        i7 = this.f14412h;
                    } else {
                        this.f14411g = i9 + 1;
                        if (I0("*/")) {
                            i6 = this.f14411g + 2;
                            i7 = this.f14412h;
                        } else {
                            throw M0("Unterminated comment");
                        }
                    }
                } else if (c7 == '#') {
                    this.f14411g = i8;
                    j();
                    J0();
                    i6 = this.f14411g;
                    i7 = this.f14412h;
                } else {
                    this.f14411g = i8;
                    return c7;
                }
            }
            i6 = i8;
        }
        return c7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005a, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005c, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
    
        r1.append(r0, r3, r2 - r3);
        r9.f14411g = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String y0(char c7) {
        char[] cArr = this.f14410f;
        StringBuilder sb = null;
        do {
            int i6 = this.f14411g;
            int i7 = this.f14412h;
            while (true) {
                int i8 = i7;
                int i9 = i6;
                while (i6 < i8) {
                    int i10 = i6 + 1;
                    char c8 = cArr[i6];
                    if (c8 == c7) {
                        this.f14411g = i10;
                        int i11 = (i10 - i9) - 1;
                        if (sb == null) {
                            return new String(cArr, i9, i11);
                        }
                        sb.append(cArr, i9, i11);
                        return sb.toString();
                    }
                    if (c8 == '\\') {
                        this.f14411g = i10;
                        int i12 = i10 - i9;
                        int i13 = i12 - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max(i12 * 2, 16));
                        }
                        sb.append(cArr, i9, i13);
                        sb.append(F0());
                        i6 = this.f14411g;
                        i7 = this.f14412h;
                    } else {
                        if (c8 == '\n') {
                            this.f14413i++;
                            this.f14414j = i10;
                        }
                        i6 = i10;
                    }
                }
                break;
            }
        } while (S(1));
        throw M0("Unterminated string");
    }

    public void B() {
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 == 4) {
            int i7 = this.f14420p;
            this.f14420p = i7 - 1;
            int[] iArr = this.f14422r;
            int i8 = i7 - 2;
            iArr[i8] = iArr[i8] + 1;
            this.f14415k = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + B0() + d0());
    }

    public b B0() {
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        switch (i6) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void G0(boolean z6) {
        this.f14409e = z6;
    }

    public void L0() {
        int i6 = 0;
        do {
            int i7 = this.f14415k;
            if (i7 == 0) {
                i7 = y();
            }
            if (i7 == 3) {
                E0(1);
            } else if (i7 == 1) {
                E0(3);
            } else {
                if (i7 == 4) {
                    this.f14420p--;
                } else if (i7 == 2) {
                    this.f14420p--;
                } else {
                    if (i7 != 14 && i7 != 10) {
                        if (i7 != 8 && i7 != 12) {
                            if (i7 != 9 && i7 != 13) {
                                if (i7 == 16) {
                                    this.f14411g += this.f14417m;
                                }
                            } else {
                                H0('\"');
                            }
                        } else {
                            H0('\'');
                        }
                    } else {
                        K0();
                    }
                    this.f14415k = 0;
                }
                i6--;
                this.f14415k = 0;
            }
            i6++;
            this.f14415k = 0;
        } while (i6 != 0);
        int[] iArr = this.f14422r;
        int i8 = this.f14420p;
        int i9 = i8 - 1;
        iArr[i9] = iArr[i9] + 1;
        this.f14421q[i8 - 1] = "null";
    }

    public void R() {
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 == 2) {
            int i7 = this.f14420p;
            int i8 = i7 - 1;
            this.f14420p = i8;
            this.f14421q[i8] = null;
            int[] iArr = this.f14422r;
            int i9 = i7 - 2;
            iArr[i9] = iArr[i9] + 1;
            this.f14415k = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + B0() + d0());
    }

    public boolean T() {
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 != 2 && i6 != 4) {
            return true;
        }
        return false;
    }

    public final boolean W() {
        return this.f14409e;
    }

    public String Z() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i6 = this.f14420p;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = this.f14419o[i7];
            if (i8 != 1 && i8 != 2) {
                if (i8 == 3 || i8 == 4 || i8 == 5) {
                    sb.append('.');
                    String str = this.f14421q[i7];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            } else {
                sb.append('[');
                sb.append(this.f14422r[i7]);
                sb.append(']');
            }
        }
        return sb.toString();
    }

    public void b() {
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 == 3) {
            E0(1);
            this.f14422r[this.f14420p - 1] = 0;
            this.f14415k = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + B0() + d0());
        }
    }

    public void c() {
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 == 1) {
            E0(3);
            this.f14415k = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + B0() + d0());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14415k = 0;
        this.f14419o[0] = 8;
        this.f14420p = 1;
        this.f14408b.close();
    }

    String d0() {
        return " at line " + (this.f14413i + 1) + " column " + ((this.f14411g - this.f14414j) + 1) + " path " + Z();
    }

    public boolean f0() {
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 == 5) {
            this.f14415k = 0;
            int[] iArr = this.f14422r;
            int i7 = this.f14420p - 1;
            iArr[i7] = iArr[i7] + 1;
            return true;
        }
        if (i6 == 6) {
            this.f14415k = 0;
            int[] iArr2 = this.f14422r;
            int i8 = this.f14420p - 1;
            iArr2[i8] = iArr2[i8] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + B0() + d0());
    }

    public double m0() {
        char c7;
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 == 15) {
            this.f14415k = 0;
            int[] iArr = this.f14422r;
            int i7 = this.f14420p - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f14416l;
        }
        if (i6 == 16) {
            this.f14418n = new String(this.f14410f, this.f14411g, this.f14417m);
            this.f14411g += this.f14417m;
        } else if (i6 != 8 && i6 != 9) {
            if (i6 == 10) {
                this.f14418n = A0();
            } else if (i6 != 11) {
                throw new IllegalStateException("Expected a double but was " + B0() + d0());
            }
        } else {
            if (i6 == 8) {
                c7 = '\'';
            } else {
                c7 = '\"';
            }
            this.f14418n = y0(c7);
        }
        this.f14415k = 11;
        double parseDouble = Double.parseDouble(this.f14418n);
        if (!this.f14409e && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new d("JSON forbids NaN and infinities: " + parseDouble + d0());
        }
        this.f14418n = null;
        this.f14415k = 0;
        int[] iArr2 = this.f14422r;
        int i8 = this.f14420p - 1;
        iArr2[i8] = iArr2[i8] + 1;
        return parseDouble;
    }

    public int t0() {
        char c7;
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 == 15) {
            long j6 = this.f14416l;
            int i7 = (int) j6;
            if (j6 == i7) {
                this.f14415k = 0;
                int[] iArr = this.f14422r;
                int i8 = this.f14420p - 1;
                iArr[i8] = iArr[i8] + 1;
                return i7;
            }
            throw new NumberFormatException("Expected an int but was " + this.f14416l + d0());
        }
        if (i6 == 16) {
            this.f14418n = new String(this.f14410f, this.f14411g, this.f14417m);
            this.f14411g += this.f14417m;
        } else {
            if (i6 != 8 && i6 != 9 && i6 != 10) {
                throw new IllegalStateException("Expected an int but was " + B0() + d0());
            }
            if (i6 == 10) {
                this.f14418n = A0();
            } else {
                if (i6 == 8) {
                    c7 = '\'';
                } else {
                    c7 = '\"';
                }
                this.f14418n = y0(c7);
            }
            try {
                int parseInt = Integer.parseInt(this.f14418n);
                this.f14415k = 0;
                int[] iArr2 = this.f14422r;
                int i9 = this.f14420p - 1;
                iArr2[i9] = iArr2[i9] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f14415k = 11;
        double parseDouble = Double.parseDouble(this.f14418n);
        int i10 = (int) parseDouble;
        if (i10 == parseDouble) {
            this.f14418n = null;
            this.f14415k = 0;
            int[] iArr3 = this.f14422r;
            int i11 = this.f14420p - 1;
            iArr3[i11] = iArr3[i11] + 1;
            return i10;
        }
        throw new NumberFormatException("Expected an int but was " + this.f14418n + d0());
    }

    public String toString() {
        return getClass().getSimpleName() + d0();
    }

    public long u0() {
        char c7;
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 == 15) {
            this.f14415k = 0;
            int[] iArr = this.f14422r;
            int i7 = this.f14420p - 1;
            iArr[i7] = iArr[i7] + 1;
            return this.f14416l;
        }
        if (i6 == 16) {
            this.f14418n = new String(this.f14410f, this.f14411g, this.f14417m);
            this.f14411g += this.f14417m;
        } else {
            if (i6 != 8 && i6 != 9 && i6 != 10) {
                throw new IllegalStateException("Expected a long but was " + B0() + d0());
            }
            if (i6 == 10) {
                this.f14418n = A0();
            } else {
                if (i6 == 8) {
                    c7 = '\'';
                } else {
                    c7 = '\"';
                }
                this.f14418n = y0(c7);
            }
            try {
                long parseLong = Long.parseLong(this.f14418n);
                this.f14415k = 0;
                int[] iArr2 = this.f14422r;
                int i8 = this.f14420p - 1;
                iArr2[i8] = iArr2[i8] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.f14415k = 11;
        double parseDouble = Double.parseDouble(this.f14418n);
        long j6 = (long) parseDouble;
        if (j6 == parseDouble) {
            this.f14418n = null;
            this.f14415k = 0;
            int[] iArr3 = this.f14422r;
            int i9 = this.f14420p - 1;
            iArr3[i9] = iArr3[i9] + 1;
            return j6;
        }
        throw new NumberFormatException("Expected a long but was " + this.f14418n + d0());
    }

    public String v0() {
        String y02;
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 == 14) {
            y02 = A0();
        } else if (i6 == 12) {
            y02 = y0('\'');
        } else if (i6 == 13) {
            y02 = y0('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + B0() + d0());
        }
        this.f14415k = 0;
        this.f14421q[this.f14420p - 1] = y02;
        return y02;
    }

    public void x0() {
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 == 7) {
            this.f14415k = 0;
            int[] iArr = this.f14422r;
            int i7 = this.f14420p - 1;
            iArr[i7] = iArr[i7] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + B0() + d0());
    }

    int y() {
        int w02;
        int[] iArr = this.f14419o;
        int i6 = this.f14420p;
        int i7 = iArr[i6 - 1];
        if (i7 == 1) {
            iArr[i6 - 1] = 2;
        } else if (i7 == 2) {
            int w03 = w0(true);
            if (w03 != 44) {
                if (w03 != 59) {
                    if (w03 == 93) {
                        this.f14415k = 4;
                        return 4;
                    }
                    throw M0("Unterminated array");
                }
                j();
            }
        } else if (i7 != 3 && i7 != 5) {
            if (i7 == 4) {
                iArr[i6 - 1] = 5;
                int w04 = w0(true);
                if (w04 != 58) {
                    if (w04 == 61) {
                        j();
                        if (this.f14411g < this.f14412h || S(1)) {
                            char[] cArr = this.f14410f;
                            int i8 = this.f14411g;
                            if (cArr[i8] == '>') {
                                this.f14411g = i8 + 1;
                            }
                        }
                    } else {
                        throw M0("Expected ':'");
                    }
                }
            } else if (i7 == 6) {
                if (this.f14409e) {
                    m();
                }
                this.f14419o[this.f14420p - 1] = 7;
            } else if (i7 == 7) {
                if (w0(false) == -1) {
                    this.f14415k = 17;
                    return 17;
                }
                j();
                this.f14411g--;
            } else if (i7 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        } else {
            iArr[i6 - 1] = 4;
            if (i7 == 5 && (w02 = w0(true)) != 44) {
                if (w02 != 59) {
                    if (w02 == 125) {
                        this.f14415k = 2;
                        return 2;
                    }
                    throw M0("Unterminated object");
                }
                j();
            }
            int w05 = w0(true);
            if (w05 != 34) {
                if (w05 != 39) {
                    if (w05 != 125) {
                        j();
                        this.f14411g--;
                        if (b0((char) w05)) {
                            this.f14415k = 14;
                            return 14;
                        }
                        throw M0("Expected name");
                    }
                    if (i7 != 5) {
                        this.f14415k = 2;
                        return 2;
                    }
                    throw M0("Expected name");
                }
                j();
                this.f14415k = 12;
                return 12;
            }
            this.f14415k = 13;
            return 13;
        }
        int w06 = w0(true);
        if (w06 != 34) {
            if (w06 != 39) {
                if (w06 != 44 && w06 != 59) {
                    if (w06 != 91) {
                        if (w06 != 93) {
                            if (w06 != 123) {
                                this.f14411g--;
                                int C0 = C0();
                                if (C0 != 0) {
                                    return C0;
                                }
                                int D0 = D0();
                                if (D0 != 0) {
                                    return D0;
                                }
                                if (b0(this.f14410f[this.f14411g])) {
                                    j();
                                    this.f14415k = 10;
                                    return 10;
                                }
                                throw M0("Expected value");
                            }
                            this.f14415k = 1;
                            return 1;
                        }
                        if (i7 == 1) {
                            this.f14415k = 4;
                            return 4;
                        }
                    } else {
                        this.f14415k = 3;
                        return 3;
                    }
                }
                if (i7 != 1 && i7 != 2) {
                    throw M0("Unexpected value");
                }
                j();
                this.f14411g--;
                this.f14415k = 7;
                return 7;
            }
            j();
            this.f14415k = 8;
            return 8;
        }
        this.f14415k = 9;
        return 9;
    }

    public String z0() {
        String str;
        int i6 = this.f14415k;
        if (i6 == 0) {
            i6 = y();
        }
        if (i6 == 10) {
            str = A0();
        } else if (i6 == 8) {
            str = y0('\'');
        } else if (i6 == 9) {
            str = y0('\"');
        } else if (i6 == 11) {
            str = this.f14418n;
            this.f14418n = null;
        } else if (i6 == 15) {
            str = Long.toString(this.f14416l);
        } else if (i6 == 16) {
            str = new String(this.f14410f, this.f14411g, this.f14417m);
            this.f14411g += this.f14417m;
        } else {
            throw new IllegalStateException("Expected a string but was " + B0() + d0());
        }
        this.f14415k = 0;
        int[] iArr = this.f14422r;
        int i7 = this.f14420p - 1;
        iArr[i7] = iArr[i7] + 1;
        return str;
    }
}
