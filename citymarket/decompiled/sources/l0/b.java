package l0;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
final class b implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private final File f30451a;

    /* renamed from: b, reason: collision with root package name */
    private final long f30452b;

    /* renamed from: c, reason: collision with root package name */
    private final File f30453c;

    /* renamed from: d, reason: collision with root package name */
    private final RandomAccessFile f30454d;

    /* renamed from: e, reason: collision with root package name */
    private final FileChannel f30455e;

    /* renamed from: f, reason: collision with root package name */
    private final FileLock f30456f;

    class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    /* renamed from: l0.b$b, reason: collision with other inner class name */
    private static class C0252b extends File {

        /* renamed from: a, reason: collision with root package name */
        public long f30458a;

        public C0252b(File file, String str) {
            super(file, str);
            this.f30458a = -1L;
        }
    }

    b(File file, File file2) {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f30451a = file;
        this.f30453c = file2;
        this.f30452b = f(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f30454d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f30455e = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f30456f = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e10) {
                e = e10;
                b(this.f30455e);
                throw e;
            } catch (Error e11) {
                e = e11;
                b(this.f30455e);
                throw e;
            } catch (RuntimeException e12) {
                e = e12;
                b(this.f30455e);
                throw e;
            }
        } catch (IOException e13) {
            e = e13;
            b(this.f30454d);
            throw e;
        } catch (Error e14) {
            e = e14;
            b(this.f30454d);
            throw e;
        } catch (RuntimeException e15) {
            e = e15;
            b(this.f30454d);
            throw e;
        }
    }

    private void a() {
        File[] listFiles = this.f30453c.listFiles(new a());
        if (listFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.f30453c.getPath() + ").");
            return;
        }
        for (File file : listFiles) {
            Log.i("MultiDex", "Trying to delete old file " + file.getPath() + " of size " + file.length());
            if (file.delete()) {
                Log.i("MultiDex", "Deleted old file " + file.getPath());
            } else {
                Log.w("MultiDex", "Failed to delete old file " + file.getPath());
            }
        }
    }

    private static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e10) {
            Log.w("MultiDex", "Failed to close resource", e10);
        }
    }

    private static void c(ZipFile zipFile, ZipEntry zipEntry, File file, String str) {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        Log.i("MultiDex", "Extracting " + createTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    } else {
                        zipOutputStream.write(bArr, 0, read);
                    }
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!createTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + file.getPath());
                if (createTempFile.renameTo(file)) {
                    b(inputStream);
                    createTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            b(inputStream);
            createTempFile.delete();
            throw th2;
        }
    }

    private static SharedPreferences d(Context context) {
        return context.getSharedPreferences("multidex.version", 4);
    }

    private static long e(File file) {
        long lastModified = file.lastModified();
        return lastModified == -1 ? lastModified - 1 : lastModified;
    }

    private static long f(File file) {
        long c10 = c.c(file);
        return c10 == -1 ? c10 - 1 : c10;
    }

    private static boolean g(Context context, File file, long j10, String str) {
        SharedPreferences d10 = d(context);
        if (d10.getLong(str + "timestamp", -1L) == e(file)) {
            if (d10.getLong(str + "crc", -1L) == j10) {
                return false;
            }
        }
        return true;
    }

    private List i(Context context, String str) {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f30451a.getName() + ".classes";
        SharedPreferences d10 = d(context);
        int i10 = d10.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i10 + (-1));
        int i11 = 2;
        while (i11 <= i10) {
            C0252b c0252b = new C0252b(this.f30453c, str2 + i11 + ".zip");
            if (!c0252b.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + c0252b.getPath() + "'");
            }
            c0252b.f30458a = f(c0252b);
            long j10 = d10.getLong(str + "dex.crc." + i11, -1L);
            long j11 = d10.getLong(str + "dex.time." + i11, -1L);
            long lastModified = c0252b.lastModified();
            if (j11 == lastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = d10;
                if (j10 == c0252b.f30458a) {
                    arrayList.add(c0252b);
                    i11++;
                    d10 = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + c0252b + " (key \"" + str + "\"), expected modification time: " + j11 + ", modification time: " + lastModified + ", expected crc: " + j10 + ", file crc: " + c0252b.f30458a);
        }
        return arrayList;
    }

    private List j() {
        boolean z10;
        String str = this.f30451a.getName() + ".classes";
        a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f30451a);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i10 = 2;
            while (entry != null) {
                C0252b c0252b = new C0252b(this.f30453c, str + i10 + ".zip");
                arrayList.add(c0252b);
                Log.i("MultiDex", "Extraction is needed for file " + c0252b);
                int i11 = 0;
                boolean z11 = false;
                while (i11 < 3 && !z11) {
                    int i12 = i11 + 1;
                    c(zipFile, entry, c0252b, str);
                    try {
                        c0252b.f30458a = f(c0252b);
                        z10 = true;
                    } catch (IOException e10) {
                        Log.w("MultiDex", "Failed to read crc from " + c0252b.getAbsolutePath(), e10);
                        z10 = false;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Extraction ");
                    sb2.append(z10 ? "succeeded" : "failed");
                    sb2.append(" '");
                    sb2.append(c0252b.getAbsolutePath());
                    sb2.append("': length ");
                    sb2.append(c0252b.length());
                    sb2.append(" - crc: ");
                    sb2.append(c0252b.f30458a);
                    Log.i("MultiDex", sb2.toString());
                    if (!z10) {
                        c0252b.delete();
                        if (c0252b.exists()) {
                            Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + c0252b.getPath() + "'");
                        }
                    }
                    z11 = z10;
                    i11 = i12;
                }
                if (!z11) {
                    throw new IOException("Could not create zip file " + c0252b.getAbsolutePath() + " for secondary dex (" + i10 + ")");
                }
                i10++;
                entry = zipFile.getEntry("classes" + i10 + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException e11) {
                Log.w("MultiDex", "Failed to close resource", e11);
            }
            return arrayList;
        } finally {
        }
    }

    private static void k(Context context, String str, long j10, long j11, List list) {
        SharedPreferences.Editor edit = d(context).edit();
        edit.putLong(str + "timestamp", j10);
        edit.putLong(str + "crc", j11);
        edit.putInt(str + "dex.number", list.size() + 1);
        Iterator it = list.iterator();
        int i10 = 2;
        while (it.hasNext()) {
            C0252b c0252b = (C0252b) it.next();
            edit.putLong(str + "dex.crc." + i10, c0252b.f30458a);
            edit.putLong(str + "dex.time." + i10, c0252b.lastModified());
            i10++;
        }
        edit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30456f.release();
        this.f30455e.close();
        this.f30454d.close();
    }

    List h(Context context, String str, boolean z10) {
        List list;
        Log.i("MultiDex", "MultiDexExtractor.load(" + this.f30451a.getPath() + ", " + z10 + ", " + str + ")");
        if (!this.f30456f.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z10 && !g(context, this.f30451a, this.f30452b, str)) {
            try {
                list = i(context, str);
            } catch (IOException e10) {
                Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e10);
            }
            Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
            return list;
        }
        Log.i("MultiDex", z10 ? "Forced extraction must be performed." : "Detected that extraction must be performed.");
        List j10 = j();
        k(context, str, e(this.f30451a), this.f30452b, j10);
        list = j10;
        Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
        return list;
    }
}
