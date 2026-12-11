package com.google.zxing.aztec;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;

/* loaded from: classes3.dex */
public final class AztecReader implements Reader {
    @Override // com.google.zxing.Reader
    public void reset() {
    }

    @Override // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap) throws NotFoundException, FormatException {
        return decode(binaryBitmap, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062 A[LOOP:0: B:16:0x0060->B:17:0x0062, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    @Override // com.google.zxing.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.zxing.Result decode(com.google.zxing.BinaryBitmap r14, java.util.Map<com.google.zxing.DecodeHintType, ?> r15) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            r13 = this;
            com.google.zxing.aztec.detector.Detector r1 = new com.google.zxing.aztec.detector.Detector
            com.google.zxing.common.BitMatrix r14 = r14.getBlackMatrix()
            r1.<init>(r14)
            r14 = 0
            r2 = 0
            com.google.zxing.aztec.AztecDetectorResult r0 = r1.detect(r14)     // Catch: com.google.zxing.FormatException -> L25 com.google.zxing.NotFoundException -> L2b
            com.google.zxing.ResultPoint[] r3 = r0.getPoints()     // Catch: com.google.zxing.FormatException -> L25 com.google.zxing.NotFoundException -> L2b
            com.google.zxing.aztec.decoder.Decoder r4 = new com.google.zxing.aztec.decoder.Decoder     // Catch: com.google.zxing.FormatException -> L21 com.google.zxing.NotFoundException -> L23
            r4.<init>()     // Catch: com.google.zxing.FormatException -> L21 com.google.zxing.NotFoundException -> L23
            com.google.zxing.common.DecoderResult r0 = r4.decode(r0)     // Catch: com.google.zxing.FormatException -> L21 com.google.zxing.NotFoundException -> L23
            r4 = r2
            r2 = r0
            r0 = r3
            r3 = r4
            goto L31
        L21:
            r0 = move-exception
            goto L27
        L23:
            r0 = move-exception
            goto L2d
        L25:
            r0 = move-exception
            r3 = r2
        L27:
            r4 = r0
            r0 = r3
            r3 = r2
            goto L31
        L2b:
            r0 = move-exception
            r3 = r2
        L2d:
            r4 = r3
            r3 = r0
            r0 = r4
            r4 = r2
        L31:
            if (r2 != 0) goto L52
            r0 = 1
            com.google.zxing.aztec.AztecDetectorResult r0 = r1.detect(r0)     // Catch: com.google.zxing.FormatException -> L47 com.google.zxing.NotFoundException -> L49
            com.google.zxing.ResultPoint[] r1 = r0.getPoints()     // Catch: com.google.zxing.FormatException -> L47 com.google.zxing.NotFoundException -> L49
            com.google.zxing.aztec.decoder.Decoder r2 = new com.google.zxing.aztec.decoder.Decoder     // Catch: com.google.zxing.FormatException -> L47 com.google.zxing.NotFoundException -> L49
            r2.<init>()     // Catch: com.google.zxing.FormatException -> L47 com.google.zxing.NotFoundException -> L49
            com.google.zxing.common.DecoderResult r2 = r2.decode(r0)     // Catch: com.google.zxing.FormatException -> L47 com.google.zxing.NotFoundException -> L49
            r9 = r1
            goto L53
        L47:
            r0 = move-exception
            goto L4a
        L49:
            r0 = move-exception
        L4a:
            r14 = r0
            if (r3 != 0) goto L51
            if (r4 == 0) goto L50
            throw r4
        L50:
            throw r14
        L51:
            throw r3
        L52:
            r9 = r0
        L53:
            if (r15 == 0) goto L6a
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK
            java.lang.Object r15 = r15.get(r0)
            com.google.zxing.ResultPointCallback r15 = (com.google.zxing.ResultPointCallback) r15
            if (r15 == 0) goto L6a
            int r0 = r9.length
        L60:
            if (r14 >= r0) goto L6a
            r1 = r9[r14]
            r15.foundPossibleResultPoint(r1)
            int r14 = r14 + 1
            goto L60
        L6a:
            com.google.zxing.Result r5 = new com.google.zxing.Result
            java.lang.String r6 = r2.getText()
            byte[] r7 = r2.getRawBytes()
            int r8 = r2.getNumBits()
            com.google.zxing.BarcodeFormat r10 = com.google.zxing.BarcodeFormat.AZTEC
            long r11 = java.lang.System.currentTimeMillis()
            r5.<init>(r6, r7, r8, r9, r10, r11)
            java.util.List r14 = r2.getByteSegments()
            if (r14 == 0) goto L8c
            com.google.zxing.ResultMetadataType r15 = com.google.zxing.ResultMetadataType.BYTE_SEGMENTS
            r5.putMetadata(r15, r14)
        L8c:
            java.lang.String r14 = r2.getECLevel()
            if (r14 == 0) goto L97
            com.google.zxing.ResultMetadataType r15 = com.google.zxing.ResultMetadataType.ERROR_CORRECTION_LEVEL
            r5.putMetadata(r15, r14)
        L97:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.AztecReader.decode(com.google.zxing.BinaryBitmap, java.util.Map):com.google.zxing.Result");
    }
}
