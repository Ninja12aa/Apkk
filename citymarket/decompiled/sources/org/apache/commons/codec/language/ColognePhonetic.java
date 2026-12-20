package org.apache.commons.codec.language;

import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class ColognePhonetic implements StringEncoder {
    private static final char[] AEIJOUY = {'A', 'E', 'I', 'J', 'O', 'U', 'Y'};
    private static final char[] SCZ = {'S', 'C', 'Z'};
    private static final char[] WFPV = {'W', 'F', 'P', 'V'};
    private static final char[] GKQ = {'G', 'K', 'Q'};
    private static final char[] CKQ = {'C', 'K', 'Q'};
    private static final char[] AHKLOQRUX = {'A', 'H', 'K', 'L', 'O', 'Q', 'R', 'U', 'X'};
    private static final char[] SZ = {'S', 'Z'};
    private static final char[] AHOUKQX = {'A', 'H', 'O', 'U', 'K', 'Q', 'X'};
    private static final char[] TDX = {'T', 'D', 'X'};

    private abstract class CologneBuffer {
        protected final char[] data;
        protected int length;

        public CologneBuffer(int i10) {
            this.length = 0;
            this.data = new char[i10];
            this.length = 0;
        }

        protected abstract char[] copyData(int i10, int i11);

        public int length() {
            return this.length;
        }

        public String toString() {
            return new String(copyData(0, this.length));
        }

        public CologneBuffer(char[] cArr) {
            this.length = 0;
            this.data = cArr;
            this.length = cArr.length;
        }
    }

    private class CologneInputBuffer extends CologneBuffer {
        public CologneInputBuffer(char[] cArr) {
            super(cArr);
        }

        public void addLeft(char c10) {
            this.length++;
            this.data[getNextPos()] = c10;
        }

        @Override // org.apache.commons.codec.language.ColognePhonetic.CologneBuffer
        protected char[] copyData(int i10, int i11) {
            char[] cArr = new char[i11];
            char[] cArr2 = this.data;
            System.arraycopy(cArr2, (cArr2.length - this.length) + i10, cArr, 0, i11);
            return cArr;
        }

        public char getNextChar() {
            return this.data[getNextPos()];
        }

        protected int getNextPos() {
            return this.data.length - this.length;
        }

        public char removeNext() {
            this.length--;
            return getNextChar();
        }
    }

    private class CologneOutputBuffer extends CologneBuffer {
        public CologneOutputBuffer(int i10) {
            super(i10);
        }

        public void addRight(char c10) {
            char[] cArr = this.data;
            int i10 = this.length;
            cArr[i10] = c10;
            this.length = i10 + 1;
        }

        @Override // org.apache.commons.codec.language.ColognePhonetic.CologneBuffer
        protected char[] copyData(int i10, int i11) {
            char[] cArr = new char[i11];
            System.arraycopy(this.data, i10, cArr, 0, i11);
            return cArr;
        }
    }

    private static boolean arrayContains(char[] cArr, char c10) {
        for (char c11 : cArr) {
            if (c11 == c10) {
                return true;
            }
        }
        return false;
    }

    private char[] preprocess(String str) {
        char[] charArray = str.toUpperCase(Locale.GERMAN).toCharArray();
        for (int i10 = 0; i10 < charArray.length; i10++) {
            char c10 = charArray[i10];
            if (c10 == 196) {
                charArray[i10] = 'A';
            } else if (c10 == 214) {
                charArray[i10] = 'O';
            } else if (c10 == 220) {
                charArray[i10] = 'U';
            }
        }
        return charArray;
    }

    public String colognePhonetic(String str) {
        char c10;
        if (str == null) {
            return null;
        }
        CologneInputBuffer cologneInputBuffer = new CologneInputBuffer(preprocess(str));
        CologneOutputBuffer cologneOutputBuffer = new CologneOutputBuffer(cologneInputBuffer.length() * 2);
        char c11 = Soundex.SILENT_MARKER;
        char c12 = '/';
        while (cologneInputBuffer.length() > 0) {
            char removeNext = cologneInputBuffer.removeNext();
            char nextChar = cologneInputBuffer.length() > 0 ? cologneInputBuffer.getNextChar() : Soundex.SILENT_MARKER;
            if (removeNext != 'H' && removeNext >= 'A' && removeNext <= 'Z') {
                if (arrayContains(AEIJOUY, removeNext)) {
                    c10 = PolyshapeWriter.KEY_POINT;
                } else if (removeNext == 'B' || (removeNext == 'P' && nextChar != 'H')) {
                    c10 = PolyshapeWriter.KEY_LINE;
                } else if ((removeNext == 'D' || removeNext == 'T') && !arrayContains(SCZ, nextChar)) {
                    c10 = PolyshapeWriter.KEY_POLYGON;
                } else if (arrayContains(WFPV, removeNext)) {
                    c10 = PolyshapeWriter.KEY_MULTIPOINT;
                } else {
                    if (!arrayContains(GKQ, removeNext)) {
                        if (removeNext != 'X' || arrayContains(CKQ, c11)) {
                            if (removeNext != 'S' && removeNext != 'Z') {
                                if (removeNext == 'C') {
                                    if (c12 != '/') {
                                    }
                                } else if (!arrayContains(TDX, removeNext)) {
                                    c10 = removeNext == 'R' ? '7' : removeNext == 'L' ? PolyshapeWriter.KEY_BOX : (removeNext == 'M' || removeNext == 'N') ? '6' : removeNext;
                                }
                            }
                            c10 = '8';
                        } else {
                            cologneInputBuffer.addLeft('S');
                        }
                    }
                    c10 = PolyshapeWriter.KEY_CIRCLE;
                }
                if (c10 != '-' && ((c12 != c10 && (c10 != '0' || c12 == '/')) || c10 < '0' || c10 > '8')) {
                    cologneOutputBuffer.addRight(c10);
                }
                c12 = c10;
                c11 = removeNext;
            }
        }
        return cologneOutputBuffer.toString();
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) {
        if (obj instanceof String) {
            return encode((String) obj);
        }
        throw new EncoderException("This method's parameter was expected to be of the type " + String.class.getName() + ". But actually it was of the type " + obj.getClass().getName() + ".");
    }

    public boolean isEncodeEqual(String str, String str2) {
        return colognePhonetic(str).equals(colognePhonetic(str2));
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return colognePhonetic(str);
    }
}
