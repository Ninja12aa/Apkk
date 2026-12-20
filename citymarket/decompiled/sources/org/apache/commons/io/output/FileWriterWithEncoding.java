package org.apache.commons.io.output;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
public class FileWriterWithEncoding extends Writer {
    private final Writer out;

    public FileWriterWithEncoding(File file, String str) {
        this(file, str, false);
    }

    private static Writer initWriter(File file, Object obj, boolean z10) {
        FileOutputStream fileOutputStream;
        if (file == null) {
            throw new NullPointerException("File is missing");
        }
        if (obj == null) {
            throw new NullPointerException("Encoding is missing");
        }
        boolean exists = file.exists();
        try {
            fileOutputStream = new FileOutputStream(file, z10);
        } catch (IOException e10) {
            e = e10;
            fileOutputStream = null;
        } catch (RuntimeException e11) {
            e = e11;
            fileOutputStream = null;
        }
        try {
            return obj instanceof Charset ? new OutputStreamWriter(fileOutputStream, (Charset) obj) : obj instanceof CharsetEncoder ? new OutputStreamWriter(fileOutputStream, (CharsetEncoder) obj) : new OutputStreamWriter(fileOutputStream, (String) obj);
        } catch (IOException e12) {
            e = e12;
            IOUtils.closeQuietly((Writer) null);
            IOUtils.closeQuietly((OutputStream) fileOutputStream);
            if (!exists) {
                FileUtils.deleteQuietly(file);
            }
            throw e;
        } catch (RuntimeException e13) {
            e = e13;
            IOUtils.closeQuietly((Writer) null);
            IOUtils.closeQuietly((OutputStream) fileOutputStream);
            if (!exists) {
                FileUtils.deleteQuietly(file);
            }
            throw e;
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.out.close();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        this.out.flush();
    }

    @Override // java.io.Writer
    public void write(int i10) {
        this.out.write(i10);
    }

    public FileWriterWithEncoding(File file, String str, boolean z10) {
        this.out = initWriter(file, str, z10);
    }

    @Override // java.io.Writer
    public void write(String str) {
        this.out.write(str);
    }

    public FileWriterWithEncoding(File file, Charset charset) {
        this(file, charset, false);
    }

    @Override // java.io.Writer
    public void write(String str, int i10, int i11) {
        this.out.write(str, i10, i11);
    }

    public FileWriterWithEncoding(File file, Charset charset, boolean z10) {
        this.out = initWriter(file, charset, z10);
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        this.out.write(cArr);
    }

    public FileWriterWithEncoding(File file, CharsetEncoder charsetEncoder) {
        this(file, charsetEncoder, false);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        this.out.write(cArr, i10, i11);
    }

    public FileWriterWithEncoding(File file, CharsetEncoder charsetEncoder, boolean z10) {
        this.out = initWriter(file, charsetEncoder, z10);
    }

    public FileWriterWithEncoding(String str, String str2) {
        this(new File(str), str2, false);
    }

    public FileWriterWithEncoding(String str, String str2, boolean z10) {
        this(new File(str), str2, z10);
    }

    public FileWriterWithEncoding(String str, Charset charset) {
        this(new File(str), charset, false);
    }

    public FileWriterWithEncoding(String str, Charset charset, boolean z10) {
        this(new File(str), charset, z10);
    }

    public FileWriterWithEncoding(String str, CharsetEncoder charsetEncoder) {
        this(new File(str), charsetEncoder, false);
    }

    public FileWriterWithEncoding(String str, CharsetEncoder charsetEncoder, boolean z10) {
        this(new File(str), charsetEncoder, z10);
    }
}
