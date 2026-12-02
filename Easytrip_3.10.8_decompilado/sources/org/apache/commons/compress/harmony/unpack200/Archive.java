package org.apache.commons.compress.harmony.unpack200;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;
import java.util.zip.GZIPInputStream;
import org.apache.commons.compress.harmony.pack200.Pack200Exception;

/* loaded from: classes4.dex */
public class Archive {
    private boolean deflateHint;
    private String inputFileName;
    private InputStream inputStream;
    private FileOutputStream logFile;
    private int logLevel = 1;
    private String outputFileName;
    private final JarOutputStream outputStream;
    private boolean overrideDeflateHint;
    private boolean removePackFile;

    public Archive(String str, String str2) throws FileNotFoundException, IOException {
        this.inputFileName = str;
        this.outputFileName = str2;
        this.inputStream = new FileInputStream(str);
        this.outputStream = new JarOutputStream(new BufferedOutputStream(new FileOutputStream(str2)));
    }

    public Archive(InputStream inputStream, JarOutputStream jarOutputStream) throws IOException {
        this.inputStream = inputStream;
        this.outputStream = jarOutputStream;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:1|2|3|(2:5|(1:7)(2:8|9))|11|(1:13)(1:83)|14|(1:16)|17|18|(4:21|(2:23|24)(1:26)|25|19)|27|28|(9:30|(2:31|(4:33|(2:36|34)|37|38)(0))|40|41|42|43|(2:55|56)|45|(3:47|(1:49)|(1:53)(2:51|52))(1:54))(2:63|(10:66|(1:68)(1:82)|69|(1:71)|72|(1:74)|75|(3:77|78|79)(1:81)|80|64))|39|40|41|42|43|(0)|45|(0)(0)|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0170 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void unpack() throws Pack200Exception, IOException {
        FileOutputStream fileOutputStream;
        this.outputStream.setComment("PACK200");
        try {
            if (!this.inputStream.markSupported()) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.inputStream);
                this.inputStream = bufferedInputStream;
                if (!bufferedInputStream.markSupported()) {
                    throw new IllegalStateException();
                }
            }
            this.inputStream.mark(2);
            if (((this.inputStream.read() & 255) | ((this.inputStream.read() & 255) << 8)) == 35615) {
                this.inputStream.reset();
                this.inputStream = new BufferedInputStream(new GZIPInputStream(this.inputStream));
            } else {
                this.inputStream.reset();
            }
            this.inputStream.mark(4);
            int[] iArr = {202, 254, 208, 13};
            int[] iArr2 = new int[4];
            for (int i = 0; i < 4; i++) {
                iArr2[i] = this.inputStream.read();
            }
            boolean z = false;
            for (int i2 = 0; i2 < 4; i2++) {
                if (iArr2[i2] != iArr[i2]) {
                    z = true;
                }
            }
            this.inputStream.reset();
            if (z) {
                JarInputStream jarInputStream = new JarInputStream(this.inputStream);
                while (true) {
                    JarEntry nextJarEntry = jarInputStream.getNextJarEntry();
                    if (nextJarEntry != null) {
                        this.outputStream.putNextEntry(nextJarEntry);
                        byte[] bArr = new byte[16384];
                        for (int read = jarInputStream.read(bArr); read != -1; read = jarInputStream.read(bArr)) {
                            this.outputStream.write(bArr, 0, read);
                        }
                        this.outputStream.closeEntry();
                    }
                }
                this.inputStream.close();
                this.outputStream.close();
                fileOutputStream = this.logFile;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused) {
                    }
                }
                if (this.removePackFile) {
                    return;
                }
                if (!(this.inputFileName != null ? new File(this.inputFileName).delete() : false)) {
                    throw new Pack200Exception("Failed to delete the input file.");
                }
                return;
            }
            int i3 = 0;
            while (available(this.inputStream)) {
                i3++;
                Segment segment = new Segment();
                segment.setLogLevel(this.logLevel);
                OutputStream outputStream = this.logFile;
                if (outputStream == null) {
                    outputStream = System.out;
                }
                segment.setLogStream(outputStream);
                segment.setPreRead(false);
                if (i3 == 1) {
                    segment.log(2, "Unpacking from " + this.inputFileName + " to " + this.outputFileName);
                }
                segment.log(2, "Reading segment " + i3);
                if (this.overrideDeflateHint) {
                    segment.overrideDeflateHint(this.deflateHint);
                }
                segment.unpack(this.inputStream, this.outputStream);
                this.outputStream.flush();
                InputStream inputStream = this.inputStream;
                if (inputStream instanceof FileInputStream) {
                    this.inputFileName = ((FileInputStream) inputStream).getFD().toString();
                }
            }
            this.inputStream.close();
            this.outputStream.close();
            fileOutputStream = this.logFile;
            if (fileOutputStream != null) {
            }
            if (this.removePackFile) {
            }
        } finally {
        }
    }

    private boolean available(InputStream inputStream) throws IOException {
        inputStream.mark(1);
        int read = inputStream.read();
        inputStream.reset();
        return read != -1;
    }

    public void setRemovePackFile(boolean z) {
        this.removePackFile = z;
    }

    public void setVerbose(boolean z) {
        if (z) {
            this.logLevel = 2;
        } else if (this.logLevel == 2) {
            this.logLevel = 1;
        }
    }

    public void setQuiet(boolean z) {
        if (z) {
            this.logLevel = 0;
        } else if (this.logLevel == 0) {
            this.logLevel = 0;
        }
    }

    public void setLogFile(String str) throws FileNotFoundException {
        this.logFile = new FileOutputStream(str);
    }

    public void setLogFile(String str, boolean z) throws FileNotFoundException {
        this.logFile = new FileOutputStream(str, z);
    }

    public void setDeflateHint(boolean z) {
        this.overrideDeflateHint = true;
        this.deflateHint = z;
    }
}
