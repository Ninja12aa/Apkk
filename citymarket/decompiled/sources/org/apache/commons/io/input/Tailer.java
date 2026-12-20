package org.apache.commons.io.input;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.CharUtils;

/* loaded from: classes3.dex */
public class Tailer implements Runnable {
    private final long delay;
    private final boolean end;
    private final File file;
    private final TailerListener listener;
    private volatile boolean run;

    public Tailer(File file, TailerListener tailerListener) {
        this(file, tailerListener, 1000L);
    }

    public static Tailer create(File file, TailerListener tailerListener) {
        return create(file, tailerListener, 1000L, false);
    }

    private String readLine(RandomAccessFile randomAccessFile) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = false;
        while (true) {
            int read = randomAccessFile.read();
            if (read == -1) {
                return null;
            }
            if (read == 10) {
                return stringBuffer.toString();
            }
            if (read != 13) {
                if (z10) {
                    stringBuffer.append(CharUtils.CR);
                    z10 = false;
                }
                stringBuffer.append((char) read);
            } else {
                z10 = true;
            }
        }
    }

    private long readLines(RandomAccessFile randomAccessFile) {
        long filePointer = randomAccessFile.getFilePointer();
        while (true) {
            String readLine = readLine(randomAccessFile);
            if (readLine == null) {
                randomAccessFile.seek(filePointer);
                return filePointer;
            }
            filePointer = randomAccessFile.getFilePointer();
            this.listener.handle(readLine);
        }
    }

    public long getDelay() {
        return this.delay;
    }

    public File getFile() {
        return this.file;
    }

    @Override // java.lang.Runnable
    public void run() {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        long j10 = 0;
        long j11 = 0;
        while (this.run && randomAccessFile2 == null) {
            try {
                try {
                    try {
                        randomAccessFile2 = new RandomAccessFile(this.file, "r");
                    } catch (FileNotFoundException unused) {
                        this.listener.fileNotFound();
                    }
                    if (randomAccessFile2 == null) {
                        try {
                            Thread.sleep(this.delay);
                        } catch (InterruptedException unused2) {
                        }
                    } else {
                        j11 = this.end ? this.file.length() : 0L;
                        j10 = System.currentTimeMillis();
                        randomAccessFile2.seek(j11);
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e10) {
                e = e10;
            }
        }
        while (this.run) {
            long length = this.file.length();
            if (length < j11) {
                this.listener.fileRotated();
                try {
                    randomAccessFile = new RandomAccessFile(this.file, "r");
                } catch (FileNotFoundException unused3) {
                }
                try {
                    IOUtils.closeQuietly(randomAccessFile2);
                    j11 = 0;
                    randomAccessFile2 = randomAccessFile;
                } catch (FileNotFoundException unused4) {
                    j11 = 0;
                    randomAccessFile2 = randomAccessFile;
                    this.listener.fileNotFound();
                } catch (Exception e11) {
                    e = e11;
                    randomAccessFile2 = randomAccessFile;
                    this.listener.handle(e);
                    IOUtils.closeQuietly(randomAccessFile2);
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile2 = randomAccessFile;
                    IOUtils.closeQuietly(randomAccessFile2);
                    throw th;
                }
            } else {
                try {
                    if (length > j11) {
                        j10 = System.currentTimeMillis();
                    } else {
                        if (FileUtils.isFileNewer(this.file, j10)) {
                            randomAccessFile2.seek(0L);
                            j10 = System.currentTimeMillis();
                        }
                        Thread.sleep(this.delay);
                    }
                    Thread.sleep(this.delay);
                } catch (InterruptedException unused5) {
                }
                j11 = readLines(randomAccessFile2);
            }
        }
        IOUtils.closeQuietly(randomAccessFile2);
    }

    public void stop() {
        this.run = false;
    }

    public Tailer(File file, TailerListener tailerListener, long j10) {
        this(file, tailerListener, j10, false);
    }

    public static Tailer create(File file, TailerListener tailerListener, long j10) {
        return create(file, tailerListener, j10, false);
    }

    public Tailer(File file, TailerListener tailerListener, long j10, boolean z10) {
        this.run = true;
        this.file = file;
        this.delay = j10;
        this.end = z10;
        this.listener = tailerListener;
        tailerListener.init(this);
    }

    public static Tailer create(File file, TailerListener tailerListener, long j10, boolean z10) {
        Tailer tailer = new Tailer(file, tailerListener, j10, z10);
        Thread thread = new Thread(tailer);
        thread.setDaemon(true);
        thread.start();
        return tailer;
    }
}
