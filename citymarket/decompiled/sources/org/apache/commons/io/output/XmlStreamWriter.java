package org.apache.commons.io.output;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.io.input.XmlStreamReader;

/* loaded from: classes3.dex */
public class XmlStreamWriter extends Writer {
    private static final int BUFFER_SIZE = 4096;
    static final Pattern ENCODING_PATTERN = XmlStreamReader.ENCODING_PATTERN;
    private final String defaultEncoding;
    private String encoding;
    private final OutputStream out;
    private Writer writer;
    private StringWriter xmlPrologWriter;

    public XmlStreamWriter(File file) {
        this(file, (String) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (r0.length() >= 4096) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void detectEncoding(char[] cArr, int i10, int i11) {
        String str;
        StringBuffer buffer = this.xmlPrologWriter.getBuffer();
        int length = buffer.length() + i11 > 4096 ? 4096 - buffer.length() : i11;
        this.xmlPrologWriter.write(cArr, i10, length);
        if (buffer.length() < 5) {
            return;
        }
        if (buffer.substring(0, 5).equals("<?xml")) {
            int indexOf = buffer.indexOf("?>");
            if (indexOf > 0) {
                Matcher matcher = ENCODING_PATTERN.matcher(buffer.substring(0, indexOf));
                if (matcher.find()) {
                    String upperCase = matcher.group(1).toUpperCase();
                    this.encoding = upperCase;
                    str = upperCase.substring(1, upperCase.length() - 1);
                    this.encoding = str;
                    if (this.encoding == null) {
                        this.xmlPrologWriter = null;
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(this.out, this.encoding);
                        this.writer = outputStreamWriter;
                        outputStreamWriter.write(buffer.toString());
                        if (i11 > length) {
                            this.writer.write(cArr, i10 + length, i11 - length);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        str = this.defaultEncoding;
        this.encoding = str;
        if (this.encoding == null) {
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.writer == null) {
            this.encoding = this.defaultEncoding;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(this.out, this.encoding);
            this.writer = outputStreamWriter;
            outputStreamWriter.write(this.xmlPrologWriter.toString());
        }
        this.writer.close();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Writer writer = this.writer;
        if (writer != null) {
            writer.flush();
        }
    }

    public String getDefaultEncoding() {
        return this.defaultEncoding;
    }

    public String getEncoding() {
        return this.encoding;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        if (this.xmlPrologWriter != null) {
            detectEncoding(cArr, i10, i11);
        } else {
            this.writer.write(cArr, i10, i11);
        }
    }

    public XmlStreamWriter(File file, String str) {
        this(new FileOutputStream(file), str);
    }

    public XmlStreamWriter(OutputStream outputStream) {
        this(outputStream, (String) null);
    }

    public XmlStreamWriter(OutputStream outputStream, String str) {
        this.xmlPrologWriter = new StringWriter(4096);
        this.out = outputStream;
        this.defaultEncoding = str == null ? "UTF-8" : str;
    }
}
