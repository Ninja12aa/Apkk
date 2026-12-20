package org.apache.commons.codec.language;

import com.google.android.gms.location.places.Place;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class Metaphone implements StringEncoder {
    private static final String FRONTV = "EIY";
    private static final String VARSON = "CSPTG";
    private static final String VOWELS = "AEIOU";
    private int maxCodeLen = 4;

    private boolean isLastChar(int i10, int i11) {
        return i11 + 1 == i10;
    }

    private boolean isNextChar(StringBuilder sb2, int i10, char c10) {
        return i10 >= 0 && i10 < sb2.length() - 1 && sb2.charAt(i10 + 1) == c10;
    }

    private boolean isPreviousChar(StringBuilder sb2, int i10, char c10) {
        return i10 > 0 && i10 < sb2.length() && sb2.charAt(i10 - 1) == c10;
    }

    private boolean isVowel(StringBuilder sb2, int i10) {
        return VOWELS.indexOf(sb2.charAt(i10)) >= 0;
    }

    private boolean regionMatch(StringBuilder sb2, int i10, String str) {
        if (i10 < 0 || (str.length() + i10) - 1 >= sb2.length()) {
            return false;
        }
        return sb2.substring(i10, str.length() + i10).equals(str);
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) {
        if (obj instanceof String) {
            return metaphone((String) obj);
        }
        throw new EncoderException("Parameter supplied to Metaphone encode is not of type java.lang.String");
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    public boolean isMetaphoneEqual(String str, String str2) {
        return metaphone(str).equals(metaphone(str2));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0207, code lost:
    
        if (isNextChar(r2, r5, 'H') != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x021b, code lost:
    
        if (isVowel(r2, 2) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x022b, code lost:
    
        if (isLastChar(r1, r5) != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x022e, code lost:
    
        if (r5 == 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0071, code lost:
    
        if (r1[1] == 'N') goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0078, code lost:
    
        if (r1[1] == 'E') goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00bf, code lost:
    
        if (isVowel(r2, r5 + 1) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0115, code lost:
    
        if (regionMatch(r2, r5, "SIA") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0121, code lost:
    
        if (isNextChar(r2, r5, 'H') != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012a, code lost:
    
        if (isPreviousChar(r2, r5, 'C') != false) goto L122;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String metaphone(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return "";
        }
        if (length == 1) {
            return str.toUpperCase(Locale.ENGLISH);
        }
        char[] charArray = str.toUpperCase(Locale.ENGLISH).toCharArray();
        StringBuilder sb2 = new StringBuilder(40);
        StringBuilder sb3 = new StringBuilder(10);
        int i10 = 0;
        char c10 = charArray[0];
        if (c10 != 'A') {
            if (c10 != 'G' && c10 != 'K' && c10 != 'P') {
                if (c10 == 'W') {
                    char c11 = charArray[1];
                    if (c11 != 'R') {
                        if (c11 == 'H') {
                            sb2.append(charArray, 1, charArray.length - 1);
                            sb2.setCharAt(0, 'W');
                        }
                    }
                    sb2.append(charArray, 1, charArray.length - 1);
                } else if (c10 == 'X') {
                    charArray[0] = 'S';
                }
                sb2.append(charArray);
            }
        }
        int length2 = sb2.length();
        while (sb3.length() < getMaxCodeLen() && i10 < length2) {
            char charAt = sb2.charAt(i10);
            if (charAt == 'C' || !isPreviousChar(sb2, i10, charAt)) {
                switch (charAt) {
                    case Place.TYPE_MUSEUM /* 66 */:
                        if (isPreviousChar(sb2, i10, 'M')) {
                            break;
                        }
                        sb3.append(charAt);
                        break;
                    case Place.TYPE_NIGHT_CLUB /* 67 */:
                        if (!isPreviousChar(sb2, i10, 'S') || isLastChar(length2, i10) || FRONTV.indexOf(sb2.charAt(i10 + 1)) < 0) {
                            if (!regionMatch(sb2, i10, "CIA")) {
                                if (isLastChar(length2, i10) || FRONTV.indexOf(sb2.charAt(i10 + 1)) < 0) {
                                    if (isPreviousChar(sb2, i10, 'S')) {
                                        break;
                                    }
                                    if (isNextChar(sb2, i10, 'H')) {
                                        if (i10 == 0) {
                                            if (length2 >= 3) {
                                                break;
                                            }
                                        }
                                    }
                                    sb3.append('K');
                                    break;
                                }
                                sb3.append('S');
                                break;
                            }
                            sb3.append('X');
                            break;
                        }
                        break;
                    case Place.TYPE_PAINTER /* 68 */:
                        if (!isLastChar(length2, i10 + 1) && isNextChar(sb2, i10, 'G')) {
                            int i11 = i10 + 2;
                            if (FRONTV.indexOf(sb2.charAt(i11)) >= 0) {
                                sb3.append('J');
                                i10 = i11;
                                break;
                            }
                        }
                        sb3.append('T');
                        break;
                    case Place.TYPE_PARKING /* 70 */:
                    case Place.TYPE_PLACE_OF_WORSHIP /* 74 */:
                    case 'L':
                    case Place.TYPE_POST_OFFICE /* 77 */:
                    case Place.TYPE_REAL_ESTATE_AGENCY /* 78 */:
                    case Place.TYPE_SCHOOL /* 82 */:
                        sb3.append(charAt);
                        break;
                    case Place.TYPE_PET_STORE /* 71 */:
                        int i12 = i10 + 1;
                        if ((!isLastChar(length2, i12) || !isNextChar(sb2, i10, 'H')) && ((isLastChar(length2, i12) || !isNextChar(sb2, i10, 'H') || isVowel(sb2, i10 + 2)) && (i10 <= 0 || (!regionMatch(sb2, i10, "GN") && !regionMatch(sb2, i10, "GNED"))))) {
                            boolean isPreviousChar = isPreviousChar(sb2, i10, 'G');
                            if (!isLastChar(length2, i10) && FRONTV.indexOf(sb2.charAt(i12)) >= 0 && !isPreviousChar) {
                                sb3.append('J');
                                break;
                            }
                            sb3.append('K');
                            break;
                        }
                        break;
                    case Place.TYPE_PHARMACY /* 72 */:
                        if (!isLastChar(length2, i10) && ((i10 <= 0 || VARSON.indexOf(sb2.charAt(i10 - 1)) < 0) && isVowel(sb2, i10 + 1))) {
                            sb3.append('H');
                            break;
                        }
                        break;
                    case Place.TYPE_PLUMBER /* 75 */:
                        if (i10 > 0) {
                            break;
                        }
                        sb3.append(charAt);
                        break;
                    case Place.TYPE_RV_PARK /* 81 */:
                        sb3.append('K');
                        break;
                    case Place.TYPE_SHOE_STORE /* 83 */:
                        if (!regionMatch(sb2, i10, "SH")) {
                            if (!regionMatch(sb2, i10, "SIO")) {
                                break;
                            }
                        }
                        sb3.append('X');
                        break;
                    case Place.TYPE_SHOPPING_MALL /* 84 */:
                        if (!regionMatch(sb2, i10, "TIA") && !regionMatch(sb2, i10, "TIO")) {
                            if (!regionMatch(sb2, i10, "TCH")) {
                                if (regionMatch(sb2, i10, "TH")) {
                                    sb3.append(PolyshapeWriter.KEY_POINT);
                                    break;
                                }
                                sb3.append('T');
                                break;
                            }
                        }
                        sb3.append('X');
                        break;
                    case Place.TYPE_STADIUM /* 86 */:
                        sb3.append('F');
                        break;
                    case Place.TYPE_STORAGE /* 87 */:
                    case Place.TYPE_SUBWAY_STATION /* 89 */:
                        if (!isLastChar(length2, i10)) {
                            break;
                        }
                        break;
                    case Place.TYPE_STORE /* 88 */:
                        sb3.append('K');
                        sb3.append('S');
                        break;
                    case Place.TYPE_SYNAGOGUE /* 90 */:
                        sb3.append('S');
                        break;
                }
                i10++;
            } else {
                i10++;
            }
            if (sb3.length() > getMaxCodeLen()) {
                sb3.setLength(getMaxCodeLen());
            }
        }
        return sb3.toString();
    }

    public void setMaxCodeLen(int i10) {
        this.maxCodeLen = i10;
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return metaphone(str);
    }
}
