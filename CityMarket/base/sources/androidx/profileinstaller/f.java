package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ProfileInstaller.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15435a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public static final b f15436b = new b();

    /* JADX INFO: compiled from: ProfileInstaller.java */
    public class a implements c {
        @Override // androidx.profileinstaller.f.c
        public final void a(int i10, Serializable serializable) {
        }

        @Override // androidx.profileinstaller.f.c
        public final void b() {
        }
    }

    /* JADX INFO: compiled from: ProfileInstaller.java */
    public class b implements c {
        @Override // androidx.profileinstaller.f.c
        public final void a(int i10, Serializable serializable) {
            String str;
            switch (i10) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case 9:
                default:
                    str = "";
                    break;
                case 10:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case 11:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i10 == 6 || i10 == 7 || i10 == 8) {
                Log.e("ProfileInstaller", str, (Throwable) serializable);
            } else {
                Log.d("ProfileInstaller", str);
            }
        }

        @Override // androidx.profileinstaller.f.c
        public final void b() {
            Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
        }
    }

    /* JADX INFO: compiled from: ProfileInstaller.java */
    public interface c {
        void a(int i10, Serializable serializable);

        void b();
    }

    private f() {
    }

    public static void a(@NonNull PackageInfo packageInfo, @NonNull File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018b A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #0 {all -> 0x01a1, blocks: (B:99:0x017f, B:101:0x018b, B:112:0x01a4, B:113:0x01a9), top: B:263:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01a4 A[Catch: all -> 0x01a1, TRY_ENTER, TryCatch #0 {all -> 0x01a1, blocks: (B:99:0x017f, B:101:0x018b, B:112:0x01a4, B:113:0x01a9), top: B:263:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x01b6 A[Catch: IllegalStateException -> 0x019a, IOException -> 0x019c, FileNotFoundException -> 0x019f, TRY_LEAVE, TryCatch #35 {FileNotFoundException -> 0x019f, IOException -> 0x019c, IllegalStateException -> 0x019a, blocks: (B:97:0x0177, B:102:0x0195, B:121:0x01b6, B:119:0x01b3, B:118:0x01b0), top: B:313:0x0177 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ef A[Catch: all -> 0x01fe, TRY_LEAVE, TryCatch #21 {all -> 0x01fe, blocks: (B:137:0x01e3, B:139:0x01ef, B:148:0x0201), top: B:288:0x01e3, outer: #39 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0201 A[Catch: all -> 0x01fe, TRY_ENTER, TRY_LEAVE, TryCatch #21 {all -> 0x01fe, blocks: (B:137:0x01e3, B:139:0x01ef, B:148:0x0201), top: B:288:0x01e3, outer: #39 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x021f  */
    /* JADX WARN: Code duplicated, block: B:164:0x0229  */
    /* JADX WARN: Code duplicated, block: B:165:0x022d  */
    /* JADX WARN: Code duplicated, block: B:174:0x024d A[Catch: all -> 0x028c, TryCatch #30 {all -> 0x028c, blocks: (B:172:0x0247, B:174:0x024d, B:175:0x0251, B:177:0x0257), top: B:293:0x0247 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0257 A[Catch: all -> 0x028c, TRY_LEAVE, TryCatch #30 {all -> 0x028c, blocks: (B:172:0x0247, B:174:0x024d, B:175:0x0251, B:177:0x0257), top: B:293:0x0247 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:250:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:255:0x02f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:257:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:263:0x017f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x0247 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x01de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x025c A[EDGE_INSN: B:314:0x025c->B:179:0x025c BREAK  A[LOOP:0: B:175:0x0251->B:315:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x011e A[Catch: all -> 0x0137, IllegalStateException -> 0x0139, IOException -> 0x013b, TRY_LEAVE, TryCatch #38 {IOException -> 0x013b, IllegalStateException -> 0x0139, blocks: (B:56:0x0114, B:58:0x011e, B:71:0x013d, B:72:0x0142), top: B:309:0x0114, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x013d A[Catch: all -> 0x0137, IllegalStateException -> 0x0139, IOException -> 0x013b, TRY_ENTER, TryCatch #38 {IOException -> 0x013b, IllegalStateException -> 0x0139, blocks: (B:56:0x0114, B:58:0x011e, B:71:0x013d, B:72:0x0142), top: B:309:0x0114, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0171  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static void b(@NonNull Context context, @NonNull Executor executor, @NonNull c cVar, boolean z10) throws Throwable {
        AssetManager assetManager;
        ?? r10;
        FileInputStream fileInputStreamA;
        IOException iOException;
        int i10;
        androidx.profileinstaller.c[] cVarArrG;
        androidx.profileinstaller.c[] cVarArr;
        c cVar2;
        androidx.profileinstaller.c[] cVarArr2;
        byte[] bArr;
        ?? r11;
        boolean z11;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr2;
        int i11;
        byte[] bArr3;
        ?? byteArrayOutputStream;
        androidx.profileinstaller.b bVar;
        FileInputStream fileInputStreamA2;
        ?? r12;
        boolean z12;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            ?? r15 = 1;
            if (!z10) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j10 = dataInputStream.readLong();
                            dataInputStream.close();
                            z12 = j10 == packageInfo.lastUpdateTime;
                            if (z12) {
                                cVar.a(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z12 = false;
                    }
                } else {
                    z12 = false;
                }
                if (z12) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    i.c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            androidx.profileinstaller.b bVar2 = new androidx.profileinstaller.b(assets, executor, cVar, name, "dexopt/baseline.prof", "dexopt/baseline.profm", new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof"));
            byte[] bArr4 = bVar2.f15418d;
            if (bArr4 != null) {
                File file2 = bVar2.f15419e;
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            bVar2.f15423i = true;
                            assetManager = bVar2.f15415a;
                            c cVar3 = bVar2.f15417c;
                            r10 = h.f15439a;
                            fileInputStreamA = bVar2.a(assetManager, bVar2.f15421g);
                            if (fileInputStreamA != null) {
                                if (Arrays.equals((byte[]) r10, d.b(fileInputStreamA, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                cVarArrG = h.g(fileInputStreamA, d.b(fileInputStreamA, 4), bVar2.f15420f);
                                fileInputStreamA.close();
                                bVar2.f15424j = cVarArrG;
                            }
                            cVarArr = bVar2.f15424j;
                            if (cVarArr != null) {
                                fileInputStreamA2 = bVar2.a(assetManager, bVar2.f15422h);
                                if (fileInputStreamA2 == null) {
                                    if (fileInputStreamA2 != null) {
                                        fileInputStreamA2.close();
                                    }
                                    bVar = null;
                                } else {
                                    if (Arrays.equals(h.f15440b, d.b(fileInputStreamA2, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    bVar2.f15424j = h.d(fileInputStreamA2, d.b(fileInputStreamA2, 4), bArr4, cVarArr);
                                    fileInputStreamA2.close();
                                    bVar = bVar2;
                                }
                                if (bVar != null) {
                                    bVar2 = bVar;
                                }
                            }
                            cVar2 = bVar2.f15417c;
                            cVarArr2 = bVar2.f15424j;
                            if (cVarArr2 != null) {
                                if (bVar2.f15423i) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(r10);
                                byteArrayOutputStream.write(bArr3);
                                if (h.i(byteArrayOutputStream, bArr3, cVarArr2)) {
                                    bVar2.f15425k = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    bVar2.f15424j = null;
                                } else {
                                    cVar2.a(5, null);
                                    bVar2.f15424j = null;
                                    byteArrayOutputStream.close();
                                }
                            }
                            bArr = bVar2.f15425k;
                            if (bArr != null) {
                                if (bVar2.f15423i) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr);
                                fileOutputStream = new FileOutputStream(bVar2.f15419e);
                                channel = fileOutputStream.getChannel();
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    if (fileLockTryLock.isValid()) {
                                        bArr2 = new byte[512];
                                        while (true) {
                                            i11 = byteArrayInputStream.read(bArr2);
                                            if (i11 > 0) {
                                                break;
                                                break;
                                            }
                                            fileOutputStream.write(bArr2, 0, i11);
                                        }
                                        r15 = 1;
                                        bVar2.b(1, null);
                                        fileLockTryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        bVar2.f15425k = null;
                                        bVar2.f15424j = null;
                                        z11 = true;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z11 = false;
                            r15 = 1;
                            if (z11) {
                                a(packageInfo, filesDir);
                            }
                        } else {
                            bVar2.b(4, null);
                        }
                    } catch (IOException unused2) {
                        bVar2.b(4, null);
                    }
                } else if (file2.canWrite()) {
                    bVar2.f15423i = true;
                    assetManager = bVar2.f15415a;
                    c cVar4 = bVar2.f15417c;
                    r10 = h.f15439a;
                    try {
                        fileInputStreamA = bVar2.a(assetManager, bVar2.f15421g);
                    } catch (FileNotFoundException e10) {
                        cVar4.a(6, e10);
                        fileInputStreamA = null;
                    } catch (IOException e11) {
                        cVar4.a(7, e11);
                        fileInputStreamA = null;
                    }
                    try {
                        if (fileInputStreamA != null) {
                            try {
                                if (Arrays.equals((byte[]) r10, d.b(fileInputStreamA, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                cVarArrG = h.g(fileInputStreamA, d.b(fileInputStreamA, 4), bVar2.f15420f);
                                try {
                                    fileInputStreamA.close();
                                } catch (IOException e12) {
                                    cVar4.a(7, e12);
                                }
                                bVar2.f15424j = cVarArrG;
                            } catch (IOException e13) {
                                i10 = 7;
                                cVar4.a(7, e13);
                                try {
                                    fileInputStreamA.close();
                                } catch (IOException e14) {
                                    iOException = e14;
                                    cVar4.a(i10, iOException);
                                    cVarArrG = null;
                                    bVar2.f15424j = cVarArrG;
                                    cVarArr = bVar2.f15424j;
                                    if (cVarArr != null) {
                                        try {
                                            fileInputStreamA2 = bVar2.a(assetManager, bVar2.f15422h);
                                            if (fileInputStreamA2 == null) {
                                                try {
                                                    if (Arrays.equals(h.f15440b, d.b(fileInputStreamA2, 4))) {
                                                        throw new IllegalStateException("Invalid magic");
                                                    }
                                                    bVar2.f15424j = h.d(fileInputStreamA2, d.b(fileInputStreamA2, 4), bArr4, cVarArr);
                                                    fileInputStreamA2.close();
                                                    bVar = bVar2;
                                                } catch (Throwable th5) {
                                                    try {
                                                        fileInputStreamA2.close();
                                                        throw th5;
                                                    } catch (Throwable th6) {
                                                        th5.addSuppressed(th6);
                                                        throw th5;
                                                    }
                                                }
                                            } else {
                                                if (fileInputStreamA2 != null) {
                                                    fileInputStreamA2.close();
                                                }
                                                bVar = null;
                                            }
                                        } catch (FileNotFoundException e15) {
                                            cVar4.a(9, e15);
                                        } catch (IOException e16) {
                                            cVar4.a(7, e16);
                                        } catch (IllegalStateException e17) {
                                            bVar2.f15424j = null;
                                            cVar4.a(8, e17);
                                        }
                                        if (bVar != null) {
                                            bVar2 = bVar;
                                        }
                                    }
                                    cVar2 = bVar2.f15417c;
                                    cVarArr2 = bVar2.f15424j;
                                    if (cVarArr2 != null) {
                                        if (bVar2.f15423i) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        try {
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            try {
                                                byteArrayOutputStream.write(r10);
                                                byteArrayOutputStream.write(bArr3);
                                                if (h.i(byteArrayOutputStream, bArr3, cVarArr2)) {
                                                    cVar2.a(5, null);
                                                    bVar2.f15424j = null;
                                                    byteArrayOutputStream.close();
                                                } else {
                                                    bVar2.f15425k = byteArrayOutputStream.toByteArray();
                                                    byteArrayOutputStream.close();
                                                    bVar2.f15424j = null;
                                                }
                                            } catch (Throwable th7) {
                                                try {
                                                    byteArrayOutputStream.close();
                                                    throw th7;
                                                } catch (Throwable th8) {
                                                    th7.addSuppressed(th8);
                                                    throw th7;
                                                }
                                            }
                                        } catch (IOException e18) {
                                            cVar2.a(7, e18);
                                        } catch (IllegalStateException e19) {
                                            cVar2.a(8, e19);
                                        }
                                    }
                                    bArr = bVar2.f15425k;
                                    if (bArr != null) {
                                        z11 = false;
                                        r15 = 1;
                                    } else {
                                        try {
                                            if (bVar2.f15423i) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            try {
                                                try {
                                                    byteArrayInputStream = new ByteArrayInputStream(bArr);
                                                    try {
                                                        try {
                                                            fileOutputStream = new FileOutputStream(bVar2.f15419e);
                                                            try {
                                                                try {
                                                                    channel = fileOutputStream.getChannel();
                                                                    try {
                                                                        fileLockTryLock = channel.tryLock();
                                                                        try {
                                                                            try {
                                                                                if (fileLockTryLock != null) {
                                                                                    try {
                                                                                        if (fileLockTryLock.isValid()) {
                                                                                            bArr2 = new byte[512];
                                                                                            while (true) {
                                                                                                i11 = byteArrayInputStream.read(bArr2);
                                                                                                if (i11 > 0) {
                                                                                                    break;
                                                                                                } else {
                                                                                                    fileOutputStream.write(bArr2, 0, i11);
                                                                                                }
                                                                                            }
                                                                                            r15 = 1;
                                                                                            bVar2.b(1, null);
                                                                                            fileLockTryLock.close();
                                                                                            channel.close();
                                                                                            fileOutputStream.close();
                                                                                            byteArrayInputStream.close();
                                                                                            bVar2.f15425k = null;
                                                                                            bVar2.f15424j = null;
                                                                                            z11 = true;
                                                                                        }
                                                                                    } catch (Throwable th9) {
                                                                                        th = th9;
                                                                                        Throwable th10 = th;
                                                                                        if (fileLockTryLock == null) {
                                                                                            throw th10;
                                                                                        }
                                                                                        try {
                                                                                            fileLockTryLock.close();
                                                                                            throw th10;
                                                                                        } catch (Throwable th11) {
                                                                                            th10.addSuppressed(th11);
                                                                                            throw th10;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                            } catch (Throwable th12) {
                                                                                th = th12;
                                                                                Throwable th13 = th;
                                                                                if (channel == null) {
                                                                                    throw th13;
                                                                                }
                                                                                try {
                                                                                    channel.close();
                                                                                    throw th13;
                                                                                } catch (Throwable th14) {
                                                                                    th13.addSuppressed(th14);
                                                                                    throw th13;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th15) {
                                                                            th = th15;
                                                                        }
                                                                    } catch (Throwable th16) {
                                                                        th = th16;
                                                                    }
                                                                } catch (Throwable th17) {
                                                                    th = th17;
                                                                    th2 = th;
                                                                    try {
                                                                        fileOutputStream.close();
                                                                        throw th2;
                                                                    } catch (Throwable th18) {
                                                                        th2.addSuppressed(th18);
                                                                        throw th2;
                                                                    }
                                                                }
                                                            } catch (Throwable th19) {
                                                                th = th19;
                                                                th2 = th;
                                                                fileOutputStream.close();
                                                                throw th2;
                                                            }
                                                        } catch (Throwable th20) {
                                                            th = th20;
                                                            th = th;
                                                            try {
                                                                byteArrayInputStream.close();
                                                                throw th;
                                                            } catch (Throwable th21) {
                                                                th.addSuppressed(th21);
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th22) {
                                                        th = th22;
                                                        th = th;
                                                        byteArrayInputStream.close();
                                                        throw th;
                                                    }
                                                } catch (FileNotFoundException e20) {
                                                    e = e20;
                                                    bVar2.b(6, e);
                                                    r11 = r10;
                                                    bVar2.f15425k = null;
                                                    bVar2.f15424j = null;
                                                    z11 = false;
                                                    r15 = r11;
                                                } catch (IOException e21) {
                                                    e = e21;
                                                    bVar2.b(7, e);
                                                    r11 = r10;
                                                    bVar2.f15425k = null;
                                                    bVar2.f15424j = null;
                                                    z11 = false;
                                                    r15 = r11;
                                                }
                                            } catch (FileNotFoundException e22) {
                                                e = e22;
                                                r10 = 1;
                                                bVar2.b(6, e);
                                                r11 = r10;
                                                bVar2.f15425k = null;
                                                bVar2.f15424j = null;
                                                z11 = false;
                                                r15 = r11;
                                            } catch (IOException e23) {
                                                e = e23;
                                                r10 = 1;
                                                bVar2.b(7, e);
                                                r11 = r10;
                                                bVar2.f15425k = null;
                                                bVar2.f15424j = null;
                                                z11 = false;
                                                r15 = r11;
                                            }
                                        } catch (Throwable th23) {
                                            bVar2.f15425k = null;
                                            bVar2.f15424j = null;
                                            throw th23;
                                        }
                                    }
                                    if (z11) {
                                        a(packageInfo, filesDir);
                                    }
                                    if (z11) {
                                        r12 = 0;
                                    } else {
                                        r12 = 0;
                                    }
                                    i.c(context, r12);
                                }
                                cVarArrG = null;
                            } catch (IllegalStateException e24) {
                                try {
                                    cVar4.a(8, e24);
                                    try {
                                        fileInputStreamA.close();
                                    } catch (IOException e25) {
                                        iOException = e25;
                                        i10 = 7;
                                        cVar4.a(i10, iOException);
                                        cVarArrG = null;
                                        bVar2.f15424j = cVarArrG;
                                        cVarArr = bVar2.f15424j;
                                        if (cVarArr != null) {
                                            fileInputStreamA2 = bVar2.a(assetManager, bVar2.f15422h);
                                            if (fileInputStreamA2 == null) {
                                                if (fileInputStreamA2 != null) {
                                                    fileInputStreamA2.close();
                                                }
                                                bVar = null;
                                            } else {
                                                if (Arrays.equals(h.f15440b, d.b(fileInputStreamA2, 4))) {
                                                    throw new IllegalStateException("Invalid magic");
                                                }
                                                bVar2.f15424j = h.d(fileInputStreamA2, d.b(fileInputStreamA2, 4), bArr4, cVarArr);
                                                fileInputStreamA2.close();
                                                bVar = bVar2;
                                            }
                                            if (bVar != null) {
                                                bVar2 = bVar;
                                            }
                                        }
                                        cVar2 = bVar2.f15417c;
                                        cVarArr2 = bVar2.f15424j;
                                        if (cVarArr2 != null) {
                                            if (bVar2.f15423i) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            byteArrayOutputStream.write(r10);
                                            byteArrayOutputStream.write(bArr3);
                                            if (h.i(byteArrayOutputStream, bArr3, cVarArr2)) {
                                                cVar2.a(5, null);
                                                bVar2.f15424j = null;
                                                byteArrayOutputStream.close();
                                            } else {
                                                bVar2.f15425k = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                bVar2.f15424j = null;
                                            }
                                        }
                                        bArr = bVar2.f15425k;
                                        if (bArr != null) {
                                            if (bVar2.f15423i) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            byteArrayInputStream = new ByteArrayInputStream(bArr);
                                            fileOutputStream = new FileOutputStream(bVar2.f15419e);
                                            channel = fileOutputStream.getChannel();
                                            fileLockTryLock = channel.tryLock();
                                            if (fileLockTryLock != null) {
                                                if (fileLockTryLock.isValid()) {
                                                    bArr2 = new byte[512];
                                                    while (true) {
                                                        i11 = byteArrayInputStream.read(bArr2);
                                                        if (i11 > 0) {
                                                            break;
                                                            break;
                                                        }
                                                        fileOutputStream.write(bArr2, 0, i11);
                                                    }
                                                    r15 = 1;
                                                    bVar2.b(1, null);
                                                    fileLockTryLock.close();
                                                    channel.close();
                                                    fileOutputStream.close();
                                                    byteArrayInputStream.close();
                                                    bVar2.f15425k = null;
                                                    bVar2.f15424j = null;
                                                    z11 = true;
                                                }
                                            }
                                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                        }
                                        z11 = false;
                                        r15 = 1;
                                        if (z11) {
                                            a(packageInfo, filesDir);
                                        }
                                        if (z11) {
                                            r12 = 0;
                                        } else {
                                            r12 = 0;
                                        }
                                        i.c(context, r12);
                                    }
                                    cVarArrG = null;
                                } catch (Throwable th24) {
                                    th = th24;
                                    Throwable th25 = th;
                                    try {
                                        fileInputStreamA.close();
                                        throw th25;
                                    } catch (IOException e26) {
                                        cVar4.a(7, e26);
                                        throw th25;
                                    }
                                }
                            }
                        }
                        cVarArr = bVar2.f15424j;
                        if (cVarArr != null && Build.VERSION.SDK_INT >= 31) {
                            fileInputStreamA2 = bVar2.a(assetManager, bVar2.f15422h);
                            if (fileInputStreamA2 == null) {
                                if (fileInputStreamA2 != null) {
                                    fileInputStreamA2.close();
                                }
                                bVar = null;
                            } else {
                                if (Arrays.equals(h.f15440b, d.b(fileInputStreamA2, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                bVar2.f15424j = h.d(fileInputStreamA2, d.b(fileInputStreamA2, 4), bArr4, cVarArr);
                                fileInputStreamA2.close();
                                bVar = bVar2;
                            }
                            if (bVar != null) {
                                bVar2 = bVar;
                            }
                        }
                        cVar2 = bVar2.f15417c;
                        cVarArr2 = bVar2.f15424j;
                        if (cVarArr2 != null && (bArr3 = bVar2.f15418d) != null) {
                            if (bVar2.f15423i) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(r10);
                            byteArrayOutputStream.write(bArr3);
                            if (h.i(byteArrayOutputStream, bArr3, cVarArr2)) {
                                cVar2.a(5, null);
                                bVar2.f15424j = null;
                                byteArrayOutputStream.close();
                            } else {
                                bVar2.f15425k = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                bVar2.f15424j = null;
                            }
                        }
                        bArr = bVar2.f15425k;
                        if (bArr != null) {
                            if (bVar2.f15423i) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayInputStream = new ByteArrayInputStream(bArr);
                            fileOutputStream = new FileOutputStream(bVar2.f15419e);
                            channel = fileOutputStream.getChannel();
                            fileLockTryLock = channel.tryLock();
                            if (fileLockTryLock != null) {
                                if (fileLockTryLock.isValid()) {
                                    bArr2 = new byte[512];
                                    while (true) {
                                        i11 = byteArrayInputStream.read(bArr2);
                                        if (i11 > 0) {
                                            break;
                                            break;
                                        }
                                        fileOutputStream.write(bArr2, 0, i11);
                                    }
                                    r15 = 1;
                                    bVar2.b(1, null);
                                    fileLockTryLock.close();
                                    channel.close();
                                    fileOutputStream.close();
                                    byteArrayInputStream.close();
                                    bVar2.f15425k = null;
                                    bVar2.f15424j = null;
                                    z11 = true;
                                }
                            }
                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                        }
                        z11 = false;
                        r15 = 1;
                        if (z11) {
                            a(packageInfo, filesDir);
                        }
                    } catch (Throwable th26) {
                        th = th26;
                    }
                } else {
                    bVar2.b(4, null);
                }
                if (z11 || !z10) {
                    r12 = 0;
                } else {
                    r12 = r15;
                }
                i.c(context, r12);
            }
            bVar2.b(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z11 = false;
            if (z11) {
                r12 = 0;
            } else {
                r12 = 0;
            }
            i.c(context, r12);
        } catch (PackageManager.NameNotFoundException e27) {
            cVar.a(7, e27);
            i.c(context, false);
        }
    }
}
