package org.apache.tika.detect;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.io.CharArrayWriter;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public class MagicDetector implements Detector {
    private final boolean isRegex;
    private final boolean isStringIgnoreCase;
    private final int length;
    private final byte[] mask;
    private final int offsetRangeBegin;
    private final int offsetRangeEnd;
    private final byte[] pattern;
    private final int patternLength;
    private final MediaType type;

    public MagicDetector(MediaType mediaType, byte[] bArr) {
        this(mediaType, bArr, 0);
    }

    private static byte[] decodeString(String str, String str2) {
        int i9 = 0;
        if (str.startsWith("0x")) {
            int length = (str.length() - 2) / 2;
            byte[] bArr = new byte[length];
            while (i9 < length) {
                int i10 = i9 * 2;
                bArr[i9] = (byte) Integer.parseInt(str.substring(i10 + 2, i10 + 4), 16);
                i9++;
            }
            return bArr;
        }
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        int i11 = 0;
        while (i11 < str.length()) {
            if (str.charAt(i11) == '\\') {
                int i12 = i11 + 1;
                if (str.charAt(i12) == '\\') {
                    charArrayWriter.write(92);
                } else if (str.charAt(i12) == 'x') {
                    charArrayWriter.write(Integer.parseInt(str.substring(i11 + 2, i11 + 4), 16));
                    i11 += 3;
                } else if (str.charAt(i12) == 'r') {
                    charArrayWriter.write(13);
                } else if (str.charAt(i12) == 'n') {
                    charArrayWriter.write(10);
                } else {
                    int i13 = i12;
                    while (i13 < i11 + 4 && i13 < str.length() && Character.isDigit(str.charAt(i13))) {
                        i13++;
                    }
                    charArrayWriter.write(Short.decode("0" + str.substring(i12, i13)).byteValue());
                    i11 = i13 + (-1);
                }
                i11 = i12;
            } else {
                charArrayWriter.write(str.charAt(i11));
            }
            i11++;
        }
        char[] charArray = charArrayWriter.toCharArray();
        if ("unicodeLE".equals(str2)) {
            byte[] bArr2 = new byte[charArray.length * 2];
            while (i9 < charArray.length) {
                int i14 = i9 * 2;
                char c3 = charArray[i9];
                bArr2[i14] = (byte) (c3 & 255);
                bArr2[i14 + 1] = (byte) (c3 >> '\b');
                i9++;
            }
            return bArr2;
        }
        if (!"unicodeBE".equals(str2)) {
            int length2 = charArray.length;
            byte[] bArr3 = new byte[length2];
            while (i9 < length2) {
                bArr3[i9] = (byte) charArray[i9];
                i9++;
            }
            return bArr3;
        }
        byte[] bArr4 = new byte[charArray.length * 2];
        while (i9 < charArray.length) {
            int i15 = i9 * 2;
            char c9 = charArray[i9];
            bArr4[i15] = (byte) (c9 >> '\b');
            bArr4[i15 + 1] = (byte) (c9 & 255);
            i9++;
        }
        return bArr4;
    }

    private static byte[] decodeValue(String str, String str2) {
        String str3;
        int i9;
        char c3;
        if (str == null || str2 == null) {
            return null;
        }
        if (str.startsWith("0x")) {
            str3 = str.substring(2);
            i9 = 16;
        } else {
            str3 = str;
            i9 = 8;
        }
        char c9 = 65535;
        switch (str2.hashCode()) {
            case -1211485747:
                c3 = 0;
                if (str2.equals("host16")) {
                    c9 = 0;
                    break;
                }
                break;
            case -1211485689:
                c3 = 0;
                if (str2.equals("host32")) {
                    c9 = 1;
                    break;
                }
                break;
            case -944685088:
                c3 = 0;
                if (str2.equals("unicodeBE")) {
                    c9 = 2;
                    break;
                }
                break;
            case -944684778:
                c3 = 0;
                if (str2.equals("unicodeLE")) {
                    c9 = 3;
                    break;
                }
                break;
            case -891985903:
                c3 = 0;
                if (str2.equals("string")) {
                    c9 = 4;
                    break;
                }
                break;
            case -548372781:
                c3 = 0;
                if (str2.equals("stringignorecase")) {
                    c9 = 5;
                    break;
                }
                break;
            case 3039496:
                c3 = 0;
                if (str2.equals("byte")) {
                    c9 = 6;
                    break;
                }
                break;
            case 93733669:
                c3 = 0;
                if (str2.equals("big16")) {
                    c9 = 7;
                    break;
                }
                break;
            case 93733727:
                c3 = 0;
                if (str2.equals("big32")) {
                    c9 = '\b';
                    break;
                }
                break;
            case 108392519:
                c3 = 0;
                if (str2.equals("regex")) {
                    c9 = '\t';
                    break;
                }
                break;
            case 1374987163:
                c3 = 0;
                if (str2.equals("little16")) {
                    c9 = '\n';
                    break;
                }
                break;
            case 1374987221:
                c3 = 0;
                if (str2.equals("little32")) {
                    c9 = 11;
                    break;
                }
                break;
            default:
                c3 = 0;
                break;
        }
        switch (c9) {
            case 0:
            case '\n':
                int parseInt = Integer.parseInt(str3, i9);
                byte[] bArr = new byte[2];
                bArr[c3] = (byte) (parseInt & 255);
                bArr[1] = (byte) (parseInt >> 8);
                return bArr;
            case 1:
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                long parseLong = Long.parseLong(str3, i9);
                byte[] bArr2 = new byte[4];
                bArr2[c3] = (byte) (parseLong & 255);
                bArr2[1] = (byte) ((parseLong & 65280) >> 8);
                bArr2[2] = (byte) ((parseLong & 16711680) >> 16);
                bArr2[3] = (byte) ((parseLong & (-16777216)) >> 24);
                return bArr2;
            case 2:
            case 3:
            case 4:
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return decodeString(str, str2);
            case 5:
                return decodeString(str.toLowerCase(Locale.ROOT), str2);
            case 6:
                return str3.getBytes(StandardCharsets.UTF_8);
            case 7:
                int parseInt2 = Integer.parseInt(str3, i9);
                byte[] bArr3 = new byte[2];
                bArr3[c3] = (byte) (parseInt2 >> 8);
                bArr3[1] = (byte) (parseInt2 & 255);
                return bArr3;
            case '\b':
                long parseLong2 = Long.parseLong(str3, i9);
                byte[] bArr4 = new byte[4];
                bArr4[c3] = (byte) ((parseLong2 & (-16777216)) >> 24);
                bArr4[1] = (byte) ((parseLong2 & 16711680) >> 16);
                bArr4[2] = (byte) ((parseLong2 & 65280) >> 8);
                bArr4[3] = (byte) (parseLong2 & 255);
                return bArr4;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MagicDetector parse(MediaType mediaType, String str, String str2, String str3, String str4) {
        int i9;
        int i10;
        int i11 = 0;
        if (str2 != null) {
            int indexOf = str2.indexOf(58);
            if (indexOf != -1) {
                int parseInt = Integer.parseInt(str2.substring(0, indexOf));
                i10 = Integer.parseInt(str2.substring(indexOf + 1));
                i9 = parseInt;
                return new MagicDetector(mediaType, decodeValue(str3, str), str4 == null ? decodeValue(str4, str) : null, str.equals("regex"), str.equals("stringignorecase"), i9, i10);
            }
            i11 = Integer.parseInt(str2);
        }
        i9 = i11;
        i10 = i9;
        return new MagicDetector(mediaType, decodeValue(str3, str), str4 == null ? decodeValue(str4, str) : null, str.equals("regex"), str.equals("stringignorecase"), i9, i10);
    }

    @Override // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream, Metadata metadata) {
        if (inputStream == null) {
            return MediaType.OCTET_STREAM;
        }
        inputStream.mark(this.offsetRangeEnd + this.length);
        int i9 = 0;
        while (true) {
            try {
                int i10 = this.offsetRangeBegin;
                if (i9 >= i10) {
                    int i11 = (this.offsetRangeEnd - i10) + this.length;
                    byte[] bArr = new byte[i11];
                    int read = inputStream.read(bArr);
                    if (read > 0) {
                        i9 += read;
                    }
                    while (read != -1 && i9 < this.offsetRangeEnd + this.length) {
                        int i12 = i9 - this.offsetRangeBegin;
                        read = inputStream.read(bArr, i12, i11 - i12);
                        if (read > 0) {
                            i9 += read;
                        }
                    }
                    if (this.isRegex) {
                        Matcher matcher = Pattern.compile(new String(this.pattern, StandardCharsets.UTF_8), this.isStringIgnoreCase ? 2 : 0).matcher(StandardCharsets.ISO_8859_1.decode(ByteBuffer.wrap(bArr)));
                        for (int i13 = 0; i13 <= this.offsetRangeEnd - this.offsetRangeBegin; i13++) {
                            matcher.region(i13, this.length + i13);
                            if (matcher.lookingAt()) {
                                return this.type;
                            }
                        }
                    } else {
                        if (i9 < this.offsetRangeBegin + this.length) {
                            return MediaType.OCTET_STREAM;
                        }
                        for (int i14 = 0; i14 <= this.offsetRangeEnd - this.offsetRangeBegin; i14++) {
                            boolean z8 = true;
                            for (int i15 = 0; z8 && i15 < this.length; i15++) {
                                int i16 = bArr[i14 + i15] & this.mask[i15];
                                if (this.isStringIgnoreCase) {
                                    i16 = Character.toLowerCase(i16);
                                }
                                z8 = i16 == this.pattern[i15];
                            }
                            if (z8) {
                                return this.type;
                            }
                        }
                    }
                    return MediaType.OCTET_STREAM;
                }
                long skip = inputStream.skip(i10 - i9);
                if (skip > 0) {
                    i9 = (int) (i9 + skip);
                } else {
                    if (inputStream.read() == -1) {
                        return MediaType.OCTET_STREAM;
                    }
                    i9++;
                }
            } finally {
                inputStream.reset();
            }
        }
    }

    public int getLength() {
        return this.patternLength;
    }

    public String toString() {
        MediaType mediaType = this.type;
        byte[] bArr = this.pattern;
        return "Magic Detection for " + mediaType + " looking for " + bArr.length + " bytes = " + Arrays.toString(bArr) + " mask = " + Arrays.toString(this.mask);
    }

    public MagicDetector(MediaType mediaType, byte[] bArr, int i9) {
        this(mediaType, bArr, null, i9, i9);
    }

    public MagicDetector(MediaType mediaType, byte[] bArr, byte[] bArr2, int i9, int i10) {
        this(mediaType, bArr, bArr2, false, i9, i10);
    }

    public MagicDetector(MediaType mediaType, byte[] bArr, byte[] bArr2, boolean z8, int i9, int i10) {
        this(mediaType, bArr, bArr2, z8, false, i9, i10);
    }

    public MagicDetector(MediaType mediaType, byte[] bArr, byte[] bArr2, boolean z8, boolean z9, int i9, int i10) {
        if (mediaType == null) {
            throw new IllegalArgumentException("Matching media type is null");
        }
        if (bArr == null) {
            throw new IllegalArgumentException("Magic match pattern is null");
        }
        if (i9 >= 0 && i10 >= i9) {
            this.type = mediaType;
            this.isRegex = z8;
            this.isStringIgnoreCase = z9;
            int max = Math.max(bArr.length, bArr2 != null ? bArr2.length : 0);
            this.patternLength = max;
            if (z8) {
                this.length = 8192;
            } else {
                this.length = max;
            }
            this.mask = new byte[max];
            this.pattern = new byte[max];
            for (int i11 = 0; i11 < this.patternLength; i11++) {
                if (bArr2 != null && i11 < bArr2.length) {
                    this.mask[i11] = bArr2[i11];
                } else {
                    this.mask[i11] = -1;
                }
                if (i11 < bArr.length) {
                    this.pattern[i11] = (byte) (bArr[i11] & this.mask[i11]);
                } else {
                    this.pattern[i11] = 0;
                }
            }
            this.offsetRangeBegin = i9;
            this.offsetRangeEnd = i10;
            return;
        }
        throw new IllegalArgumentException(AbstractC1330t.b("Invalid offset range: [", i9, ",", i10, "]"));
    }
}
