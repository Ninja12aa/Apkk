package org.apache.commons.io.output;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
public class LockableFileWriter extends Writer {
    private static final String LCK = ".lck";
    private final File lockFile;
    private final Writer out;

    public LockableFileWriter(File file) {
        this(file, false, (String) null);
    }

    private void createLock() {
        synchronized (LockableFileWriter.class) {
            try {
                if (!this.lockFile.createNewFile()) {
                    throw new IOException("Can't write file, lock " + this.lockFile.getAbsolutePath() + " exists");
                }
                this.lockFile.deleteOnExit();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Writer initWriter(File file, String str, boolean z10) {
        FileOutputStream fileOutputStream;
        OutputStreamWriter outputStreamWriter;
        boolean exists = file.exists();
        try {
            if (str == null) {
                outputStreamWriter = new FileWriter(file.getAbsolutePath(), z10);
            } else {
                fileOutputStream = new FileOutputStream(file.getAbsolutePath(), z10);
                try {
                    outputStreamWriter = new OutputStreamWriter(fileOutputStream, str);
                } catch (IOException e10) {
                    e = e10;
                    IOUtils.closeQuietly((Writer) null);
                    IOUtils.closeQuietly((OutputStream) fileOutputStream);
                    FileUtils.deleteQuietly(this.lockFile);
                    if (!exists) {
                        FileUtils.deleteQuietly(file);
                    }
                    throw e;
                } catch (RuntimeException e11) {
                    e = e11;
                    IOUtils.closeQuietly((Writer) null);
                    IOUtils.closeQuietly((OutputStream) fileOutputStream);
                    FileUtils.deleteQuietly(this.lockFile);
                    if (!exists) {
                        FileUtils.deleteQuietly(file);
                    }
                    throw e;
                }
            }
            return outputStreamWriter;
        } catch (IOException e12) {
            e = e12;
            fileOutputStream = null;
        } catch (RuntimeException e13) {
            e = e13;
            fileOutputStream = null;
        }
    }

    private void testLockDir(File file) {
        if (!file.exists()) {
            throw new IOException("Could not find lockDir: " + file.getAbsolutePath());
        }
        if (file.canWrite()) {
            return;
        }
        throw new IOException("Could not write to lockDir: " + file.getAbsolutePath());
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.out.close();
        } finally {
            this.lockFile.delete();
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        this.out.flush();
    }

    @Override // java.io.Writer
    public void write(int i10) {
        this.out.write(i10);
    }

    public LockableFileWriter(File file, String str) {
        this(file, str, false, null);
    }

    @Override // java.io.Writer
    public void write(String str) {
        this.out.write(str);
    }

    public LockableFileWriter(File file, String str, boolean z10, String str2) {
        File absoluteFile = file.getAbsoluteFile();
        if (absoluteFile.getParentFile() != null) {
            FileUtils.forceMkdir(absoluteFile.getParentFile());
        }
        if (absoluteFile.isDirectory()) {
            throw new IOException("File specified is a directory");
        }
        File file2 = new File(str2 == null ? System.getProperty("java.io.tmpdir") : str2);
        FileUtils.forceMkdir(file2);
        testLockDir(file2);
        this.lockFile = new File(file2, absoluteFile.getName() + LCK);
        createLock();
        this.out = initWriter(absoluteFile, str, z10);
    }

    @Override // java.io.Writer
    public void write(String str, int i10, int i11) {
        this.out.write(str, i10, i11);
    }

    public LockableFileWriter(File file, boolean z10) {
        this(file, z10, (String) null);
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        this.out.write(cArr);
    }

    public LockableFileWriter(File file, boolean z10, String str) {
        this(file, null, z10, str);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        this.out.write(cArr, i10, i11);
    }

    public LockableFileWriter(String str) {
        this(str, false, (String) null);
    }

    public LockableFileWriter(String str, boolean z10) {
        this(str, z10, (String) null);
    }

    public LockableFileWriter(String str, boolean z10, String str2) {
        this(new File(str), z10, str2);
    }
}
