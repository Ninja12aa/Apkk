package org.apache.commons.io.input;

import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
public class ReversedLinesFileReader implements Closeable {
    private final int avoidNewlineSplitBufferSize;
    private final int blockSize;
    private final int byteDecrement;
    private FilePart currentFilePart;
    private final String encoding;
    private final byte[][] newLineSequences;
    private final RandomAccessFile randomAccessFile;
    private final long totalBlockCount;
    private final long totalByteLength;
    private boolean trailingNewlineOfFileSkipped;

    private class FilePart {
        private int currentLastBytePos;
        private final byte[] data;
        private byte[] leftOver;
        private final long no;

        private FilePart(long j10, int i10, byte[] bArr) {
            this.no = j10;
            byte[] bArr2 = new byte[(bArr != null ? bArr.length : 0) + i10];
            this.data = bArr2;
            long j11 = (j10 - 1) * ReversedLinesFileReader.this.blockSize;
            if (j10 > 0) {
                ReversedLinesFileReader.this.randomAccessFile.seek(j11);
                if (ReversedLinesFileReader.this.randomAccessFile.read(bArr2, 0, i10) != i10) {
                    throw new IllegalStateException("Count of requested bytes and actually read bytes don't match");
                }
            }
            if (bArr != null) {
                System.arraycopy(bArr, 0, bArr2, i10, bArr.length);
            }
            this.currentLastBytePos = bArr2.length - 1;
            this.leftOver = null;
        }

        private void createLeftOver() {
            int i10 = this.currentLastBytePos + 1;
            if (i10 > 0) {
                byte[] bArr = new byte[i10];
                this.leftOver = bArr;
                System.arraycopy(this.data, 0, bArr, 0, i10);
            } else {
                this.leftOver = null;
            }
            this.currentLastBytePos = -1;
        }

