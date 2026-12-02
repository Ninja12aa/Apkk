package com.drew.metadata.iptc;

import com.drew.imaging.jpeg.JpegSegmentMetadataReader;
import com.drew.imaging.jpeg.JpegSegmentType;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.SequentialReader;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.StringValue;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;

/* loaded from: classes.dex */
public class IptcReader implements JpegSegmentMetadataReader {
    private static final byte IptcMarkerByte = 28;

    @Override // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public Iterable<JpegSegmentType> getSegmentTypes() {
        return Collections.singletonList(JpegSegmentType.APPD);
    }

    @Override // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public void readJpegSegments(Iterable<byte[]> iterable, Metadata metadata, JpegSegmentType jpegSegmentType) {
        for (byte[] bArr : iterable) {
            if (bArr.length != 0 && bArr[0] == 28) {
                extract(new SequentialByteArrayReader(bArr), metadata, bArr.length);
            }
        }
    }

    public void extract(SequentialReader sequentialReader, Metadata metadata, long j) {
        extract(sequentialReader, metadata, j, null);
    }

    public void extract(SequentialReader sequentialReader, Metadata metadata, long j, Directory directory) {
        IptcDirectory iptcDirectory = new IptcDirectory();
        metadata.addDirectory(iptcDirectory);
        if (directory != null) {
            iptcDirectory.setParent(directory);
        }
        int i = 0;
        while (i < j) {
            try {
                short uInt8 = sequentialReader.getUInt8();
                int i2 = i + 1;
                if (uInt8 != 28) {
                    if (i2 != j) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid IPTC tag marker at offset ");
                        sb.append(i2 - 1);
                        sb.append(". Expected '0x");
                        sb.append(Integer.toHexString(28));
                        sb.append("' but got '0x");
                        sb.append(Integer.toHexString(uInt8));
                        sb.append("'.");
                        iptcDirectory.addError(sb.toString());
                        return;
                    }
                    return;
                }
                if (i2 + 4 > j) {
                    iptcDirectory.addError("Too few bytes remain for a valid IPTC tag");
                    return;
                }
                try {
                    short uInt82 = sequentialReader.getUInt8();
                    short uInt83 = sequentialReader.getUInt8();
                    int uInt16 = sequentialReader.getUInt16();
                    if (uInt16 > 32767) {
                        uInt16 = ((uInt16 & 32767) << 16) | sequentialReader.getUInt16();
                        i2 += 2;
                    }
                    int i3 = uInt16;
                    i = i2 + 4 + i3;
                    if (i > j) {
                        iptcDirectory.addError("Data for tag extends beyond end of IPTC segment");
                        return;
                    } else {
                        try {
                            processTag(sequentialReader, iptcDirectory, uInt82, uInt83, i3);
                        } catch (IOException unused) {
                            iptcDirectory.addError("Error processing IPTC tag");
                            return;
                        }
                    }
                } catch (IOException unused2) {
                    iptcDirectory.addError("IPTC data segment ended mid-way through tag descriptor");
                    return;
                }
            } catch (IOException unused3) {
                iptcDirectory.addError("Unable to read starting byte of IPTC tag");
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0026, code lost:
    
        if (r6 != 582) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void processTag(SequentialReader sequentialReader, Directory directory, int i, int i2, int i3) throws IOException {
        Charset forName;
        StringValue stringValue;
        StringValue[] stringValueArr;
        int i4 = (i << 8) | i2;
        if (i3 == 0) {
            directory.setString(i4, "");
            return;
        }
        if (i4 != 256 && i4 != 278) {
            if (i4 == 346) {
                byte[] bytes = sequentialReader.getBytes(i3);
                String convertISO2022CharsetToJavaCharset = Iso2022Converter.convertISO2022CharsetToJavaCharset(bytes);
                if (convertISO2022CharsetToJavaCharset == null) {
                    convertISO2022CharsetToJavaCharset = new String(bytes);
                }
                directory.setString(i4, convertISO2022CharsetToJavaCharset);
                return;
            }
            if (i4 != 378 && i4 != 512) {
                if (i4 == 522) {
                    directory.setInt(i4, sequentialReader.getUInt8());
                    sequentialReader.skip(i3 - 1);
                    return;
                }
            }
        }
        if (i3 >= 2) {
            int uInt16 = sequentialReader.getUInt16();
            sequentialReader.skip(i3 - 2);
            directory.setInt(i4, uInt16);
            return;
        }
        String string = directory.getString(IptcDirectory.TAG_CODED_CHARACTER_SET);
        if (string != null) {
            try {
                forName = Charset.forName(string);
            } catch (Throwable unused) {
            }
            if (string == null) {
                stringValue = sequentialReader.getStringValue(i3, forName);
            } else {
                byte[] bytes2 = sequentialReader.getBytes(i3);
                Charset guessCharSet = Iso2022Converter.guessCharSet(bytes2);
                stringValue = guessCharSet != null ? new StringValue(bytes2, guessCharSet) : new StringValue(bytes2, null);
            }
            if (!directory.containsTag(i4)) {
                StringValue[] stringValueArray = directory.getStringValueArray(i4);
                if (stringValueArray == null) {
                    stringValueArr = new StringValue[1];
                } else {
                    StringValue[] stringValueArr2 = new StringValue[stringValueArray.length + 1];
                    System.arraycopy(stringValueArray, 0, stringValueArr2, 0, stringValueArray.length);
                    stringValueArr = stringValueArr2;
                }
                stringValueArr[stringValueArr.length - 1] = stringValue;
                directory.setStringValueArray(i4, stringValueArr);
                return;
            }
            directory.setStringValue(i4, stringValue);
            return;
        }
        forName = null;
        if (string == null) {
        }
        if (!directory.containsTag(i4)) {
        }
    }
}
