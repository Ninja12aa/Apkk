package org.apache.commons.io.output;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

/* loaded from: classes3.dex */
public class ProxyWriter extends FilterWriter {
    public ProxyWriter(Writer writer) {
        super(writer);
    }

    protected void afterWrite(int i10) {
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c10) {
        try {
            beforeWrite(1);
            ((FilterWriter) this).out.append(c10);
            afterWrite(1);
        } catch (IOException e10) {
            handleIOException(e10);
        }
        return this;
    }

    protected void beforeWrite(int i10) {
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            ((FilterWriter) this).out.close();
        } catch (IOException e10) {
            handleIOException(e10);
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Flushable
    public void flush() {
        try {
            ((FilterWriter) this).out.flush();
        } catch (IOException e10) {
            handleIOException(e10);
        }
    }

    protected void handleIOException(IOException iOException) {
        throw iOException;
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(int i10) {
        try {
            beforeWrite(1);
            ((FilterWriter) this).out.write(i10);
            afterWrite(1);
        } catch (IOException e10) {
            handleIOException(e10);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        int length;
        if (charSequence != null) {
            try {
                length = charSequence.length();
            } catch (IOException e10) {
                handleIOException(e10);
            }
        } else {
            length = 0;
        }
        beforeWrite(length);
        ((FilterWriter) this).out.append(charSequence);
        afterWrite(length);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) {
        int length;
        if (str != null) {
            try {
                length = str.length();
            } catch (IOException e10) {
                handleIOException(e10);
                return;
            }
        } else {
            length = 0;
        }
        beforeWrite(length);
        ((FilterWriter) this).out.write(str);
        afterWrite(length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i10, int i11) {
        int i12 = i11 - i10;
        try {
            beforeWrite(i12);
            ((FilterWriter) this).out.append(charSequence, i10, i11);
            afterWrite(i12);
        } catch (IOException e10) {
            handleIOException(e10);
        }
        return this;
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String str, int i10, int i11) {
        try {
            beforeWrite(i11);
            ((FilterWriter) this).out.write(str, i10, i11);
            afterWrite(i11);
        } catch (IOException e10) {
            handleIOException(e10);
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        int length;
        if (cArr != null) {
            try {
                length = cArr.length;
            } catch (IOException e10) {
                handleIOException(e10);
                return;
            }
        } else {
            length = 0;
        }
        beforeWrite(length);
        ((FilterWriter) this).out.write(cArr);
        afterWrite(length);
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        try {
            beforeWrite(i11);
            ((FilterWriter) this).out.write(cArr, i10, i11);
            afterWrite(i11);
        } catch (IOException e10) {
            handleIOException(e10);
        }
    }
}
