package com.fasterxml.jackson.core.json.async;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.async.ByteArrayFeeder;
import com.fasterxml.jackson.core.base.GeneratorBase;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.io.CharTypes;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.fasterxml.jackson.core.util.VersionUtil;
import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.primitives.UnsignedBytes;
import com.google.maps.android.BuildConfig;
import com.medallia.digital.mobilesdk.j3;
import java.io.OutputStream;
import org.apache.commons.codec.language.Soundex;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public class NonBlockingJsonParser extends NonBlockingJsonParserBase implements ByteArrayFeeder {
    protected byte[] _inputBuffer;
    protected int _origBufferLen;
    private static final int FEAT_MASK_TRAILING_COMMA = JsonParser.Feature.ALLOW_TRAILING_COMMA.getMask();
    private static final int FEAT_MASK_LEADING_ZEROS = JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS.getMask();
    private static final int FEAT_MASK_ALLOW_MISSING = JsonParser.Feature.ALLOW_MISSING_VALUES.getMask();
    private static final int FEAT_MASK_ALLOW_SINGLE_QUOTES = JsonParser.Feature.ALLOW_SINGLE_QUOTES.getMask();
    private static final int FEAT_MASK_ALLOW_UNQUOTED_NAMES = JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES.getMask();
    private static final int FEAT_MASK_ALLOW_JAVA_COMMENTS = JsonParser.Feature.ALLOW_COMMENTS.getMask();
    private static final int FEAT_MASK_ALLOW_YAML_COMMENTS = JsonParser.Feature.ALLOW_YAML_COMMENTS.getMask();
    private static final int[] _icUTF8 = CharTypes.getInputCodeUtf8();
    protected static final int[] _icLatin1 = CharTypes.getInputCodeLatin1();

    public NonBlockingJsonParser(IOContext iOContext, int i10, ByteQuadsCanonicalizer byteQuadsCanonicalizer) {
        super(iOContext, i10, byteQuadsCanonicalizer);
        this._inputBuffer = ParserMinimalBase.NO_BYTES;
    }

    private final int _decodeCharEscape() {
        return this._inputEnd - this._inputPtr < 5 ? _decodeSplitEscaped(0, -1) : _decodeFastCharEscape();
    }

    private final int _decodeFastCharEscape() {
        byte[] bArr = this._inputBuffer;
        int i10 = this._inputPtr;
        int i11 = i10 + 1;
        this._inputPtr = i11;
        byte b10 = bArr[i10];
        if (b10 == 34 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return 8;
        }
        if (b10 == 102) {
            return 12;
        }
        if (b10 == 110) {
            return 10;
        }
        if (b10 == 114) {
            return 13;
        }
        if (b10 == 116) {
            return 9;
        }
        if (b10 != 117) {
            return _handleUnrecognizedCharacterEscape((char) b10);
        }
        this._inputPtr = i10 + 2;
        byte b11 = bArr[i11];
        int charToHex = CharTypes.charToHex(b11);
        if (charToHex >= 0) {
            byte[] bArr2 = this._inputBuffer;
            int i12 = this._inputPtr;
            this._inputPtr = i12 + 1;
            b11 = bArr2[i12];
            int charToHex2 = CharTypes.charToHex(b11);
            if (charToHex2 >= 0) {
                int i13 = (charToHex << 4) | charToHex2;
                byte[] bArr3 = this._inputBuffer;
                int i14 = this._inputPtr;
                this._inputPtr = i14 + 1;
                byte b12 = bArr3[i14];
                int charToHex3 = CharTypes.charToHex(b12);
                if (charToHex3 >= 0) {
                    int i15 = (i13 << 4) | charToHex3;
                    byte[] bArr4 = this._inputBuffer;
                    int i16 = this._inputPtr;
                    this._inputPtr = i16 + 1;
                    b12 = bArr4[i16];
                    int charToHex4 = CharTypes.charToHex(b12);
                    if (charToHex4 >= 0) {
                        return (i15 << 4) | charToHex4;
                    }
                }
                b11 = b12;
            }
        }
        _reportUnexpectedChar(b11 & UnsignedBytes.MAX_VALUE, "expected a hex-digit for character escape sequence");
        return -1;
    }

    private int _decodeSplitEscaped(int i10, int i11) {
        int i12 = this._inputPtr;
        int i13 = this._inputEnd;
        if (i12 >= i13) {
            this._quoted32 = i10;
            this._quotedDigits = i11;
            return -1;
        }
        byte[] bArr = this._inputBuffer;
        int i14 = i12 + 1;
        this._inputPtr = i14;
        byte b10 = bArr[i12];
        if (i11 == -1) {
            if (b10 == 34 || b10 == 47 || b10 == 92) {
                return b10;
            }
            if (b10 == 98) {
                return 8;
            }
            if (b10 == 102) {
                return 12;
            }
            if (b10 == 110) {
                return 10;
            }
            if (b10 == 114) {
                return 13;
            }
            if (b10 == 116) {
                return 9;
            }
            if (b10 != 117) {
                return _handleUnrecognizedCharacterEscape((char) b10);
            }
            i11 = 0;
            if (i14 >= i13) {
                this._quotedDigits = 0;
                this._quoted32 = 0;
                return -1;
            }
            this._inputPtr = i12 + 2;
            b10 = bArr[i14];
        }
        int i15 = b10 & UnsignedBytes.MAX_VALUE;
        while (true) {
            int charToHex = CharTypes.charToHex(i15);
            if (charToHex < 0) {
                _reportUnexpectedChar(i15 & j3.f23711c, "expected a hex-digit for character escape sequence");
            }
            i10 = (i10 << 4) | charToHex;
            i11++;
            if (i11 == 4) {
                return i10;
            }
            int i16 = this._inputPtr;
            if (i16 >= this._inputEnd) {
                this._quotedDigits = i11;
                this._quoted32 = i10;
                return -1;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i16 + 1;
            i15 = bArr2[i16] & UnsignedBytes.MAX_VALUE;
        }
    }

    private final boolean _decodeSplitMultiByte(int i10, int i11, boolean z10) {
        if (i11 == 1) {
            i10 = _decodeSplitEscaped(0, -1);
            if (i10 < 0) {
                this._minorState = 41;
                return false;
            }
        } else if (i11 != 2) {
            if (i11 == 3) {
                int i12 = i10 & 15;
                if (z10) {
                    byte[] bArr = this._inputBuffer;
                    int i13 = this._inputPtr;
                    this._inputPtr = i13 + 1;
                    return _decodeSplitUTF8_3(i12, 1, bArr[i13]);
                }
                this._minorState = 43;
                this._pending32 = i12;
                this._pendingBytes = 1;
                return false;
            }
            if (i11 == 4) {
                int i14 = i10 & 7;
                if (z10) {
                    byte[] bArr2 = this._inputBuffer;
                    int i15 = this._inputPtr;
                    this._inputPtr = i15 + 1;
                    return _decodeSplitUTF8_4(i14, 1, bArr2[i15]);
                }
                this._pending32 = i14;
                this._pendingBytes = 1;
                this._minorState = 44;
                return false;
            }
            if (i10 < 32) {
                _throwUnquotedSpace(i10, "string value");
            } else {
                _reportInvalidChar(i10);
            }
        } else {
            if (!z10) {
                this._minorState = 42;
                this._pending32 = i10;
                return false;
            }
            byte[] bArr3 = this._inputBuffer;
            int i16 = this._inputPtr;
            this._inputPtr = i16 + 1;
            i10 = _decodeUTF8_2(i10, bArr3[i16]);
        }
        this._textBuffer.append((char) i10);
        return true;
    }

    private final boolean _decodeSplitUTF8_3(int i10, int i11, int i12) {
        if (i11 == 1) {
            if ((i12 & 192) != 128) {
                _reportInvalidOther(i12 & j3.f23711c, this._inputPtr);
            }
            i10 = (i10 << 6) | (i12 & 63);
            int i13 = this._inputPtr;
            if (i13 >= this._inputEnd) {
                this._minorState = 43;
                this._pending32 = i10;
                this._pendingBytes = 2;
                return false;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i13 + 1;
            i12 = bArr[i13];
        }
        if ((i12 & 192) != 128) {
            _reportInvalidOther(i12 & j3.f23711c, this._inputPtr);
        }
        this._textBuffer.append((char) ((i10 << 6) | (i12 & 63)));
        return true;
    }

    private final boolean _decodeSplitUTF8_4(int i10, int i11, int i12) {
        if (i11 == 1) {
            if ((i12 & 192) != 128) {
                _reportInvalidOther(i12 & j3.f23711c, this._inputPtr);
            }
            i10 = (i10 << 6) | (i12 & 63);
            int i13 = this._inputPtr;
            if (i13 >= this._inputEnd) {
                this._minorState = 44;
                this._pending32 = i10;
                this._pendingBytes = 2;
                return false;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i13 + 1;
            i12 = bArr[i13];
            i11 = 2;
        }
        if (i11 == 2) {
            if ((i12 & 192) != 128) {
                _reportInvalidOther(i12 & j3.f23711c, this._inputPtr);
            }
            i10 = (i10 << 6) | (i12 & 63);
            int i14 = this._inputPtr;
            if (i14 >= this._inputEnd) {
                this._minorState = 44;
                this._pending32 = i10;
                this._pendingBytes = 3;
                return false;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i14 + 1;
            i12 = bArr2[i14];
        }
        if ((i12 & 192) != 128) {
            _reportInvalidOther(i12 & j3.f23711c, this._inputPtr);
        }
        int i15 = ((i10 << 6) | (i12 & 63)) - 65536;
        this._textBuffer.append((char) ((i15 >> 10) | GeneratorBase.SURR1_FIRST));
        this._textBuffer.append((char) ((i15 & Place.TYPE_SUBLOCALITY_LEVEL_1) | GeneratorBase.SURR2_FIRST));
        return true;
    }

    private final int _decodeUTF8_2(int i10, int i11) {
        if ((i11 & 192) != 128) {
            _reportInvalidOther(i11 & j3.f23711c, this._inputPtr);
        }
        return ((i10 & 31) << 6) | (i11 & 63);
    }

    private final int _decodeUTF8_3(int i10, int i11, int i12) {
        int i13 = i10 & 15;
        if ((i11 & 192) != 128) {
            _reportInvalidOther(i11 & j3.f23711c, this._inputPtr);
        }
        int i14 = (i13 << 6) | (i11 & 63);
        if ((i12 & 192) != 128) {
            _reportInvalidOther(i12 & j3.f23711c, this._inputPtr);
        }
        return (i14 << 6) | (i12 & 63);
    }

    private final int _decodeUTF8_4(int i10, int i11, int i12, int i13) {
        if ((i11 & 192) != 128) {
            _reportInvalidOther(i11 & j3.f23711c, this._inputPtr);
        }
        int i14 = ((i10 & 7) << 6) | (i11 & 63);
        if ((i12 & 192) != 128) {
            _reportInvalidOther(i12 & j3.f23711c, this._inputPtr);
        }
        int i15 = (i14 << 6) | (i12 & 63);
        if ((i13 & 192) != 128) {
            _reportInvalidOther(i13 & j3.f23711c, this._inputPtr);
        }
        return ((i15 << 6) | (i13 & 63)) - 65536;
    }

    private final String _fastParseName() {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i10 = this._inputPtr;
        int i11 = i10 + 1;
        int i12 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        if (iArr[i12] != 0) {
            if (i12 != 34) {
                return null;
            }
            this._inputPtr = i11;
            return "";
        }
        int i13 = i10 + 2;
        int i14 = bArr[i11] & UnsignedBytes.MAX_VALUE;
        if (iArr[i14] != 0) {
            if (i14 != 34) {
                return null;
            }
            this._inputPtr = i13;
            return _findName(i12, 1);
        }
        int i15 = i14 | (i12 << 8);
        int i16 = i10 + 3;
        int i17 = bArr[i13] & UnsignedBytes.MAX_VALUE;
        if (iArr[i17] != 0) {
            if (i17 != 34) {
                return null;
            }
            this._inputPtr = i16;
            return _findName(i15, 2);
        }
        int i18 = (i15 << 8) | i17;
        int i19 = i10 + 4;
        int i20 = bArr[i16] & UnsignedBytes.MAX_VALUE;
        if (iArr[i20] != 0) {
            if (i20 != 34) {
                return null;
            }
            this._inputPtr = i19;
            return _findName(i18, 3);
        }
        int i21 = (i18 << 8) | i20;
        int i22 = i10 + 5;
        int i23 = bArr[i19] & UnsignedBytes.MAX_VALUE;
        if (iArr[i23] == 0) {
            this._quad1 = i21;
            return _parseMediumName(i22, i23);
        }
        if (i23 != 34) {
            return null;
        }
        this._inputPtr = i22;
        return _findName(i21, 4);
    }

    private JsonToken _finishAposName(int i10, int i11, int i12) {
        int[] iArr = this._quadBuffer;
        int[] iArr2 = _icLatin1;
        while (true) {
            int i13 = this._inputPtr;
            if (i13 >= this._inputEnd) {
                this._quadLength = i10;
                this._pending32 = i11;
                this._pendingBytes = i12;
                this._minorState = 9;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i13 + 1;
            int i14 = bArr[i13] & UnsignedBytes.MAX_VALUE;
            if (i14 == 39) {
                if (i12 > 0) {
                    if (i10 >= iArr.length) {
                        iArr = ParserBase.growArrayBy(iArr, iArr.length);
                        this._quadBuffer = iArr;
                    }
                    iArr[i10] = NonBlockingJsonParserBase._padLastQuad(i11, i12);
                    i10++;
                } else if (i10 == 0) {
                    return _fieldComplete("");
                }
                String findName = this._symbols.findName(iArr, i10);
                if (findName == null) {
                    findName = _addName(iArr, i10, i12);
                }
                return _fieldComplete(findName);
            }
            if (i14 != 34 && iArr2[i14] != 0) {
                if (i14 != 92) {
                    _throwUnquotedSpace(i14, AppMeasurementSdk.ConditionalUserProperty.NAME);
                } else {
                    i14 = _decodeCharEscape();
                    if (i14 < 0) {
                        this._minorState = 8;
                        this._minorStateAfterSplit = 9;
                        this._quadLength = i10;
                        this._pending32 = i11;
                        this._pendingBytes = i12;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (i14 > 127) {
                    int i15 = 0;
                    if (i12 >= 4) {
                        if (i10 >= iArr.length) {
                            iArr = ParserBase.growArrayBy(iArr, iArr.length);
                            this._quadBuffer = iArr;
                        }
                        iArr[i10] = i11;
                        i10++;
                        i11 = 0;
                        i12 = 0;
                    }
                    int i16 = i11 << 8;
                    if (i14 < 2048) {
                        i11 = i16 | (i14 >> 6) | 192;
                        i12++;
                    } else {
                        int i17 = i16 | (i14 >> 12) | 224;
                        int i18 = i12 + 1;
                        if (i18 >= 4) {
                            if (i10 >= iArr.length) {
                                iArr = ParserBase.growArrayBy(iArr, iArr.length);
                                this._quadBuffer = iArr;
                            }
                            iArr[i10] = i17;
                            i10++;
                            i18 = 0;
                        } else {
                            i15 = i17;
                        }
                        i11 = (i15 << 8) | ((i14 >> 6) & 63) | 128;
                        i12 = i18 + 1;
                    }
                    i14 = (i14 & 63) | 128;
                }
            }
            if (i12 < 4) {
                i12++;
                i11 = (i11 << 8) | i14;
            } else {
                if (i10 >= iArr.length) {
                    iArr = ParserBase.growArrayBy(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                iArr[i10] = i11;
                i10++;
                i11 = i14;
                i12 = 1;
            }
        }
    }

    private final JsonToken _finishAposString() {
        int[] iArr = _icUTF8;
        byte[] bArr = this._inputBuffer;
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int i10 = this._inputPtr;
        int i11 = this._inputEnd - 5;
        while (i10 < this._inputEnd) {
            int i12 = 0;
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            int min = Math.min(this._inputEnd, (bufferWithoutReset.length - currentSegmentSize) + i10);
            while (true) {
                if (i10 < min) {
                    int i13 = i10 + 1;
                    int i14 = bArr[i10] & UnsignedBytes.MAX_VALUE;
                    int i15 = iArr[i14];
                    if (i15 == 0 || i14 == 34) {
                        if (i14 == 39) {
                            this._inputPtr = i13;
                            this._textBuffer.setCurrentLength(currentSegmentSize);
                            return _valueComplete(JsonToken.VALUE_STRING);
                        }
                        bufferWithoutReset[currentSegmentSize] = (char) i14;
                        currentSegmentSize++;
                        i10 = i13;
                    } else if (i13 >= i11) {
                        this._inputPtr = i13;
                        this._textBuffer.setCurrentLength(currentSegmentSize);
                        if (!_decodeSplitMultiByte(i14, iArr[i14], i13 < this._inputEnd)) {
                            this._minorStateAfterSplit = 45;
                            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                            this._currToken = jsonToken;
                            return jsonToken;
                        }
                        bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
                        currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                        i10 = this._inputPtr;
                    } else {
                        if (i15 == 1) {
                            this._inputPtr = i13;
                            i14 = _decodeFastCharEscape();
                            i10 = this._inputPtr;
                        } else if (i15 == 2) {
                            i10 += 2;
                            i14 = _decodeUTF8_2(i14, this._inputBuffer[i13]);
                        } else if (i15 == 3) {
                            byte[] bArr2 = this._inputBuffer;
                            int i16 = i10 + 2;
                            i10 += 3;
                            i14 = _decodeUTF8_3(i14, bArr2[i13], bArr2[i16]);
                        } else if (i15 != 4) {
                            if (i14 < 32) {
                                _throwUnquotedSpace(i14, "string value");
                            } else {
                                _reportInvalidChar(i14);
                            }
                            i10 = i13;
                        } else {
                            byte[] bArr3 = this._inputBuffer;
                            byte b10 = bArr3[i13];
                            int i17 = i10 + 3;
                            byte b11 = bArr3[i10 + 2];
                            i10 += 4;
                            int _decodeUTF8_4 = _decodeUTF8_4(i14, b10, b11, bArr3[i17]);
                            int i18 = currentSegmentSize + 1;
                            bufferWithoutReset[currentSegmentSize] = (char) ((_decodeUTF8_4 >> 10) | GeneratorBase.SURR1_FIRST);
                            if (i18 >= bufferWithoutReset.length) {
                                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                                currentSegmentSize = 0;
                            } else {
                                currentSegmentSize = i18;
                            }
                            i14 = (_decodeUTF8_4 & Place.TYPE_SUBLOCALITY_LEVEL_1) | GeneratorBase.SURR2_FIRST;
                        }
                        if (currentSegmentSize >= bufferWithoutReset.length) {
                            bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                        } else {
                            i12 = currentSegmentSize;
                        }
                        currentSegmentSize = i12 + 1;
                        bufferWithoutReset[i12] = (char) i14;
                    }
                }
            }
        }
        this._inputPtr = i10;
        this._minorState = 45;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this._currToken = jsonToken2;
        return jsonToken2;
    }

    private final JsonToken _finishBOM(int i10) {
        String str;
        while (true) {
            int i11 = this._inputPtr;
            if (i11 >= this._inputEnd) {
                this._pending32 = i10;
                this._minorState = 1;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i11 + 1;
            int i12 = bArr[i11] & UnsignedBytes.MAX_VALUE;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        this._currInputProcessed -= 3;
                        return _startDocument(i12);
                    }
                } else if (i12 != 191) {
                    str = "Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM";
                    _reportError(str, Integer.valueOf(i12));
                }
            } else if (i12 != 187) {
                str = "Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM";
                _reportError(str, Integer.valueOf(i12));
            }
            i10++;
        }
    }

    private final JsonToken _finishCComment(int i10, boolean z10) {
        while (true) {
            int i11 = this._inputPtr;
            if (i11 >= this._inputEnd) {
                this._minorState = z10 ? 52 : 53;
                this._pending32 = i10;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            int i12 = i11 + 1;
            this._inputPtr = i12;
            int i13 = bArr[i11] & UnsignedBytes.MAX_VALUE;
            if (i13 < 32) {
                if (i13 == 10) {
                    this._currInputRow++;
                } else if (i13 == 13) {
                    this._currInputRowAlt++;
                } else if (i13 != 9) {
                    _throwInvalidSpace(i13);
                }
                this._currInputRowStart = i12;
            } else if (i13 == 42) {
                z10 = true;
            } else if (i13 == 47 && z10) {
                return _startAfterComment(i10);
            }
            z10 = false;
        }
    }

    private final JsonToken _finishCppComment(int i10) {
        int i11;
        while (true) {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._minorState = 54;
                this._pending32 = i10;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            i11 = i12 + 1;
            this._inputPtr = i11;
            int i13 = bArr[i12] & UnsignedBytes.MAX_VALUE;
            if (i13 < 32) {
                if (i13 == 10) {
                    this._currInputRow++;
                    break;
                }
                if (i13 == 13) {
                    this._currInputRowAlt++;
                    break;
                }
                if (i13 != 9) {
                    _throwInvalidSpace(i13);
                }
            }
        }
        this._currInputRowStart = i11;
        return _startAfterComment(i10);
    }

    private final JsonToken _finishHashComment(int i10) {
        int i11;
        if ((this._features & FEAT_MASK_ALLOW_YAML_COMMENTS) == 0) {
            _reportUnexpectedChar(35, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_YAML_COMMENTS' not enabled for parser)");
        }
        while (true) {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._minorState = 55;
                this._pending32 = i10;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            i11 = i12 + 1;
            this._inputPtr = i11;
            int i13 = bArr[i12] & UnsignedBytes.MAX_VALUE;
            if (i13 < 32) {
                if (i13 == 10) {
                    this._currInputRow++;
                    break;
                }
                if (i13 == 13) {
                    this._currInputRowAlt++;
                    break;
                }
                if (i13 != 9) {
                    _throwInvalidSpace(i13);
                }
            }
        }
        this._currInputRowStart = i11;
        return _startAfterComment(i10);
    }

    private final JsonToken _finishRegularString() {
        int[] iArr = _icUTF8;
        byte[] bArr = this._inputBuffer;
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int i10 = this._inputPtr;
        int i11 = this._inputEnd - 5;
        while (i10 < this._inputEnd) {
            int i12 = 0;
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            int min = Math.min(this._inputEnd, (bufferWithoutReset.length - currentSegmentSize) + i10);
            while (true) {
                if (i10 < min) {
                    int i13 = i10 + 1;
                    int i14 = bArr[i10] & UnsignedBytes.MAX_VALUE;
                    int i15 = iArr[i14];
                    if (i15 == 0) {
                        bufferWithoutReset[currentSegmentSize] = (char) i14;
                        currentSegmentSize++;
                        i10 = i13;
                    } else {
                        if (i14 == 34) {
                            this._inputPtr = i13;
                            this._textBuffer.setCurrentLength(currentSegmentSize);
                            return _valueComplete(JsonToken.VALUE_STRING);
                        }
                        if (i13 >= i11) {
                            this._inputPtr = i13;
                            this._textBuffer.setCurrentLength(currentSegmentSize);
                            if (!_decodeSplitMultiByte(i14, iArr[i14], i13 < this._inputEnd)) {
                                this._minorStateAfterSplit = 40;
                                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                                this._currToken = jsonToken;
                                return jsonToken;
                            }
                            bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
                            currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                            i10 = this._inputPtr;
                        } else {
                            if (i15 == 1) {
                                this._inputPtr = i13;
                                i14 = _decodeFastCharEscape();
                                i10 = this._inputPtr;
                            } else if (i15 == 2) {
                                i10 += 2;
                                i14 = _decodeUTF8_2(i14, this._inputBuffer[i13]);
                            } else if (i15 == 3) {
                                byte[] bArr2 = this._inputBuffer;
                                int i16 = i10 + 2;
                                i10 += 3;
                                i14 = _decodeUTF8_3(i14, bArr2[i13], bArr2[i16]);
                            } else if (i15 != 4) {
                                if (i14 < 32) {
                                    _throwUnquotedSpace(i14, "string value");
                                } else {
                                    _reportInvalidChar(i14);
                                }
                                i10 = i13;
                            } else {
                                byte[] bArr3 = this._inputBuffer;
                                byte b10 = bArr3[i13];
                                int i17 = i10 + 3;
                                byte b11 = bArr3[i10 + 2];
                                i10 += 4;
                                int _decodeUTF8_4 = _decodeUTF8_4(i14, b10, b11, bArr3[i17]);
                                int i18 = currentSegmentSize + 1;
                                bufferWithoutReset[currentSegmentSize] = (char) ((_decodeUTF8_4 >> 10) | GeneratorBase.SURR1_FIRST);
                                if (i18 >= bufferWithoutReset.length) {
                                    bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                                    currentSegmentSize = 0;
                                } else {
                                    currentSegmentSize = i18;
                                }
                                i14 = (_decodeUTF8_4 & Place.TYPE_SUBLOCALITY_LEVEL_1) | GeneratorBase.SURR2_FIRST;
                            }
                            if (currentSegmentSize >= bufferWithoutReset.length) {
                                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                            } else {
                                i12 = currentSegmentSize;
                            }
                            currentSegmentSize = i12 + 1;
                            bufferWithoutReset[i12] = (char) i14;
                        }
                    }
                }
            }
        }
        this._inputPtr = i10;
        this._minorState = 40;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this._currToken = jsonToken2;
        return jsonToken2;
    }

    private JsonToken _finishUnquotedName(int i10, int i11, int i12) {
        int[] iArr = this._quadBuffer;
        int[] inputCodeUtf8JsNames = CharTypes.getInputCodeUtf8JsNames();
        while (true) {
            int i13 = this._inputPtr;
            if (i13 >= this._inputEnd) {
                this._quadLength = i10;
                this._pending32 = i11;
                this._pendingBytes = i12;
                this._minorState = 10;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            int i14 = this._inputBuffer[i13] & UnsignedBytes.MAX_VALUE;
            if (inputCodeUtf8JsNames[i14] != 0) {
                if (i12 > 0) {
                    if (i10 >= iArr.length) {
                        iArr = ParserBase.growArrayBy(iArr, iArr.length);
                        this._quadBuffer = iArr;
                    }
                    iArr[i10] = i11;
                    i10++;
                }
                String findName = this._symbols.findName(iArr, i10);
                if (findName == null) {
                    findName = _addName(iArr, i10, i12);
                }
                return _fieldComplete(findName);
            }
            this._inputPtr = i13 + 1;
            if (i12 < 4) {
                i12++;
                i11 = (i11 << 8) | i14;
            } else {
                if (i10 >= iArr.length) {
                    iArr = ParserBase.growArrayBy(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                iArr[i10] = i11;
                i10++;
                i11 = i14;
                i12 = 1;
            }
        }
    }

    private JsonToken _handleOddName(int i10) {
        if (i10 != 35) {
            if (i10 != 39) {
                if (i10 == 47) {
                    return _startSlashComment(4);
                }
                if (i10 == 93) {
                    return _closeArrayScope();
                }
            } else if ((this._features & FEAT_MASK_ALLOW_SINGLE_QUOTES) != 0) {
                return _finishAposName(0, 0, 0);
            }
        } else if ((this._features & FEAT_MASK_ALLOW_YAML_COMMENTS) != 0) {
            return _finishHashComment(4);
        }
        if ((this._features & FEAT_MASK_ALLOW_UNQUOTED_NAMES) == 0) {
            _reportUnexpectedChar((char) i10, "was expecting double-quote to start field name");
        }
        if (CharTypes.getInputCodeUtf8JsNames()[i10] != 0) {
            _reportUnexpectedChar(i10, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        return _finishUnquotedName(0, i10, 1);
    }

    private final JsonToken _parseEscapedName(int i10, int i11, int i12) {
        int i13;
        int[] iArr = this._quadBuffer;
        int[] iArr2 = _icLatin1;
        while (true) {
            int i14 = this._inputPtr;
            if (i14 >= this._inputEnd) {
                this._quadLength = i10;
                this._pending32 = i11;
                this._pendingBytes = i12;
                this._minorState = 7;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i14 + 1;
            int i15 = bArr[i14] & UnsignedBytes.MAX_VALUE;
            if (iArr2[i15] == 0) {
                if (i12 < 4) {
                    i12++;
                    i11 = (i11 << 8) | i15;
                } else {
                    if (i10 >= iArr.length) {
                        int[] growArrayBy = ParserBase.growArrayBy(iArr, iArr.length);
                        this._quadBuffer = growArrayBy;
                        iArr = growArrayBy;
                    }
                    i13 = i10 + 1;
                    iArr[i10] = i11;
                    i10 = i13;
                    i11 = i15;
                    i12 = 1;
                }
            } else {
                if (i15 == 34) {
                    if (i12 > 0) {
                        if (i10 >= iArr.length) {
                            iArr = ParserBase.growArrayBy(iArr, iArr.length);
                            this._quadBuffer = iArr;
                        }
                        iArr[i10] = NonBlockingJsonParserBase._padLastQuad(i11, i12);
                        i10++;
                    } else if (i10 == 0) {
                        return _fieldComplete("");
                    }
                    String findName = this._symbols.findName(iArr, i10);
                    if (findName == null) {
                        findName = _addName(iArr, i10, i12);
                    }
                    return _fieldComplete(findName);
                }
                if (i15 != 92) {
                    _throwUnquotedSpace(i15, AppMeasurementSdk.ConditionalUserProperty.NAME);
                } else {
                    i15 = _decodeCharEscape();
                    if (i15 < 0) {
                        this._minorState = 8;
                        this._minorStateAfterSplit = 7;
                        this._quadLength = i10;
                        this._pending32 = i11;
                        this._pendingBytes = i12;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (i10 >= iArr.length) {
                    iArr = ParserBase.growArrayBy(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                if (i15 > 127) {
                    int i16 = 0;
                    if (i12 >= 4) {
                        iArr[i10] = i11;
                        i10++;
                        i11 = 0;
                        i12 = 0;
                    }
                    int i17 = i11 << 8;
                    if (i15 < 2048) {
                        i11 = i17 | (i15 >> 6) | 192;
                        i12++;
                    } else {
                        int i18 = i17 | (i15 >> 12) | 224;
                        int i19 = i12 + 1;
                        if (i19 >= 4) {
                            iArr[i10] = i18;
                            i10++;
                            i19 = 0;
                        } else {
                            i16 = i18;
                        }
                        i11 = (i16 << 8) | ((i15 >> 6) & 63) | 128;
                        i12 = i19 + 1;
                    }
                    i15 = (i15 & 63) | 128;
                }
                if (i12 < 4) {
                    i12++;
                    i11 = (i11 << 8) | i15;
                } else {
                    i13 = i10 + 1;
                    iArr[i10] = i11;
                    i10 = i13;
                    i11 = i15;
                    i12 = 1;
                }
            }
        }
    }

    private final String _parseMediumName(int i10, int i11) {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i12 = i10 + 1;
        int i13 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        if (iArr[i13] != 0) {
            if (i13 != 34) {
                return null;
            }
            this._inputPtr = i12;
            return _findName(this._quad1, i11, 1);
        }
        int i14 = (i11 << 8) | i13;
        int i15 = i10 + 2;
        int i16 = bArr[i12] & UnsignedBytes.MAX_VALUE;
        if (iArr[i16] != 0) {
            if (i16 != 34) {
                return null;
            }
            this._inputPtr = i15;
            return _findName(this._quad1, i14, 2);
        }
        int i17 = (i14 << 8) | i16;
        int i18 = i10 + 3;
        int i19 = bArr[i15] & UnsignedBytes.MAX_VALUE;
        if (iArr[i19] != 0) {
            if (i19 != 34) {
                return null;
            }
            this._inputPtr = i18;
            return _findName(this._quad1, i17, 3);
        }
        int i20 = (i17 << 8) | i19;
        int i21 = i10 + 4;
        int i22 = bArr[i18] & UnsignedBytes.MAX_VALUE;
        if (iArr[i22] == 0) {
            return _parseMediumName2(i21, i22, i20);
        }
        if (i22 != 34) {
            return null;
        }
        this._inputPtr = i21;
        return _findName(this._quad1, i20, 4);
    }

    private final String _parseMediumName2(int i10, int i11, int i12) {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i13 = i10 + 1;
        int i14 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        if (iArr[i14] != 0) {
            if (i14 != 34) {
                return null;
            }
            this._inputPtr = i13;
            return _findName(this._quad1, i12, i11, 1);
        }
        int i15 = (i11 << 8) | i14;
        int i16 = i10 + 2;
        int i17 = bArr[i13] & UnsignedBytes.MAX_VALUE;
        if (iArr[i17] != 0) {
            if (i17 != 34) {
                return null;
            }
            this._inputPtr = i16;
            return _findName(this._quad1, i12, i15, 2);
        }
        int i18 = (i15 << 8) | i17;
        int i19 = i10 + 3;
        int i20 = bArr[i16] & UnsignedBytes.MAX_VALUE;
        if (iArr[i20] != 0) {
            if (i20 != 34) {
                return null;
            }
            this._inputPtr = i19;
            return _findName(this._quad1, i12, i18, 3);
        }
        int i21 = (i18 << 8) | i20;
        int i22 = i10 + 4;
        if ((bArr[i19] & UnsignedBytes.MAX_VALUE) != 34) {
            return null;
        }
        this._inputPtr = i22;
        return _findName(this._quad1, i12, i21, 4);
    }

    private final int _skipWS(int i10) {
        do {
            if (i10 != 32) {
                if (i10 == 10) {
                    this._currInputRow++;
                } else if (i10 == 13) {
                    this._currInputRowAlt++;
                } else if (i10 != 9) {
                    _throwInvalidSpace(i10);
                }
                this._currInputRowStart = this._inputPtr;
            }
            int i11 = this._inputPtr;
            if (i11 >= this._inputEnd) {
                this._currToken = JsonToken.NOT_AVAILABLE;
                return 0;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i11 + 1;
            i10 = bArr[i11] & UnsignedBytes.MAX_VALUE;
        } while (i10 <= 32);
        return i10;
    }

    private final JsonToken _startAfterComment(int i10) {
        int i11 = this._inputPtr;
        if (i11 >= this._inputEnd) {
            this._minorState = i10;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i11 + 1;
        int i12 = bArr[i11] & UnsignedBytes.MAX_VALUE;
        if (i10 == 4) {
            return _startFieldName(i12);
        }
        if (i10 == 5) {
            return _startFieldNameAfterComma(i12);
        }
        switch (i10) {
            case 12:
                return _startValue(i12);
            case 13:
                return _startValueExpectComma(i12);
            case 14:
                return _startValueExpectColon(i12);
            case 15:
                return _startValueAfterComma(i12);
            default:
                VersionUtil.throwInternal();
                return null;
        }
    }

    private final JsonToken _startDocument(int i10) {
        int i11 = i10 & j3.f23711c;
        if (i11 == 239 && this._minorState != 1) {
            return _finishBOM(1);
        }
        while (i11 <= 32) {
            if (i11 != 32) {
                if (i11 == 10) {
                    this._currInputRow++;
                } else if (i11 == 13) {
                    this._currInputRowAlt++;
                } else if (i11 != 9) {
                    _throwInvalidSpace(i11);
                }
                this._currInputRowStart = this._inputPtr;
            }
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._minorState = 3;
                if (this._closed) {
                    return null;
                }
                return this._endOfInput ? _eofAsNextToken() : JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i12 + 1;
            i11 = bArr[i12] & UnsignedBytes.MAX_VALUE;
        }
        return _startValue(i11);
    }

    private final JsonToken _startFieldName(int i10) {
        String _fastParseName;
        if (i10 > 32 || (i10 = _skipWS(i10)) > 0) {
            _updateTokenLocation();
            return i10 != 34 ? i10 == 125 ? _closeObjectScope() : _handleOddName(i10) : (this._inputPtr + 13 > this._inputEnd || (_fastParseName = _fastParseName()) == null) ? _parseEscapedName(0, 0, 0) : _fieldComplete(_fastParseName);
        }
        this._minorState = 4;
        return this._currToken;
    }

    private final JsonToken _startFieldNameAfterComma(int i10) {
        String _fastParseName;
        if (i10 <= 32 && (i10 = _skipWS(i10)) <= 0) {
            this._minorState = 5;
            return this._currToken;
        }
        if (i10 != 44) {
            if (i10 == 125) {
                return _closeObjectScope();
            }
            if (i10 == 35) {
                return _finishHashComment(5);
            }
            if (i10 == 47) {
                return _startSlashComment(5);
            }
            _reportUnexpectedChar(i10, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
        }
        int i11 = this._inputPtr;
        if (i11 >= this._inputEnd) {
            this._minorState = 4;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i12 = this._inputBuffer[i11];
        this._inputPtr = i11 + 1;
        if (i12 > 32 || (i12 = _skipWS(i12)) > 0) {
            _updateTokenLocation();
            return i12 != 34 ? (i12 != 125 || (this._features & FEAT_MASK_TRAILING_COMMA) == 0) ? _handleOddName(i12) : _closeObjectScope() : (this._inputPtr + 13 > this._inputEnd || (_fastParseName = _fastParseName()) == null) ? _parseEscapedName(0, 0, 0) : _fieldComplete(_fastParseName);
        }
        this._minorState = 4;
        return this._currToken;
    }

    private final JsonToken _startSlashComment(int i10) {
        if ((this._features & FEAT_MASK_ALLOW_JAVA_COMMENTS) == 0) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        int i11 = this._inputPtr;
        if (i11 >= this._inputEnd) {
            this._pending32 = i10;
            this._minorState = 51;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 == 42) {
            return _finishCComment(i10, false);
        }
        if (b10 == 47) {
            return _finishCppComment(i10);
        }
        _reportUnexpectedChar(b10 & UnsignedBytes.MAX_VALUE, "was expecting either '*' or '/' for a comment");
        return null;
    }

    private final JsonToken _startValue(int i10) {
        if (i10 <= 32 && (i10 = _skipWS(i10)) <= 0) {
            this._minorState = 12;
            return this._currToken;
        }
        _updateTokenLocation();
        this._parsingContext.expectComma();
        if (i10 == 34) {
            return _startString();
        }
        if (i10 == 35) {
            return _finishHashComment(12);
        }
        if (i10 == 91) {
            return _startArrayScope();
        }
        if (i10 == 93) {
            return _closeArrayScope();
        }
        if (i10 == 102) {
            return _startFalseToken();
        }
        if (i10 == 110) {
            return _startNullToken();
        }
        if (i10 == 116) {
            return _startTrueToken();
        }
        if (i10 == 123) {
            return _startObjectScope();
        }
        if (i10 == 125) {
            return _closeObjectScope();
        }
        switch (i10) {
            case Place.TYPE_HAIR_CARE /* 45 */:
                return _startNegativeNumber();
            case Place.TYPE_HARDWARE_STORE /* 46 */:
                if (isEnabled(JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.mappedFeature())) {
                    return _startFloatThatStartsWithPeriod();
                }
                break;
            case Place.TYPE_HEALTH /* 47 */:
                return _startSlashComment(12);
            case 48:
                return _startNumberLeadingZero();
            case Place.TYPE_HOME_GOODS_STORE /* 49 */:
            case Place.TYPE_HOSPITAL /* 50 */:
            case Place.TYPE_INSURANCE_AGENCY /* 51 */:
            case Place.TYPE_JEWELRY_STORE /* 52 */:
            case Place.TYPE_LAUNDRY /* 53 */:
            case Place.TYPE_LAWYER /* 54 */:
            case Place.TYPE_LIBRARY /* 55 */:
            case Place.TYPE_LIQUOR_STORE /* 56 */:
            case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                return _startPositiveNumber(i10);
        }
        return _startUnexpectedValue(false, i10);
    }

    private final JsonToken _startValueAfterComma(int i10) {
        if (i10 <= 32 && (i10 = _skipWS(i10)) <= 0) {
            this._minorState = 15;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i10 == 34) {
            return _startString();
        }
        if (i10 == 35) {
            return _finishHashComment(15);
        }
        if (i10 == 45) {
            return _startNegativeNumber();
        }
        if (i10 == 91) {
            return _startArrayScope();
        }
        if (i10 != 93) {
            if (i10 == 102) {
                return _startFalseToken();
            }
            if (i10 == 110) {
                return _startNullToken();
            }
            if (i10 == 116) {
                return _startTrueToken();
            }
            if (i10 == 123) {
                return _startObjectScope();
            }
            if (i10 != 125) {
                switch (i10) {
                    case Place.TYPE_HEALTH /* 47 */:
                        return _startSlashComment(15);
                    case 48:
                        return _startNumberLeadingZero();
                    case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    case Place.TYPE_HOSPITAL /* 50 */:
                    case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    case Place.TYPE_JEWELRY_STORE /* 52 */:
                    case Place.TYPE_LAUNDRY /* 53 */:
                    case Place.TYPE_LAWYER /* 54 */:
                    case Place.TYPE_LIBRARY /* 55 */:
                    case Place.TYPE_LIQUOR_STORE /* 56 */:
                    case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                        return _startPositiveNumber(i10);
                }
            }
            if ((this._features & FEAT_MASK_TRAILING_COMMA) != 0) {
                return _closeObjectScope();
            }
        } else if ((this._features & FEAT_MASK_TRAILING_COMMA) != 0) {
            return _closeArrayScope();
        }
        return _startUnexpectedValue(true, i10);
    }

    private final JsonToken _startValueExpectColon(int i10) {
        if (i10 <= 32 && (i10 = _skipWS(i10)) <= 0) {
            this._minorState = 14;
            return this._currToken;
        }
        if (i10 != 58) {
            if (i10 == 47) {
                return _startSlashComment(14);
            }
            if (i10 == 35) {
                return _finishHashComment(14);
            }
            _reportUnexpectedChar(i10, "was expecting a colon to separate field name and value");
        }
        int i11 = this._inputPtr;
        if (i11 >= this._inputEnd) {
            this._minorState = 12;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i12 = this._inputBuffer[i11];
        this._inputPtr = i11 + 1;
        if (i12 <= 32 && (i12 = _skipWS(i12)) <= 0) {
            this._minorState = 12;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i12 == 34) {
            return _startString();
        }
        if (i12 == 35) {
            return _finishHashComment(12);
        }
        if (i12 == 45) {
            return _startNegativeNumber();
        }
        if (i12 == 91) {
            return _startArrayScope();
        }
        if (i12 == 102) {
            return _startFalseToken();
        }
        if (i12 == 110) {
            return _startNullToken();
        }
        if (i12 == 116) {
            return _startTrueToken();
        }
        if (i12 == 123) {
            return _startObjectScope();
        }
        switch (i12) {
            case Place.TYPE_HEALTH /* 47 */:
                return _startSlashComment(12);
            case 48:
                return _startNumberLeadingZero();
            case Place.TYPE_HOME_GOODS_STORE /* 49 */:
            case Place.TYPE_HOSPITAL /* 50 */:
            case Place.TYPE_INSURANCE_AGENCY /* 51 */:
            case Place.TYPE_JEWELRY_STORE /* 52 */:
            case Place.TYPE_LAUNDRY /* 53 */:
            case Place.TYPE_LAWYER /* 54 */:
            case Place.TYPE_LIBRARY /* 55 */:
            case Place.TYPE_LIQUOR_STORE /* 56 */:
            case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                return _startPositiveNumber(i12);
            default:
                return _startUnexpectedValue(false, i12);
        }
    }

    private final JsonToken _startValueExpectComma(int i10) {
        if (i10 <= 32 && (i10 = _skipWS(i10)) <= 0) {
            this._minorState = 13;
            return this._currToken;
        }
        if (i10 != 44) {
            if (i10 == 93) {
                return _closeArrayScope();
            }
            if (i10 == 125) {
                return _closeObjectScope();
            }
            if (i10 == 47) {
                return _startSlashComment(13);
            }
            if (i10 == 35) {
                return _finishHashComment(13);
            }
            _reportUnexpectedChar(i10, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
        }
        this._parsingContext.expectComma();
        int i11 = this._inputPtr;
        if (i11 >= this._inputEnd) {
            this._minorState = 15;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i12 = this._inputBuffer[i11];
        this._inputPtr = i11 + 1;
        if (i12 <= 32 && (i12 = _skipWS(i12)) <= 0) {
            this._minorState = 15;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i12 == 34) {
            return _startString();
        }
        if (i12 == 35) {
            return _finishHashComment(15);
        }
        if (i12 == 45) {
            return _startNegativeNumber();
        }
        if (i12 == 91) {
            return _startArrayScope();
        }
        if (i12 != 93) {
            if (i12 == 102) {
                return _startFalseToken();
            }
            if (i12 == 110) {
                return _startNullToken();
            }
            if (i12 == 116) {
                return _startTrueToken();
            }
            if (i12 == 123) {
                return _startObjectScope();
            }
            if (i12 != 125) {
                switch (i12) {
                    case Place.TYPE_HEALTH /* 47 */:
                        return _startSlashComment(15);
                    case 48:
                        return _startNumberLeadingZero();
                    case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                    case Place.TYPE_HOSPITAL /* 50 */:
                    case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                    case Place.TYPE_JEWELRY_STORE /* 52 */:
                    case Place.TYPE_LAUNDRY /* 53 */:
                    case Place.TYPE_LAWYER /* 54 */:
                    case Place.TYPE_LIBRARY /* 55 */:
                    case Place.TYPE_LIQUOR_STORE /* 56 */:
                    case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                        return _startPositiveNumber(i12);
                }
            }
            if ((this._features & FEAT_MASK_TRAILING_COMMA) != 0) {
                return _closeObjectScope();
            }
        } else if ((this._features & FEAT_MASK_TRAILING_COMMA) != 0) {
            return _closeArrayScope();
        }
        return _startUnexpectedValue(true, i12);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    protected char _decodeEscaped() {
        VersionUtil.throwInternal();
        return PolyshapeWriter.KEY_SEPERATOR;
    }

    protected JsonToken _finishErrorToken() {
        do {
            int i10 = this._inputPtr;
            if (i10 >= this._inputEnd) {
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i10 + 1;
            char c10 = (char) bArr[i10];
            if (!Character.isJavaIdentifierPart(c10)) {
                break;
            }
            this._textBuffer.append(c10);
        } while (this._textBuffer.size() < 256);
        return _reportErrorToken(this._textBuffer.contentsAsString());
    }

    protected JsonToken _finishErrorTokenWithEOF() {
        return _reportErrorToken(this._textBuffer.contentsAsString());
    }

    protected final JsonToken _finishFieldWithEscape() {
        int i10;
        int _decodeSplitEscaped = _decodeSplitEscaped(this._quoted32, this._quotedDigits);
        if (_decodeSplitEscaped < 0) {
            this._minorState = 8;
            return JsonToken.NOT_AVAILABLE;
        }
        int i11 = this._quadLength;
        int[] iArr = this._quadBuffer;
        if (i11 >= iArr.length) {
            this._quadBuffer = ParserBase.growArrayBy(iArr, 32);
        }
        int i12 = this._pending32;
        int i13 = this._pendingBytes;
        int i14 = 1;
        if (_decodeSplitEscaped > 127) {
            int i15 = 0;
            if (i13 >= 4) {
                int[] iArr2 = this._quadBuffer;
                int i16 = this._quadLength;
                this._quadLength = i16 + 1;
                iArr2[i16] = i12;
                i12 = 0;
                i13 = 0;
            }
            int i17 = i12 << 8;
            if (_decodeSplitEscaped < 2048) {
                i10 = (_decodeSplitEscaped >> 6) | 192;
            } else {
                int i18 = i17 | (_decodeSplitEscaped >> 12) | 224;
                i13++;
                if (i13 >= 4) {
                    int[] iArr3 = this._quadBuffer;
                    int i19 = this._quadLength;
                    this._quadLength = i19 + 1;
                    iArr3[i19] = i18;
                    i13 = 0;
                } else {
                    i15 = i18;
                }
                i17 = i15 << 8;
                i10 = ((_decodeSplitEscaped >> 6) & 63) | 128;
            }
            i12 = i17 | i10;
            i13++;
            _decodeSplitEscaped = (_decodeSplitEscaped & 63) | 128;
        }
        if (i13 < 4) {
            i14 = 1 + i13;
            _decodeSplitEscaped |= i12 << 8;
        } else {
            int[] iArr4 = this._quadBuffer;
            int i20 = this._quadLength;
            this._quadLength = i20 + 1;
            iArr4[i20] = i12;
        }
        return this._minorStateAfterSplit == 9 ? _finishAposName(this._quadLength, _decodeSplitEscaped, i14) : _parseEscapedName(this._quadLength, _decodeSplitEscaped, i14);
    }

    protected JsonToken _finishFloatExponent(boolean z10, int i10) {
        if (z10) {
            this._minorState = 32;
            if (i10 == 45 || i10 == 43) {
                this._textBuffer.append((char) i10);
                int i11 = this._inputPtr;
                if (i11 >= this._inputEnd) {
                    this._minorState = 32;
                    this._expLength = 0;
                    return JsonToken.NOT_AVAILABLE;
                }
                byte[] bArr = this._inputBuffer;
                this._inputPtr = i11 + 1;
                i10 = bArr[i11];
            }
        }
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int i12 = this._expLength;
        while (i10 >= 48 && i10 <= 57) {
            i12++;
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.expandCurrentSegment();
            }
            int i13 = currentSegmentSize + 1;
            bufferWithoutReset[currentSegmentSize] = (char) i10;
            int i14 = this._inputPtr;
            if (i14 >= this._inputEnd) {
                this._textBuffer.setCurrentLength(i13);
                this._expLength = i12;
                return JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i14 + 1;
            i10 = bArr2[i14];
            currentSegmentSize = i13;
        }
        int i15 = i10 & j3.f23711c;
        if (i12 == 0) {
            reportUnexpectedNumberChar(i15, "Exponent indicator not followed by a digit");
        }
        this._inputPtr--;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        this._expLength = i12;
        return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
    }

    protected JsonToken _finishFloatFraction() {
        byte b10;
        int i10 = this._fractLength;
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        while (true) {
            byte[] bArr = this._inputBuffer;
            int i11 = this._inputPtr;
            this._inputPtr = i11 + 1;
            b10 = bArr[i11];
            if (b10 < 48 || b10 > 57) {
                break;
            }
            i10++;
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.expandCurrentSegment();
            }
            int i12 = currentSegmentSize + 1;
            bufferWithoutReset[currentSegmentSize] = (char) b10;
            if (this._inputPtr >= this._inputEnd) {
                this._textBuffer.setCurrentLength(i12);
                this._fractLength = i10;
                return JsonToken.NOT_AVAILABLE;
            }
            currentSegmentSize = i12;
        }
        if (i10 == 0) {
            reportUnexpectedNumberChar(b10, "Decimal point not followed by a digit");
        }
        this._fractLength = i10;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        if (b10 != 101 && b10 != 69) {
            this._inputPtr--;
            this._textBuffer.setCurrentLength(currentSegmentSize);
            this._expLength = 0;
            return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
        }
        this._textBuffer.append((char) b10);
        this._expLength = 0;
        int i13 = this._inputPtr;
        if (i13 >= this._inputEnd) {
            this._minorState = 31;
            return JsonToken.NOT_AVAILABLE;
        }
        this._minorState = 32;
        byte[] bArr2 = this._inputBuffer;
        this._inputPtr = i13 + 1;
        return _finishFloatExponent(true, bArr2[i13] & UnsignedBytes.MAX_VALUE);
    }

    protected JsonToken _finishKeywordToken(String str, int i10, JsonToken jsonToken) {
        int length = str.length();
        while (true) {
            int i11 = this._inputPtr;
            if (i11 >= this._inputEnd) {
                this._pending32 = i10;
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken2;
                return jsonToken2;
            }
            byte b10 = this._inputBuffer[i11];
            if (i10 == length) {
                if (b10 < 48 || b10 == 93 || b10 == 125) {
                    return _valueComplete(jsonToken);
                }
            } else {
                if (b10 != str.charAt(i10)) {
                    break;
                }
                i10++;
                this._inputPtr++;
            }
        }
        this._minorState = 50;
        this._textBuffer.resetWithCopy(str, 0, i10);
        return _finishErrorToken();
    }

    protected JsonToken _finishKeywordTokenWithEOF(String str, int i10, JsonToken jsonToken) {
        if (i10 == str.length()) {
            this._currToken = jsonToken;
            return jsonToken;
        }
        this._textBuffer.resetWithCopy(str, 0, i10);
        return _finishErrorTokenWithEOF();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        r4._minorState = 50;
        r4._textBuffer.resetWithCopy(r0, 0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        return _finishErrorToken();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected JsonToken _finishNonStdToken(int i10, int i11) {
        String _nonStdToken = _nonStdToken(i10);
        int length = _nonStdToken.length();
        while (true) {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._nonStdTokenType = i10;
                this._pending32 = i11;
                this._minorState = 19;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte b10 = this._inputBuffer[i12];
            if (i11 == length) {
                if (b10 < 48 || b10 == 93 || b10 == 125) {
                    return _valueNonStdNumberComplete(i10);
                }
            } else {
                if (b10 != _nonStdToken.charAt(i11)) {
                    break;
                }
                i11++;
                this._inputPtr++;
            }
        }
    }

    protected JsonToken _finishNonStdTokenWithEOF(int i10, int i11) {
        String _nonStdToken = _nonStdToken(i10);
        if (i11 == _nonStdToken.length()) {
            return _valueNonStdNumberComplete(i10);
        }
        this._textBuffer.resetWithCopy(_nonStdToken, 0, i11);
        return _finishErrorTokenWithEOF();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        r4._intLength = r0 + r6;
        r4._textBuffer.setCurrentLength(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        return _valueComplete(com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected JsonToken _finishNumberIntegralPart(char[] cArr, int i10) {
        int i11 = this._numberNegative ? -1 : 0;
        while (true) {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._minorState = 26;
                this._textBuffer.setCurrentLength(i10);
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            int i13 = this._inputBuffer[i12] & UnsignedBytes.MAX_VALUE;
            if (i13 < 48) {
                if (i13 == 46) {
                    this._intLength = i11 + i10;
                    this._inputPtr = i12 + 1;
                    return _startFloat(cArr, i10, i13);
                }
            } else if (i13 <= 57) {
                this._inputPtr = i12 + 1;
                if (i10 >= cArr.length) {
                    cArr = this._textBuffer.expandCurrentSegment();
                }
                cArr[i10] = (char) i13;
                i10++;
            } else if (i13 == 101 || i13 == 69) {
                this._intLength = i11 + i10;
                this._inputPtr = i12 + 1;
                return _startFloat(cArr, i10, i13);
            }
        }
    }

    protected JsonToken _finishNumberLeadingNegZeroes() {
        int i10;
        do {
            int i11 = this._inputPtr;
            if (i11 >= this._inputEnd) {
                this._minorState = 25;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i11 + 1;
            i10 = bArr[i11] & UnsignedBytes.MAX_VALUE;
            if (i10 < 48) {
                if (i10 == 46) {
                    char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment[0] = Soundex.SILENT_MARKER;
                    emptyAndGetCurrentSegment[1] = PolyshapeWriter.KEY_POINT;
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment, 2, i10);
                }
            } else if (i10 > 57) {
                if (i10 == 101 || i10 == 69) {
                    char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment2[0] = Soundex.SILENT_MARKER;
                    emptyAndGetCurrentSegment2[1] = PolyshapeWriter.KEY_POINT;
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment2, 2, i10);
                }
                if (i10 != 93 && i10 != 125) {
                    reportUnexpectedNumberChar(i10, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if ((this._features & FEAT_MASK_LEADING_ZEROS) == 0) {
                reportInvalidNumber("Leading zeroes not allowed");
            }
            this._inputPtr--;
            return _valueCompleteInt(0, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
        } while (i10 == 48);
        char[] emptyAndGetCurrentSegment3 = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment3[0] = Soundex.SILENT_MARKER;
        emptyAndGetCurrentSegment3[1] = (char) i10;
        this._intLength = 1;
        return _finishNumberIntegralPart(emptyAndGetCurrentSegment3, 2);
    }

    protected JsonToken _finishNumberLeadingZeroes() {
        int i10;
        do {
            int i11 = this._inputPtr;
            if (i11 >= this._inputEnd) {
                this._minorState = 24;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i11 + 1;
            i10 = bArr[i11] & UnsignedBytes.MAX_VALUE;
            if (i10 < 48) {
                if (i10 == 46) {
                    char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment[0] = PolyshapeWriter.KEY_POINT;
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment, 1, i10);
                }
            } else if (i10 > 57) {
                if (i10 == 101 || i10 == 69) {
                    char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment2[0] = PolyshapeWriter.KEY_POINT;
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment2, 1, i10);
                }
                if (i10 != 93 && i10 != 125) {
                    reportUnexpectedNumberChar(i10, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if ((this._features & FEAT_MASK_LEADING_ZEROS) == 0) {
                reportInvalidNumber("Leading zeroes not allowed");
            }
            this._inputPtr--;
            return _valueCompleteInt(0, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
        } while (i10 == 48);
        char[] emptyAndGetCurrentSegment3 = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment3[0] = (char) i10;
        this._intLength = 1;
        return _finishNumberIntegralPart(emptyAndGetCurrentSegment3, 1);
    }

    protected JsonToken _finishNumberMinus(int i10) {
        if (i10 > 48) {
            if (i10 > 57) {
                if (i10 == 73) {
                    return _finishNonStdToken(3, 2);
                }
            }
            char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
            emptyAndGetCurrentSegment[0] = Soundex.SILENT_MARKER;
            emptyAndGetCurrentSegment[1] = (char) i10;
            this._intLength = 1;
            return _finishNumberIntegralPart(emptyAndGetCurrentSegment, 2);
        }
        if (i10 == 48) {
            return _finishNumberLeadingNegZeroes();
        }
        reportUnexpectedNumberChar(i10, "expected digit (0-9) to follow minus sign, for valid numeric value");
        char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment2[0] = Soundex.SILENT_MARKER;
        emptyAndGetCurrentSegment2[1] = (char) i10;
        this._intLength = 1;
        return _finishNumberIntegralPart(emptyAndGetCurrentSegment2, 2);
    }

    protected final JsonToken _finishToken() {
        int i10 = this._minorState;
        if (i10 == 1) {
            return _finishBOM(this._pending32);
        }
        if (i10 == 4) {
            byte[] bArr = this._inputBuffer;
            int i11 = this._inputPtr;
            this._inputPtr = i11 + 1;
            return _startFieldName(bArr[i11] & UnsignedBytes.MAX_VALUE);
        }
        if (i10 == 5) {
            byte[] bArr2 = this._inputBuffer;
            int i12 = this._inputPtr;
            this._inputPtr = i12 + 1;
            return _startFieldNameAfterComma(bArr2[i12] & UnsignedBytes.MAX_VALUE);
        }
        switch (i10) {
            case 7:
                return _parseEscapedName(this._quadLength, this._pending32, this._pendingBytes);
            case 8:
                return _finishFieldWithEscape();
            case 9:
                return _finishAposName(this._quadLength, this._pending32, this._pendingBytes);
            case 10:
                return _finishUnquotedName(this._quadLength, this._pending32, this._pendingBytes);
            default:
                switch (i10) {
                    case 12:
                        byte[] bArr3 = this._inputBuffer;
                        int i13 = this._inputPtr;
                        this._inputPtr = i13 + 1;
                        return _startValue(bArr3[i13] & UnsignedBytes.MAX_VALUE);
                    case 13:
                        byte[] bArr4 = this._inputBuffer;
                        int i14 = this._inputPtr;
                        this._inputPtr = i14 + 1;
                        return _startValueExpectComma(bArr4[i14] & UnsignedBytes.MAX_VALUE);
                    case 14:
                        byte[] bArr5 = this._inputBuffer;
                        int i15 = this._inputPtr;
                        this._inputPtr = i15 + 1;
                        return _startValueExpectColon(bArr5[i15] & UnsignedBytes.MAX_VALUE);
                    case 15:
                        byte[] bArr6 = this._inputBuffer;
                        int i16 = this._inputPtr;
                        this._inputPtr = i16 + 1;
                        return _startValueAfterComma(bArr6[i16] & UnsignedBytes.MAX_VALUE);
                    case 16:
                        return _finishKeywordToken(BuildConfig.TRAVIS, this._pending32, JsonToken.VALUE_NULL);
                    case 17:
                        return _finishKeywordToken("true", this._pending32, JsonToken.VALUE_TRUE);
                    case 18:
                        return _finishKeywordToken("false", this._pending32, JsonToken.VALUE_FALSE);
                    case 19:
                        return _finishNonStdToken(this._nonStdTokenType, this._pending32);
                    default:
                        switch (i10) {
                            case 23:
                                byte[] bArr7 = this._inputBuffer;
                                int i17 = this._inputPtr;
                                this._inputPtr = i17 + 1;
                                return _finishNumberMinus(bArr7[i17] & UnsignedBytes.MAX_VALUE);
                            case 24:
                                return _finishNumberLeadingZeroes();
                            case Place.TYPE_CLOTHING_STORE /* 25 */:
                                return _finishNumberLeadingNegZeroes();
                            case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                                return _finishNumberIntegralPart(this._textBuffer.getBufferWithoutReset(), this._textBuffer.getCurrentSegmentSize());
                            default:
                                switch (i10) {
                                    case Place.TYPE_DOCTOR /* 30 */:
                                        return _finishFloatFraction();
                                    case Place.TYPE_ELECTRICIAN /* 31 */:
                                        byte[] bArr8 = this._inputBuffer;
                                        int i18 = this._inputPtr;
                                        this._inputPtr = i18 + 1;
                                        return _finishFloatExponent(true, bArr8[i18] & UnsignedBytes.MAX_VALUE);
                                    case 32:
                                        byte[] bArr9 = this._inputBuffer;
                                        int i19 = this._inputPtr;
                                        this._inputPtr = i19 + 1;
                                        return _finishFloatExponent(false, bArr9[i19] & UnsignedBytes.MAX_VALUE);
                                    default:
                                        switch (i10) {
                                            case Place.TYPE_FURNITURE_STORE /* 40 */:
                                                return _finishRegularString();
                                            case Place.TYPE_GAS_STATION /* 41 */:
                                                int _decodeSplitEscaped = _decodeSplitEscaped(this._quoted32, this._quotedDigits);
                                                if (_decodeSplitEscaped < 0) {
                                                    return JsonToken.NOT_AVAILABLE;
                                                }
                                                this._textBuffer.append((char) _decodeSplitEscaped);
                                                return this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                            case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                                                TextBuffer textBuffer = this._textBuffer;
                                                int i20 = this._pending32;
                                                byte[] bArr10 = this._inputBuffer;
                                                int i21 = this._inputPtr;
                                                this._inputPtr = i21 + 1;
                                                textBuffer.append((char) _decodeUTF8_2(i20, bArr10[i21]));
                                                return this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                            case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                                                int i22 = this._pending32;
                                                int i23 = this._pendingBytes;
                                                byte[] bArr11 = this._inputBuffer;
                                                int i24 = this._inputPtr;
                                                this._inputPtr = i24 + 1;
                                                return !_decodeSplitUTF8_3(i22, i23, bArr11[i24]) ? JsonToken.NOT_AVAILABLE : this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                            case Place.TYPE_GYM /* 44 */:
                                                int i25 = this._pending32;
                                                int i26 = this._pendingBytes;
                                                byte[] bArr12 = this._inputBuffer;
                                                int i27 = this._inputPtr;
                                                this._inputPtr = i27 + 1;
                                                return !_decodeSplitUTF8_4(i25, i26, bArr12[i27]) ? JsonToken.NOT_AVAILABLE : this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                            case Place.TYPE_HAIR_CARE /* 45 */:
                                                return _finishAposString();
                                            default:
                                                switch (i10) {
                                                    case Place.TYPE_HOSPITAL /* 50 */:
                                                        return _finishErrorToken();
                                                    case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                                                        return _startSlashComment(this._pending32);
                                                    case Place.TYPE_JEWELRY_STORE /* 52 */:
                                                        return _finishCComment(this._pending32, true);
                                                    case Place.TYPE_LAUNDRY /* 53 */:
                                                        return _finishCComment(this._pending32, false);
                                                    case Place.TYPE_LAWYER /* 54 */:
                                                        return _finishCppComment(this._pending32);
                                                    case Place.TYPE_LIBRARY /* 55 */:
                                                        return _finishHashComment(this._pending32);
                                                    default:
                                                        VersionUtil.throwInternal();
                                                        return null;
                                                }
                                        }
                                }
                        }
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    protected final JsonToken _finishTokenWithEOF() {
        JsonToken jsonToken = this._currToken;
        int i10 = this._minorState;
        if (i10 != 3 && i10 != 12) {
            if (i10 == 50) {
                return _finishErrorTokenWithEOF();
            }
            switch (i10) {
                case 16:
                    return _finishKeywordTokenWithEOF(BuildConfig.TRAVIS, this._pending32, JsonToken.VALUE_NULL);
                case 17:
                    return _finishKeywordTokenWithEOF("true", this._pending32, JsonToken.VALUE_TRUE);
                case 18:
                    return _finishKeywordTokenWithEOF("false", this._pending32, JsonToken.VALUE_FALSE);
                case 19:
                    return _finishNonStdTokenWithEOF(this._nonStdTokenType, this._pending32);
                default:
                    switch (i10) {
                        case 24:
                        case Place.TYPE_CLOTHING_STORE /* 25 */:
                            return _valueCompleteInt(0, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
                        case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                            int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                            if (this._numberNegative) {
                                currentSegmentSize--;
                            }
                            this._intLength = currentSegmentSize;
                            return _valueComplete(JsonToken.VALUE_NUMBER_INT);
                        default:
                            switch (i10) {
                                case Place.TYPE_DOCTOR /* 30 */:
                                    this._expLength = 0;
                                    return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
                                case Place.TYPE_ELECTRICIAN /* 31 */:
                                    _reportInvalidEOF(": was expecting fraction after exponent marker", JsonToken.VALUE_NUMBER_FLOAT);
                                    _reportInvalidEOF(": was expecting closing '*/' for comment", JsonToken.NOT_AVAILABLE);
                                    return _eofAsNextToken();
                                case 32:
                                    return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
                                default:
                                    switch (i10) {
                                        case Place.TYPE_JEWELRY_STORE /* 52 */:
                                        case Place.TYPE_LAUNDRY /* 53 */:
                                            _reportInvalidEOF(": was expecting closing '*/' for comment", JsonToken.NOT_AVAILABLE);
                                            break;
                                        case Place.TYPE_LAWYER /* 54 */:
                                        case Place.TYPE_LIBRARY /* 55 */:
                                            break;
                                        default:
                                            _reportInvalidEOF(": was expecting rest of token (internal state: " + this._minorState + ")", this._currToken);
                                            return jsonToken;
                                    }
                                    return _eofAsNextToken();
                            }
                    }
            }
        }
        return _eofAsNextToken();
    }

    protected JsonToken _reportErrorToken(String str) {
        _reportError("Unrecognized token '%s': was expecting %s", this._textBuffer.contentsAsString(), _validJsonTokenList());
        return JsonToken.NOT_AVAILABLE;
    }

    protected JsonToken _startAposString() {
        int i10 = this._inputPtr;
        char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = _icUTF8;
        int min = Math.min(this._inputEnd, emptyAndGetCurrentSegment.length + i10);
        byte[] bArr = this._inputBuffer;
        int i11 = 0;
        while (i10 < min) {
            int i12 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            if (i12 == 39) {
                this._inputPtr = i10 + 1;
                this._textBuffer.setCurrentLength(i11);
                return _valueComplete(JsonToken.VALUE_STRING);
            }
            if (iArr[i12] != 0) {
                break;
            }
            i10++;
            emptyAndGetCurrentSegment[i11] = (char) i12;
            i11++;
        }
        this._textBuffer.setCurrentLength(i11);
        this._inputPtr = i10;
        return _finishAposString();
    }

    protected JsonToken _startFalseToken() {
        int i10;
        int i11 = this._inputPtr;
        if (i11 + 4 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i12 = i11 + 1;
            if (bArr[i11] == 97) {
                int i13 = i11 + 2;
                if (bArr[i12] == 108) {
                    int i14 = i11 + 3;
                    if (bArr[i13] == 115) {
                        int i15 = i11 + 4;
                        if (bArr[i14] == 101 && ((i10 = bArr[i15] & UnsignedBytes.MAX_VALUE) < 48 || i10 == 93 || i10 == 125)) {
                            this._inputPtr = i15;
                            return _valueComplete(JsonToken.VALUE_FALSE);
                        }
                    }
                }
            }
        }
        this._minorState = 18;
        return _finishKeywordToken("false", 1, JsonToken.VALUE_FALSE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        r3 = r3 & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r9 != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        reportUnexpectedNumberChar(r3, "Decimal point not followed by a digit");
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00ee -> B:39:0x009a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected JsonToken _startFloat(char[] cArr, int i10, int i11) {
        int i12;
        int i13;
        int i14 = 0;
        if (i11 == 46) {
            if (i10 >= cArr.length) {
                cArr = this._textBuffer.expandCurrentSegment();
            }
            cArr[i10] = '.';
            i10++;
            i13 = 0;
            while (true) {
                int i15 = this._inputPtr;
                if (i15 >= this._inputEnd) {
                    this._textBuffer.setCurrentLength(i10);
                    this._minorState = 30;
                    this._fractLength = i13;
                    JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken;
                    return jsonToken;
                }
                byte[] bArr = this._inputBuffer;
                this._inputPtr = i15 + 1;
                byte b10 = bArr[i15];
                if (b10 < 48 || b10 > 57) {
                    break;
                }
                if (i10 >= cArr.length) {
                    cArr = this._textBuffer.expandCurrentSegment();
                }
                cArr[i10] = (char) b10;
                i13++;
                i10++;
            }
        } else {
            i12 = i11;
            i13 = 0;
        }
        this._fractLength = i13;
        if (i12 == 101 || i12 == 69) {
            if (i10 >= cArr.length) {
                cArr = this._textBuffer.expandCurrentSegment();
            }
            int i16 = i10 + 1;
            cArr[i10] = (char) i12;
            int i17 = this._inputPtr;
            if (i17 >= this._inputEnd) {
                this._textBuffer.setCurrentLength(i16);
                this._minorState = 31;
                this._expLength = 0;
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken2;
                return jsonToken2;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i17 + 1;
            byte b11 = bArr2[i17];
            if (b11 == 45 || b11 == 43) {
                if (i16 >= cArr.length) {
                    cArr = this._textBuffer.expandCurrentSegment();
                }
                i10 += 2;
                cArr[i16] = (char) b11;
                int i18 = this._inputPtr;
                if (i18 >= this._inputEnd) {
                    this._textBuffer.setCurrentLength(i10);
                    this._minorState = 32;
                    this._expLength = 0;
                    JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken3;
                    return jsonToken3;
                }
                byte[] bArr3 = this._inputBuffer;
                this._inputPtr = i18 + 1;
                b11 = bArr3[i18];
                if (b11 >= 48 || b11 > 57) {
                    int i19 = b11 & UnsignedBytes.MAX_VALUE;
                    if (i14 == 0) {
                        reportUnexpectedNumberChar(i19, "Exponent indicator not followed by a digit");
                    }
                } else {
                    i14++;
                    if (i10 >= cArr.length) {
                        cArr = this._textBuffer.expandCurrentSegment();
                    }
                    i16 = i10 + 1;
                    cArr[i10] = (char) b11;
                    int i20 = this._inputPtr;
                    if (i20 >= this._inputEnd) {
                        this._textBuffer.setCurrentLength(i16);
                        this._minorState = 32;
                        this._expLength = i14;
                        JsonToken jsonToken4 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken4;
                        return jsonToken4;
                    }
                    byte[] bArr4 = this._inputBuffer;
                    this._inputPtr = i20 + 1;
                    b11 = bArr4[i20];
                }
            }
            i10 = i16;
            if (b11 >= 48) {
            }
            int i192 = b11 & UnsignedBytes.MAX_VALUE;
            if (i14 == 0) {
            }
        }
        this._inputPtr--;
        this._textBuffer.setCurrentLength(i10);
        this._expLength = i14;
        return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
    }

    protected JsonToken _startFloatThatStartsWithPeriod() {
        this._numberNegative = false;
        this._intLength = 0;
        return _startFloat(this._textBuffer.emptyAndGetCurrentSegment(), 0, 46);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected JsonToken _startNegativeNumber() {
        int i10;
        this._numberNegative = true;
        int i11 = this._inputPtr;
        if (i11 >= this._inputEnd) {
            this._minorState = 23;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i11 + 1;
        int i12 = bArr[i11] & UnsignedBytes.MAX_VALUE;
        int i13 = 2;
        if (i12 > 48) {
            if (i12 > 57) {
                if (i12 == 73) {
                    return _finishNonStdToken(3, 2);
                }
            }
            char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
            emptyAndGetCurrentSegment[0] = Soundex.SILENT_MARKER;
            emptyAndGetCurrentSegment[1] = (char) i12;
            i10 = this._inputPtr;
            if (i10 < this._inputEnd) {
                this._minorState = 26;
                this._textBuffer.setCurrentLength(2);
                this._intLength = 1;
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken2;
                return jsonToken2;
            }
            int i14 = this._inputBuffer[i10];
            while (true) {
                if (i14 < 48) {
                    if (i14 == 46) {
                        this._intLength = i13 - 1;
                        this._inputPtr++;
                        return _startFloat(emptyAndGetCurrentSegment, i13, i14);
                    }
                } else if (i14 <= 57) {
                    if (i13 >= emptyAndGetCurrentSegment.length) {
                        emptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
                    }
                    int i15 = i13 + 1;
                    emptyAndGetCurrentSegment[i13] = (char) i14;
                    int i16 = this._inputPtr + 1;
                    this._inputPtr = i16;
                    if (i16 >= this._inputEnd) {
                        this._minorState = 26;
                        this._textBuffer.setCurrentLength(i15);
                        JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken3;
                        return jsonToken3;
                    }
                    i14 = this._inputBuffer[i16] & UnsignedBytes.MAX_VALUE;
                    i13 = i15;
                } else if (i14 == 101 || i14 == 69) {
                    this._intLength = i13 - 1;
                    this._inputPtr++;
                    return _startFloat(emptyAndGetCurrentSegment, i13, i14);
                }
            }
            this._intLength = i13 - 1;
            this._textBuffer.setCurrentLength(i13);
            return _valueComplete(JsonToken.VALUE_NUMBER_INT);
        }
        if (i12 == 48) {
            return _finishNumberLeadingNegZeroes();
        }
        reportUnexpectedNumberChar(i12, "expected digit (0-9) to follow minus sign, for valid numeric value");
        char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment2[0] = Soundex.SILENT_MARKER;
        emptyAndGetCurrentSegment2[1] = (char) i12;
        i10 = this._inputPtr;
        if (i10 < this._inputEnd) {
        }
    }

    protected JsonToken _startNullToken() {
        int i10;
        int i11 = this._inputPtr;
        if (i11 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i12 = i11 + 1;
            if (bArr[i11] == 117) {
                int i13 = i11 + 2;
                if (bArr[i12] == 108) {
                    int i14 = i11 + 3;
                    if (bArr[i13] == 108 && ((i10 = bArr[i14] & UnsignedBytes.MAX_VALUE) < 48 || i10 == 93 || i10 == 125)) {
                        this._inputPtr = i14;
                        return _valueComplete(JsonToken.VALUE_NULL);
                    }
                }
            }
        }
        this._minorState = 16;
        return _finishKeywordToken(BuildConfig.TRAVIS, 1, JsonToken.VALUE_NULL);
    }

    protected JsonToken _startNumberLeadingZero() {
        int i10 = this._inputPtr;
        if (i10 >= this._inputEnd) {
            this._minorState = 24;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i11 = i10 + 1;
        int i12 = this._inputBuffer[i10] & UnsignedBytes.MAX_VALUE;
        if (i12 < 48) {
            if (i12 == 46) {
                this._inputPtr = i11;
                this._intLength = 1;
                char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                emptyAndGetCurrentSegment[0] = PolyshapeWriter.KEY_POINT;
                return _startFloat(emptyAndGetCurrentSegment, 1, i12);
            }
        } else {
            if (i12 <= 57) {
                return _finishNumberLeadingZeroes();
            }
            if (i12 == 101 || i12 == 69) {
                this._inputPtr = i11;
                this._intLength = 1;
                char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                emptyAndGetCurrentSegment2[0] = PolyshapeWriter.KEY_POINT;
                return _startFloat(emptyAndGetCurrentSegment2, 1, i12);
            }
            if (i12 != 93 && i12 != 125) {
                reportUnexpectedNumberChar(i12, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
        }
        return _valueCompleteInt(0, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
    }

    protected JsonToken _startPositiveNumber(int i10) {
        this._numberNegative = false;
        char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment[0] = (char) i10;
        int i11 = this._inputPtr;
        if (i11 >= this._inputEnd) {
            this._minorState = 26;
            this._textBuffer.setCurrentLength(1);
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i12 = this._inputBuffer[i11] & UnsignedBytes.MAX_VALUE;
        int i13 = 1;
        while (true) {
            if (i12 < 48) {
                if (i12 == 46) {
                    this._intLength = i13;
                    this._inputPtr++;
                    return _startFloat(emptyAndGetCurrentSegment, i13, i12);
                }
            } else if (i12 <= 57) {
                if (i13 >= emptyAndGetCurrentSegment.length) {
                    emptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
                }
                int i14 = i13 + 1;
                emptyAndGetCurrentSegment[i13] = (char) i12;
                int i15 = this._inputPtr + 1;
                this._inputPtr = i15;
                if (i15 >= this._inputEnd) {
                    this._minorState = 26;
                    this._textBuffer.setCurrentLength(i14);
                    JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken2;
                    return jsonToken2;
                }
                i12 = this._inputBuffer[i15] & UnsignedBytes.MAX_VALUE;
                i13 = i14;
            } else if (i12 == 101 || i12 == 69) {
                this._intLength = i13;
                this._inputPtr++;
                return _startFloat(emptyAndGetCurrentSegment, i13, i12);
            }
        }
        this._intLength = i13;
        this._textBuffer.setCurrentLength(i13);
        return _valueComplete(JsonToken.VALUE_NUMBER_INT);
    }

    protected JsonToken _startString() {
        int i10 = this._inputPtr;
        char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = _icUTF8;
        int min = Math.min(this._inputEnd, emptyAndGetCurrentSegment.length + i10);
        byte[] bArr = this._inputBuffer;
        int i11 = 0;
        while (true) {
            if (i10 >= min) {
                break;
            }
            int i12 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            if (iArr[i12] == 0) {
                i10++;
                emptyAndGetCurrentSegment[i11] = (char) i12;
                i11++;
            } else if (i12 == 34) {
                this._inputPtr = i10 + 1;
                this._textBuffer.setCurrentLength(i11);
                return _valueComplete(JsonToken.VALUE_STRING);
            }
        }
        this._textBuffer.setCurrentLength(i11);
        this._inputPtr = i10;
        return _finishRegularString();
    }

    protected JsonToken _startTrueToken() {
        int i10;
        int i11 = this._inputPtr;
        if (i11 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i12 = i11 + 1;
            if (bArr[i11] == 114) {
                int i13 = i11 + 2;
                if (bArr[i12] == 117) {
                    int i14 = i11 + 3;
                    if (bArr[i13] == 101 && ((i10 = bArr[i14] & UnsignedBytes.MAX_VALUE) < 48 || i10 == 93 || i10 == 125)) {
                        this._inputPtr = i14;
                        return _valueComplete(JsonToken.VALUE_TRUE);
                    }
                }
            }
        }
        this._minorState = 17;
        return _finishKeywordToken("true", 1, JsonToken.VALUE_TRUE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001b, code lost:
    
        if (r4 != 44) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (r2._parsingContext.inRoot() != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if ((r2._features & com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_MISSING) == 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        r2._inputPtr--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        return _valueComplete(com.fasterxml.jackson.core.JsonToken.VALUE_NULL);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002a, code lost:
    
        if (r2._parsingContext.inArray() == false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected JsonToken _startUnexpectedValue(boolean z10, int i10) {
        if (i10 != 39) {
            if (i10 == 73) {
                return _finishNonStdToken(1, 1);
            }
            if (i10 == 78) {
                return _finishNonStdToken(0, 1);
            }
            if (i10 != 93) {
                if (i10 != 125) {
                    if (i10 == 43) {
                        return _finishNonStdToken(2, 1);
                    }
                }
            }
        } else if ((this._features & FEAT_MASK_ALLOW_SINGLE_QUOTES) != 0) {
            return _startAposString();
        }
        _reportUnexpectedChar(i10, "expected a valid value " + _validJsonValueList());
        return null;
    }

    @Override // com.fasterxml.jackson.core.async.NonBlockingInputFeeder
    public void endOfInput() {
        this._endOfInput = true;
    }

    @Override // com.fasterxml.jackson.core.async.ByteArrayFeeder
    public void feedInput(byte[] bArr, int i10, int i11) {
        int i12 = this._inputPtr;
        int i13 = this._inputEnd;
        if (i12 < i13) {
            _reportError("Still have %d undecoded bytes, should not call 'feedInput'", Integer.valueOf(i13 - i12));
        }
        if (i11 < i10) {
            _reportError("Input end (%d) may not be before start (%d)", Integer.valueOf(i11), Integer.valueOf(i10));
        }
        if (this._endOfInput) {
            _reportError("Already closed, can not feed more input");
        }
        this._currInputProcessed += this._origBufferLen;
        this._currInputRowStart = i10 - (this._inputEnd - this._currInputRowStart);
        this._currBufferStart = i10;
        this._inputBuffer = bArr;
        this._inputPtr = i10;
        this._inputEnd = i11;
        this._origBufferLen = i11 - i10;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public ByteArrayFeeder getNonBlockingInputFeeder() {
        return this;
    }

    @Override // com.fasterxml.jackson.core.async.NonBlockingInputFeeder
    public final boolean needMoreInput() {
        return this._inputPtr >= this._inputEnd && !this._endOfInput;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public JsonToken nextToken() {
        int i10 = this._inputPtr;
        if (i10 >= this._inputEnd) {
            if (this._closed) {
                return null;
            }
            return this._endOfInput ? this._currToken == JsonToken.NOT_AVAILABLE ? _finishTokenWithEOF() : _eofAsNextToken() : JsonToken.NOT_AVAILABLE;
        }
        if (this._currToken == JsonToken.NOT_AVAILABLE) {
            return _finishToken();
        }
        this._numTypesValid = 0;
        this._tokenInputTotal = this._currInputProcessed + i10;
        this._binaryValue = null;
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i10 + 1;
        int i11 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        switch (this._majorState) {
            case 0:
                return _startDocument(i11);
            case 1:
                return _startValue(i11);
            case 2:
                return _startFieldName(i11);
            case 3:
                return _startFieldNameAfterComma(i11);
            case 4:
                return _startValueExpectColon(i11);
            case 5:
                return _startValue(i11);
            case 6:
                return _startValueExpectComma(i11);
            default:
                VersionUtil.throwInternal();
                return null;
        }
    }

    @Override // com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase, com.fasterxml.jackson.core.JsonParser
    public int releaseBuffered(OutputStream outputStream) {
        int i10 = this._inputEnd;
        int i11 = this._inputPtr;
        int i12 = i10 - i11;
        if (i12 > 0) {
            outputStream.write(this._inputBuffer, i11, i12);
        }
        return i12;
    }
}
