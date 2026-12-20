package org.apache.commons.codec.language;

import com.google.android.gms.location.places.Place;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.StringUtils;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class DoubleMetaphone implements StringEncoder {
    private static final String VOWELS = "AEIOUY";
    private int maxCodeLen = 4;
    private static final String[] SILENT_START = {"GN", "KN", "PN", "WR", "PS"};
    private static final String[] L_R_N_M_B_H_F_V_W_SPACE = {"L", "R", "N", "M", "B", "H", "F", "V", "W", " "};
    private static final String[] ES_EP_EB_EL_EY_IB_IL_IN_IE_EI_ER = {"ES", "EP", "EB", "EL", "EY", "IB", "IL", "IN", "IE", "EI", "ER"};
    private static final String[] L_T_K_S_N_M_B_Z = {"L", "T", "K", "S", "N", "M", "B", "Z"};

    public class DoubleMetaphoneResult {
        private final StringBuilder alternate;
        private final int maxLength;
        private final StringBuilder primary;

        public DoubleMetaphoneResult(int i10) {
            this.primary = new StringBuilder(DoubleMetaphone.this.getMaxCodeLen());
            this.alternate = new StringBuilder(DoubleMetaphone.this.getMaxCodeLen());
            this.maxLength = i10;
        }

        public void append(char c10) {
            appendPrimary(c10);
            appendAlternate(c10);
        }

        public void appendAlternate(char c10) {
            if (this.alternate.length() < this.maxLength) {
                this.alternate.append(c10);
            }
        }

        public void appendPrimary(char c10) {
            if (this.primary.length() < this.maxLength) {
                this.primary.append(c10);
            }
        }

        public String getAlternate() {
            return this.alternate.toString();
        }

        public String getPrimary() {
            return this.primary.toString();
        }

        public boolean isComplete() {
            return this.primary.length() >= this.maxLength && this.alternate.length() >= this.maxLength;
        }

        public void append(char c10, char c11) {
            appendPrimary(c10);
            appendAlternate(c11);
        }

        public void appendAlternate(String str) {
            int length = this.maxLength - this.alternate.length();
            if (str.length() <= length) {
                this.alternate.append(str);
            } else {
                this.alternate.append(str.substring(0, length));
            }
        }

        public void appendPrimary(String str) {
            int length = this.maxLength - this.primary.length();
            if (str.length() <= length) {
                this.primary.append(str);
            } else {
                this.primary.append(str.substring(0, length));
            }
        }

        public void append(String str) {
            appendPrimary(str);
            appendAlternate(str);
        }

        public void append(String str, String str2) {
            appendPrimary(str);
            appendAlternate(str2);
        }
    }

    private String cleanInput(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() == 0) {
            return null;
        }
        return trim.toUpperCase(Locale.ENGLISH);
    }

    private boolean conditionC0(String str, int i10) {
        if (contains(str, i10, 4, "CHIA")) {
            return true;
        }
        if (i10 <= 1) {
            return false;
        }
        int i11 = i10 - 2;
        if (isVowel(charAt(str, i11)) || !contains(str, i10 - 1, 3, "ACH")) {
            return false;
        }
        char charAt = charAt(str, i10 + 2);
        return !(charAt == 'I' || charAt == 'E') || contains(str, i11, 6, "BACHER", "MACHER");
    }

    private boolean conditionCH0(String str, int i10) {
        if (i10 != 0) {
            return false;
        }
        int i11 = i10 + 1;
        return (contains(str, i11, 5, "HARAC", "HARIS") || contains(str, i11, 3, "HOR", "HYM", "HIA", "HEM")) && !contains(str, 0, 5, "CHORE");
    }

    private boolean conditionCH1(String str, int i10) {
        if (!contains(str, 0, 4, "VAN ", "VON ") && !contains(str, 0, 3, "SCH") && !contains(str, i10 - 2, 6, "ORCHES", "ARCHIT", "ORCHID")) {
            int i11 = i10 + 2;
            if (!contains(str, i11, 1, "T", "S")) {
                if (!contains(str, i10 - 1, 1, "A", "O", "U", "E") && i10 != 0) {
                    return false;
                }
                if (!contains(str, i11, 1, L_R_N_M_B_H_F_V_W_SPACE) && i10 + 1 != str.length() - 1) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean conditionL0(String str, int i10) {
        if (i10 == str.length() - 3 && contains(str, i10 - 1, 4, "ILLO", "ILLA", "ALLE")) {
            return true;
        }
        return (contains(str, str.length() - 2, 2, "AS", "OS") || contains(str, str.length() - 1, 1, "A", "O")) && contains(str, i10 - 1, 4, "ALLE");
    }

    private boolean conditionM0(String str, int i10) {
        int i11 = i10 + 1;
        if (charAt(str, i11) == 'M') {
            return true;
        }
        return contains(str, i10 + (-1), 3, "UMB") && (i11 == str.length() - 1 || contains(str, i10 + 2, 2, "ER"));
    }

    protected static boolean contains(String str, int i10, int i11, String... strArr) {
        int i12;
        if (i10 < 0 || (i12 = i11 + i10) > str.length()) {
            return false;
        }
        String substring = str.substring(i10, i12);
        for (String str2 : strArr) {
            if (substring.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private int handleAEIOUY(DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        if (i10 == 0) {
            doubleMetaphoneResult.append('A');
        }
        return i10 + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b7, code lost:
    
        if (contains(r12, r14, 3, "CIO", "CIE", "CIA") != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int handleC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        if (!conditionC0(str, i10)) {
            if (i10 != 0 || !contains(str, i10, 6, "CAESAR")) {
                if (contains(str, i10, 2, "CH")) {
                    return handleCH(str, doubleMetaphoneResult, i10);
                }
                if (!contains(str, i10, 2, "CZ") || contains(str, i10 - 2, 4, "WICZ")) {
                    int i11 = i10 + 1;
                    if (contains(str, i11, 3, "CIA")) {
                        doubleMetaphoneResult.append('X');
                    } else {
                        if (contains(str, i10, 2, "CC") && (i10 != 1 || charAt(str, 0) != 'M')) {
                            return handleCC(str, doubleMetaphoneResult, i10);
                        }
                        if (!contains(str, i10, 2, "CK", "CG", "CQ")) {
                            if (!contains(str, i10, 2, "CI", "CE", "CY")) {
                                doubleMetaphoneResult.append('K');
                                if (!contains(str, i11, 2, " C", " Q", " G")) {
                                    if (!contains(str, i11, 1, "C", "K", "Q") || contains(str, i11, 2, "CE", "CI")) {
                                        return i11;
                                    }
                                    return i10 + 2;
                                }
                            }
                        }
                    }
                    return i10 + 3;
                }
                doubleMetaphoneResult.append('S', 'X');
                return i10 + 2;
            }
            doubleMetaphoneResult.append('S');
            return i10 + 2;
        }
        doubleMetaphoneResult.append('K');
        return i10 + 2;
    }

    private int handleCC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        int i11 = i10 + 2;
        if (!contains(str, i11, 1, "I", "E", "H") || contains(str, i11, 2, "HU")) {
            doubleMetaphoneResult.append('K');
            return i11;
        }
        if ((i10 == 1 && charAt(str, i10 - 1) == 'A') || contains(str, i10 - 1, 5, "UCCEE", "UCCES")) {
            doubleMetaphoneResult.append("KS");
        } else {
            doubleMetaphoneResult.append('X');
        }
        return i10 + 3;
    }

    private int handleCH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        if (i10 > 0 && contains(str, i10, 4, "CHAE")) {
            doubleMetaphoneResult.append('K', 'X');
        } else {
            if (!conditionCH0(str, i10) && !conditionCH1(str, i10)) {
                if (i10 <= 0) {
                    doubleMetaphoneResult.append('X');
                } else if (contains(str, 0, 2, "MC")) {
                    doubleMetaphoneResult.append('K');
                } else {
                    doubleMetaphoneResult.append('X', 'K');
                }
                return i10 + 2;
            }
            doubleMetaphoneResult.append('K');
        }
        return i10 + 2;
    }

    private int handleD(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        if (!contains(str, i10, 2, "DG")) {
            boolean contains = contains(str, i10, 2, "DT", "DD");
            doubleMetaphoneResult.append('T');
            return contains ? i10 + 2 : i10 + 1;
        }
        int i11 = i10 + 2;
        if (contains(str, i11, 1, "I", "E", "Y")) {
            doubleMetaphoneResult.append('J');
            return i10 + 3;
        }
        doubleMetaphoneResult.append("TK");
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c2, code lost:
    
        if (contains(r12, r2, 3, "RGY", "OGY") == false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int handleG(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10, boolean z10) {
        int i11 = i10 + 1;
        if (charAt(str, i11) == 'H') {
            return handleGH(str, doubleMetaphoneResult, i10);
        }
        if (charAt(str, i11) == 'N') {
            if (i10 == 1 && isVowel(charAt(str, 0)) && !z10) {
                doubleMetaphoneResult.append("KN", "N");
            } else if (contains(str, i10 + 2, 2, "EY") || charAt(str, i11) == 'Y' || z10) {
                doubleMetaphoneResult.append("KN");
            } else {
                doubleMetaphoneResult.append("N", "KN");
            }
        } else if (!contains(str, i11, 2, "LI") || z10) {
            if (i10 != 0 || (charAt(str, i11) != 'Y' && !contains(str, i11, 2, ES_EP_EB_EL_EY_IB_IL_IN_IE_EI_ER))) {
                if ((contains(str, i11, 2, "ER") || charAt(str, i11) == 'Y') && !contains(str, 0, 6, "DANGER", "RANGER", "MANGER")) {
                    int i12 = i10 - 1;
                    if (!contains(str, i12, 1, "E", "I")) {
                    }
                }
                if (!contains(str, i11, 1, "E", "I", "Y") && !contains(str, i10 - 1, 4, "AGGI", "OGGI")) {
                    if (charAt(str, i11) == 'G') {
                        i11 = i10 + 2;
                    }
                    doubleMetaphoneResult.append('K');
                    return i11;
                }
                if (contains(str, 0, 4, "VAN ", "VON ") || contains(str, 0, 3, "SCH") || contains(str, i11, 2, "ET")) {
                    doubleMetaphoneResult.append('K');
                } else if (contains(str, i11, 3, "IER")) {
                    doubleMetaphoneResult.append('J');
                } else {
                    doubleMetaphoneResult.append('J', 'K');
                }
            }
            doubleMetaphoneResult.append('K', 'J');
        } else {
            doubleMetaphoneResult.append("KL", "L");
        }
        return i10 + 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0090, code lost:
    
        if (charAt(r11, r13 - 1) != 'I') goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int handleGH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        if (i10 <= 0 || isVowel(charAt(str, i10 - 1))) {
            if (i10 == 0) {
                int i11 = i10 + 2;
                if (charAt(str, i11) == 'I') {
                    doubleMetaphoneResult.append('J');
                    return i11;
                }
                doubleMetaphoneResult.append('K');
                return i11;
            }
            if ((i10 <= 1 || !contains(str, i10 - 2, 1, "B", "H", "D")) && ((i10 <= 2 || !contains(str, i10 - 3, 1, "B", "H", "D")) && (i10 <= 3 || !contains(str, i10 - 4, 1, "B", "H")))) {
                if (i10 > 2 && charAt(str, i10 - 1) == 'U' && contains(str, i10 - 3, 1, "C", "G", "L", "R", "T")) {
                    doubleMetaphoneResult.append('F');
                } else if (i10 > 0) {
                }
            }
            return i10 + 2;
        }
        doubleMetaphoneResult.append('K');
        return i10 + 2;
    }

    private int handleH(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        if ((i10 != 0 && !isVowel(charAt(str, i10 - 1))) || !isVowel(charAt(str, i10 + 1))) {
            return i10 + 1;
        }
        doubleMetaphoneResult.append('H');
        return i10 + 2;
    }

    private int handleJ(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10, boolean z10) {
        if (contains(str, i10, 4, "JOSE") || contains(str, 0, 4, "SAN ")) {
            if ((i10 == 0 && charAt(str, i10 + 4) == ' ') || str.length() == 4 || contains(str, 0, 4, "SAN ")) {
                doubleMetaphoneResult.append('H');
            } else {
                doubleMetaphoneResult.append('J', 'H');
            }
            return i10 + 1;
        }
        if (i10 != 0 || contains(str, i10, 4, "JOSE")) {
            int i11 = i10 - 1;
            if (isVowel(charAt(str, i11)) && !z10) {
                int i12 = i10 + 1;
                if (charAt(str, i12) == 'A' || charAt(str, i12) == 'O') {
                    doubleMetaphoneResult.append('J', 'H');
                }
            }
            if (i10 == str.length() - 1) {
                doubleMetaphoneResult.append('J', PolyshapeWriter.KEY_SEPERATOR);
            } else if (!contains(str, i10 + 1, 1, L_T_K_S_N_M_B_Z) && !contains(str, i11, 1, "S", "K", "L")) {
                doubleMetaphoneResult.append('J');
            }
        } else {
            doubleMetaphoneResult.append('J', 'A');
        }
        int i13 = i10 + 1;
        return charAt(str, i13) == 'J' ? i10 + 2 : i13;
    }

    private int handleL(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        int i11 = i10 + 1;
        if (charAt(str, i11) != 'L') {
            doubleMetaphoneResult.append('L');
            return i11;
        }
        if (conditionL0(str, i10)) {
            doubleMetaphoneResult.appendPrimary('L');
        } else {
            doubleMetaphoneResult.append('L');
        }
        return i10 + 2;
    }

    private int handleP(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        int i11 = i10 + 1;
        if (charAt(str, i11) == 'H') {
            doubleMetaphoneResult.append('F');
            return i10 + 2;
        }
        doubleMetaphoneResult.append('P');
        if (contains(str, i11, 1, "P", "B")) {
            i11 = i10 + 2;
        }
        return i11;
    }

    private int handleR(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10, boolean z10) {
        if (i10 != str.length() - 1 || z10 || !contains(str, i10 - 2, 2, "IE") || contains(str, i10 - 4, 2, "ME", "MA")) {
            doubleMetaphoneResult.append('R');
        } else {
            doubleMetaphoneResult.appendAlternate('R');
        }
        int i11 = i10 + 1;
        return charAt(str, i11) == 'R' ? i10 + 2 : i11;
    }

    private int handleS(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10, boolean z10) {
        if (!contains(str, i10 - 1, 3, "ISL", "YSL")) {
            if (i10 != 0 || !contains(str, i10, 5, "SUGAR")) {
                if (contains(str, i10, 2, "SH")) {
                    if (contains(str, i10 + 1, 4, "HEIM", "HOEK", "HOLM", "HOLZ")) {
                        doubleMetaphoneResult.append('S');
                    } else {
                        doubleMetaphoneResult.append('X');
                    }
                } else {
                    if (contains(str, i10, 3, "SIO", "SIA") || contains(str, i10, 4, "SIAN")) {
                        if (z10) {
                            doubleMetaphoneResult.append('S');
                        } else {
                            doubleMetaphoneResult.append('S', 'X');
                        }
                        return i10 + 3;
                    }
                    if (i10 != 0 || !contains(str, i10 + 1, 1, "M", "N", "L", "W")) {
                        int i11 = i10 + 1;
                        if (!contains(str, i11, 1, "Z")) {
                            if (contains(str, i10, 2, "SC")) {
                                return handleSC(str, doubleMetaphoneResult, i10);
                            }
                            if (i10 == str.length() - 1 && contains(str, i10 - 2, 2, "AI", "OI")) {
                                doubleMetaphoneResult.appendAlternate('S');
                            } else {
                                doubleMetaphoneResult.append('S');
                            }
                            if (!contains(str, i11, 1, "S", "Z")) {
                                return i11;
                            }
                        }
                    }
                    doubleMetaphoneResult.append('S', 'X');
                    int i12 = i10 + 1;
                    if (!contains(str, i12, 1, "Z")) {
                        return i12;
                    }
                }
                return i10 + 2;
            }
            doubleMetaphoneResult.append('X', 'S');
        }
        return i10 + 1;
    }

    private int handleSC(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        int i11 = i10 + 2;
        if (charAt(str, i11) == 'H') {
            int i12 = i10 + 3;
            if (contains(str, i12, 2, "OO", "ER", "EN", "UY", "ED", "EM")) {
                if (contains(str, i12, 2, "ER", "EN")) {
                    doubleMetaphoneResult.append("X", "SK");
                }
                doubleMetaphoneResult.append("SK");
            } else if (i10 != 0 || isVowel(charAt(str, 3)) || charAt(str, 3) == 'W') {
                doubleMetaphoneResult.append('X');
            } else {
                doubleMetaphoneResult.append('X', 'S');
            }
        } else {
            if (contains(str, i11, 1, "I", "E", "Y")) {
                doubleMetaphoneResult.append('S');
            }
            doubleMetaphoneResult.append("SK");
        }
        return i10 + 3;
    }

    private int handleT(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        if (contains(str, i10, 4, "TION") || contains(str, i10, 3, "TIA", "TCH")) {
            doubleMetaphoneResult.append('X');
            return i10 + 3;
        }
        if (!contains(str, i10, 2, "TH") && !contains(str, i10, 3, "TTH")) {
            doubleMetaphoneResult.append('T');
            int i11 = i10 + 1;
            return contains(str, i11, 1, "T", "D") ? i10 + 2 : i11;
        }
        int i12 = i10 + 2;
        if (contains(str, i12, 2, "OM", "AM") || contains(str, 0, 4, "VAN ", "VON ") || contains(str, 0, 3, "SCH")) {
            doubleMetaphoneResult.append('T');
            return i12;
        }
        doubleMetaphoneResult.append(PolyshapeWriter.KEY_POINT, 'T');
        return i12;
    }

    private int handleW(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        int i11 = 2;
        if (!contains(str, i10, 2, "WR")) {
            if (i10 == 0) {
                int i12 = i10 + 1;
                if (isVowel(charAt(str, i12)) || contains(str, i10, 2, "WH")) {
                    if (isVowel(charAt(str, i12))) {
                        doubleMetaphoneResult.append('A', 'F');
                    } else {
                        doubleMetaphoneResult.append('A');
                    }
                    return i12;
                }
            }
            if ((i10 == str.length() - 1 && isVowel(charAt(str, i10 - 1))) || contains(str, i10 - 1, 5, "EWSKI", "EWSKY", "OWSKI", "OWSKY") || contains(str, 0, 3, "SCH")) {
                doubleMetaphoneResult.appendAlternate('F');
            } else {
                i11 = 4;
                if (contains(str, i10, 4, "WICZ", "WITZ")) {
                    doubleMetaphoneResult.append("TS", "FX");
                }
            }
            return i10 + 1;
        }
        doubleMetaphoneResult.append('R');
        return i10 + i11;
    }

    private int handleX(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10) {
        if (i10 == 0) {
            doubleMetaphoneResult.append('S');
            return i10 + 1;
        }
        if (i10 != str.length() - 1 || (!contains(str, i10 - 3, 3, "IAU", "EAU") && !contains(str, i10 - 2, 2, "AU", "OU"))) {
            doubleMetaphoneResult.append("KS");
        }
        int i11 = i10 + 1;
        return contains(str, i11, 1, "C", "X") ? i10 + 2 : i11;
    }

    private int handleZ(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i10, boolean z10) {
        int i11 = i10 + 1;
        if (charAt(str, i11) == 'H') {
            doubleMetaphoneResult.append('J');
            return i10 + 2;
        }
        if (contains(str, i11, 2, "ZO", "ZI", "ZA") || (z10 && i10 > 0 && charAt(str, i10 - 1) != 'T')) {
            doubleMetaphoneResult.append("S", "TS");
        } else {
            doubleMetaphoneResult.append('S');
        }
        if (charAt(str, i11) == 'Z') {
            i11 = i10 + 2;
        }
        return i11;
    }

    private boolean isSilentStart(String str) {
        for (String str2 : SILENT_START) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSlavoGermanic(String str) {
        return str.indexOf(87) > -1 || str.indexOf(75) > -1 || str.indexOf("CZ") > -1 || str.indexOf("WITZ") > -1;
    }

    private boolean isVowel(char c10) {
        return VOWELS.indexOf(c10) != -1;
    }

    protected char charAt(String str, int i10) {
        if (i10 < 0 || i10 >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i10);
    }

    public String doubleMetaphone(String str) {
        return doubleMetaphone(str, false);
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) {
        if (obj instanceof String) {
            return doubleMetaphone((String) obj);
        }
        throw new EncoderException("DoubleMetaphone encode parameter is not of type String");
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    public boolean isDoubleMetaphoneEqual(String str, String str2) {
        return isDoubleMetaphoneEqual(str, str2, false);
    }

    public void setMaxCodeLen(int i10) {
        this.maxCodeLen = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0, types: [org.apache.commons.codec.language.DoubleMetaphone] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    public String doubleMetaphone(String str, boolean z10) {
        int i10;
        ?? cleanInput = cleanInput(str);
        if (cleanInput == 0) {
            return null;
        }
        boolean isSlavoGermanic = isSlavoGermanic(cleanInput);
        ?? isSilentStart = isSilentStart(cleanInput);
        DoubleMetaphoneResult doubleMetaphoneResult = new DoubleMetaphoneResult(getMaxCodeLen());
        while (!doubleMetaphoneResult.isComplete() && isSilentStart <= cleanInput.length() - 1) {
            char charAt = cleanInput.charAt(isSilentStart);
            if (charAt == 199) {
                doubleMetaphoneResult.append('S');
            } else if (charAt != 209) {
                switch (charAt) {
                    case Place.TYPE_MOVING_COMPANY /* 65 */:
                    case Place.TYPE_PARK /* 69 */:
                    case Place.TYPE_PHYSIOTHERAPIST /* 73 */:
                    case Place.TYPE_RESTAURANT /* 79 */:
                    case Place.TYPE_SPA /* 85 */:
                    case Place.TYPE_SUBWAY_STATION /* 89 */:
                        isSilentStart = handleAEIOUY(doubleMetaphoneResult, isSilentStart);
                        break;
                    case Place.TYPE_MUSEUM /* 66 */:
                        doubleMetaphoneResult.append('P');
                        i10 = isSilentStart + 1;
                        if (charAt(cleanInput, i10) != 'B') {
                            isSilentStart = i10;
                            break;
                        } else {
                            isSilentStart += 2;
                            break;
                        }
                    case Place.TYPE_NIGHT_CLUB /* 67 */:
                        isSilentStart = handleC(cleanInput, doubleMetaphoneResult, isSilentStart);
                        break;
                    case Place.TYPE_PAINTER /* 68 */:
                        isSilentStart = handleD(cleanInput, doubleMetaphoneResult, isSilentStart);
                        break;
                    case Place.TYPE_PARKING /* 70 */:
                        doubleMetaphoneResult.append('F');
                        i10 = isSilentStart + 1;
                        if (charAt(cleanInput, i10) != 'F') {
                            isSilentStart = i10;
                            break;
                        } else {
                            isSilentStart += 2;
                            break;
                        }
                    case Place.TYPE_PET_STORE /* 71 */:
                        isSilentStart = handleG(cleanInput, doubleMetaphoneResult, isSilentStart, isSlavoGermanic);
                        break;
                    case Place.TYPE_PHARMACY /* 72 */:
                        isSilentStart = handleH(cleanInput, doubleMetaphoneResult, isSilentStart);
                        break;
                    case Place.TYPE_PLACE_OF_WORSHIP /* 74 */:
                        isSilentStart = handleJ(cleanInput, doubleMetaphoneResult, isSilentStart, isSlavoGermanic);
                        break;
                    case Place.TYPE_PLUMBER /* 75 */:
                        doubleMetaphoneResult.append('K');
                        i10 = isSilentStart + 1;
                        if (charAt(cleanInput, i10) != 'K') {
                            isSilentStart = i10;
                            break;
                        } else {
                            isSilentStart += 2;
                            break;
                        }
                    case 'L':
                        isSilentStart = handleL(cleanInput, doubleMetaphoneResult, isSilentStart);
                        break;
                    case Place.TYPE_POST_OFFICE /* 77 */:
                        doubleMetaphoneResult.append('M');
                        if (!conditionM0(cleanInput, isSilentStart)) {
                            break;
                        } else {
                            isSilentStart += 2;
                            break;
                        }
                    case Place.TYPE_REAL_ESTATE_AGENCY /* 78 */:
                        doubleMetaphoneResult.append('N');
                        i10 = isSilentStart + 1;
                        if (charAt(cleanInput, i10) != 'N') {
                            isSilentStart = i10;
                            break;
                        } else {
                            isSilentStart += 2;
                            break;
                        }
                    case Place.TYPE_ROOFING_CONTRACTOR /* 80 */:
                        isSilentStart = handleP(cleanInput, doubleMetaphoneResult, isSilentStart);
                        break;
                    case Place.TYPE_RV_PARK /* 81 */:
                        doubleMetaphoneResult.append('K');
                        i10 = isSilentStart + 1;
                        if (charAt(cleanInput, i10) != 'Q') {
                            isSilentStart = i10;
                            break;
                        } else {
                            isSilentStart += 2;
                            break;
                        }
                    case Place.TYPE_SCHOOL /* 82 */:
                        isSilentStart = handleR(cleanInput, doubleMetaphoneResult, isSilentStart, isSlavoGermanic);
                        break;
                    case Place.TYPE_SHOE_STORE /* 83 */:
                        isSilentStart = handleS(cleanInput, doubleMetaphoneResult, isSilentStart, isSlavoGermanic);
                        break;
                    case Place.TYPE_SHOPPING_MALL /* 84 */:
                        isSilentStart = handleT(cleanInput, doubleMetaphoneResult, isSilentStart);
                        break;
                    case Place.TYPE_STADIUM /* 86 */:
                        doubleMetaphoneResult.append('F');
                        i10 = isSilentStart + 1;
                        if (charAt(cleanInput, i10) != 'V') {
                            isSilentStart = i10;
                            break;
                        } else {
                            isSilentStart += 2;
                            break;
                        }
                    case Place.TYPE_STORAGE /* 87 */:
                        isSilentStart = handleW(cleanInput, doubleMetaphoneResult, isSilentStart);
                        break;
                    case Place.TYPE_STORE /* 88 */:
                        isSilentStart = handleX(cleanInput, doubleMetaphoneResult, isSilentStart);
                        break;
                    case Place.TYPE_SYNAGOGUE /* 90 */:
                        isSilentStart = handleZ(cleanInput, doubleMetaphoneResult, isSilentStart, isSlavoGermanic);
                        break;
                }
            } else {
                doubleMetaphoneResult.append('N');
            }
            isSilentStart++;
        }
        return z10 ? doubleMetaphoneResult.getAlternate() : doubleMetaphoneResult.getPrimary();
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return doubleMetaphone(str);
    }

    public boolean isDoubleMetaphoneEqual(String str, String str2, boolean z10) {
        return StringUtils.equals(doubleMetaphone(str, z10), doubleMetaphone(str2, z10));
    }
}