        private int getNewLineMatchByteCount(byte[] bArr, int i10) {
            for (byte[] bArr2 : ReversedLinesFileReader.this.newLineSequences) {
                boolean z10 = true;
                for (int length = bArr2.length - 1; length >= 0; length--) {
                    int length2 = (i10 + length) - (bArr2.length - 1);
                    z10 &= length2 >= 0 && bArr[length2] == bArr2[length];
                }
                if (z10) {
                    return bArr2.length;
                }
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String readLine() {
            String str;
            byte[] bArr;
            boolean z10 = this.no == 1;
            int i10 = this.currentLastBytePos;
            while (i10 > -1) {
                if (z10 || i10 >= ReversedLinesFileReader.this.avoidNewlineSplitBufferSize) {
                    int newLineMatchByteCount = getNewLineMatchByteCount(this.data, i10);
                    if (newLineMatchByteCount > 0) {
                        int i11 = i10 + 1;
                        int i12 = (this.currentLastBytePos - i11) + 1;
                        if (i12 < 0) {
                            throw new IllegalStateException("Unexpected negative line length=" + i12);
                        }
                        byte[] bArr2 = new byte[i12];
                        System.arraycopy(this.data, i11, bArr2, 0, i12);
                        str = new String(bArr2, ReversedLinesFileReader.this.encoding);
                        this.currentLastBytePos = i10 - newLineMatchByteCount;
                        if (!z10 && (bArr = this.leftOver) != null) {
                            String str2 = new String(bArr, ReversedLinesFileReader.this.encoding);
                            this.leftOver = null;
                            return str2;
                        }
                    }
                    i10 -= ReversedLinesFileReader.this.byteDecrement;
                    if (i10 < 0) {
                    }
                }
                createLeftOver();
            }
            str = null;
            return !z10 ? str : str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public FilePart rollOver() {
            if (this.currentLastBytePos > -1) {
                throw new IllegalStateException("Current currentLastCharPos unexpectedly positive... last readLine() should have returned something! currentLastCharPos=" + this.currentLastBytePos);
            }
            long j10 = this.no;
            if (j10 > 1) {
                ReversedLinesFileReader reversedLinesFileReader = ReversedLinesFileReader.this;
                return reversedLinesFileReader.new FilePart(j10 - 1, reversedLinesFileReader.blockSize, this.leftOver);
            }
            if (this.leftOver == null) {
                return null;
            }
            throw new IllegalStateException("Unexpected leftover of the last block: leftOverOfThisFilePart=" + new String(this.leftOver, ReversedLinesFileReader.this.encoding));
        }
    }

    public ReversedLinesFileReader(File file) {
        this(file, 4096, Charset.defaultCharset().toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.randomAccessFile.close();
    }

    public String readLine() {
        String readLine = this.currentFilePart.readLine();
        while (readLine == null) {
            FilePart rollOver = this.currentFilePart.rollOver();
            this.currentFilePart = rollOver;
            if (rollOver == null) {
                break;
            }
            readLine = rollOver.readLine();
        }
        if (!"".equals(readLine) || this.trailingNewlineOfFileSkipped) {
            return readLine;
        }
        this.trailingNewlineOfFileSkipped = true;
        return readLine();
    }

    public ReversedLinesFileReader(File file, int i10, String str) {
        int i11;
        Charset forName;
        this.trailingNewlineOfFileSkipped = false;
        this.blockSize = i10;
        this.encoding = str;
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        this.randomAccessFile = randomAccessFile;
        long length = randomAccessFile.length();
        this.totalByteLength = length;
        long j10 = i10;
        int i12 = (int) (length % j10);
        if (i12 > 0) {
            this.totalBlockCount = (length / j10) + 1;
        } else {
            this.totalBlockCount = length / j10;
            if (length > 0) {
                i11 = i10;
                this.currentFilePart = new FilePart(this.totalBlockCount, i11, null);
                forName = Charset.forName(str);
                if (forName.newEncoder().maxBytesPerChar() == 1.0f || forName == Charset.forName("UTF-8") || forName == Charset.forName("Shift_JIS")) {
                    this.byteDecrement = 1;
                } else {
                    if (forName == Charset.forName("UTF-16BE") && forName != Charset.forName("UTF-16LE")) {
                        if (forName == Charset.forName("UTF-16")) {
                            throw new UnsupportedEncodingException("For UTF-16, you need to specify the byte order (use UTF-16BE or UTF-16LE)");
                        }
                        throw new UnsupportedEncodingException("Encoding " + str + " is not supported yet (feel free to submit a patch)");
                    }
                    this.byteDecrement = 2;
                }
                byte[][] bArr = {IOUtils.LINE_SEPARATOR_WINDOWS.getBytes(str), IOUtils.LINE_SEPARATOR_UNIX.getBytes(str), "\r".getBytes(str)};
                this.newLineSequences = bArr;
                this.avoidNewlineSplitBufferSize = bArr[0].length;
            }
        }
        i11 = i12;
        this.currentFilePart = new FilePart(this.totalBlockCount, i11, null);
        forName = Charset.forName(str);
        if (forName.newEncoder().maxBytesPerChar() == 1.0f) {
            if (forName == Charset.forName("UTF-16BE")) {
            }
            this.byteDecrement = 2;
            byte[][] bArr2 = {IOUtils.LINE_SEPARATOR_WINDOWS.getBytes(str), IOUtils.LINE_SEPARATOR_UNIX.getBytes(str), "\r".getBytes(str)};
            this.newLineSequences = bArr2;
            this.avoidNewlineSplitBufferSize = bArr2[0].length;
        }
        this.byteDecrement = 1;
        byte[][] bArr22 = {IOUtils.LINE_SEPARATOR_WINDOWS.getBytes(str), IOUtils.LINE_SEPARATOR_UNIX.getBytes(str), "\r".getBytes(str)};
        this.newLineSequences = bArr22;
        this.avoidNewlineSplitBufferSize = bArr22[0].length;
    }
}
