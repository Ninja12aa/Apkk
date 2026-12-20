package com.google.android.gms.internal.mlkit_common;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2053g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f18812a = {"com.android.", "com.google.", "com.chrome.", "com.nest.", "com.waymo.", "com.waze"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f18813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f18814c;

    static {
        String str = Build.HARDWARE;
        f18813b = new String[]{"media", (str.equals("goldfish") || str.equals("ranchu")) ? "androidx.test.services.storage.runfiles" : ""};
        f18814c = new String[]{"", "", "com.google.android.apps.docs.storage.legacy"};
    }

    public static AssetFileDescriptor a(Context context, Uri uri) throws FileNotFoundException {
        F2 f10 = F2.f18624c;
        ContentResolver contentResolver = context.getContentResolver();
        if (Build.VERSION.SDK_INT < 30) {
            uri = Uri.parse(uri.toString());
        }
        String scheme = uri.getScheme();
        if ("android.resource".equals(scheme)) {
            return contentResolver.openAssetFileDescriptor(uri, "r");
        }
        if ("content".equals(scheme)) {
            if (!e(context, uri, f10)) {
                throw new FileNotFoundException("Can't open content uri.");
            }
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                return assetFileDescriptorOpenAssetFileDescriptor;
            }
            throw new FileNotFoundException("Content resolver returned null value.");
        }
        if (!Constants.FILE.equals(scheme)) {
            throw new FileNotFoundException("Unsupported scheme");
        }
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor2 = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor2 == null) {
            throw new FileNotFoundException("Content resolver returned null value.");
        }
        try {
            d(context, assetFileDescriptorOpenAssetFileDescriptor2.getParcelFileDescriptor(), uri, f10);
            return assetFileDescriptorOpenAssetFileDescriptor2;
        } catch (FileNotFoundException e10) {
            try {
                assetFileDescriptorOpenAssetFileDescriptor2.close();
            } catch (IOException e11) {
                e10.addSuppressed(e11);
            }
            throw e10;
        } catch (IOException e12) {
            FileNotFoundException fileNotFoundException = new FileNotFoundException("Validation failed.");
            fileNotFoundException.initCause(e12);
            try {
                assetFileDescriptorOpenAssetFileDescriptor2.close();
                throw fileNotFoundException;
            } catch (IOException e13) {
                fileNotFoundException.addSuppressed(e13);
                throw fileNotFoundException;
            }
        }
    }

    public static InputStream b(Context context, Uri uri, F2 f10) throws FileNotFoundException {
        ContentResolver contentResolver = context.getContentResolver();
        if (Build.VERSION.SDK_INT < 30) {
            uri = Uri.parse(uri.toString());
        }
        String scheme = uri.getScheme();
        if ("android.resource".equals(scheme)) {
            return contentResolver.openInputStream(uri);
        }
        if ("content".equals(scheme)) {
            if (!e(context, uri, f10)) {
                throw new FileNotFoundException("Can't open content uri.");
            }
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                return inputStreamOpenInputStream;
            }
            throw new FileNotFoundException("Content resolver returned null value.");
        }
        if (!Constants.FILE.equals(scheme)) {
            throw new FileNotFoundException("Unsupported scheme");
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(Uri.fromFile(new File(uri.getPath()).getCanonicalFile()), "r");
            try {
                d(context, parcelFileDescriptorOpenFileDescriptor, uri, f10);
                return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorOpenFileDescriptor);
            } catch (FileNotFoundException e10) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException e11) {
                    e10.addSuppressed(e11);
                }
                throw e10;
            } catch (IOException e12) {
                FileNotFoundException fileNotFoundException = new FileNotFoundException("Validation failed.");
                fileNotFoundException.initCause(e12);
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw fileNotFoundException;
                } catch (IOException e13) {
                    fileNotFoundException.addSuppressed(e13);
                    throw fileNotFoundException;
                }
            }
        } catch (IOException e14) {
            FileNotFoundException fileNotFoundException2 = new FileNotFoundException("Canonicalization failed.");
            fileNotFoundException2.initCause(e14);
            throw fileNotFoundException2;
        }
    }

    public static String c(File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        return !canonicalPath.endsWith(com.medallia.digital.mobilesdk.W0.f24417c) ? canonicalPath.concat(com.medallia.digital.mobilesdk.W0.f24417c) : canonicalPath;
    }

    public static void d(final Context context, ParcelFileDescriptor parcelFileDescriptor, Uri uri, F2 f10) throws IOException {
        File fileB;
        boolean z10 = true;
        String canonicalPath = new File(uri.getPath()).getCanonicalPath();
        try {
            StructStat structStatFstat = Os.fstat(parcelFileDescriptor.getFileDescriptor());
            try {
                StructStat structStatLstat = Os.lstat(canonicalPath);
                if (OsConstants.S_ISLNK(structStatLstat.st_mode)) {
                    throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(canonicalPath)));
                }
                if (structStatFstat.st_dev != structStatLstat.st_dev || structStatFstat.st_ino != structStatLstat.st_ino) {
                    throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(canonicalPath)));
                }
                if (!canonicalPath.startsWith("/proc/") && !canonicalPath.startsWith("/data/misc/")) {
                    F2 f11 = F2.f18624c;
                    f10.getClass();
                    File fileB2 = r0.a.c.b(context);
                    if (fileB2 == null ? !canonicalPath.startsWith(c(Environment.getDataDirectory())) : !canonicalPath.startsWith(c(fileB2))) {
                        Context contextA = r0.a.c.a(context);
                        if (contextA == null || (fileB = r0.a.c.b(contextA)) == null || !canonicalPath.startsWith(c(fileB))) {
                            try {
                                File[] fileArr = (File[]) new Callable() { // from class: com.google.android.gms.internal.mlkit_common.z
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        String[] strArr = C2053g3.f18812a;
                                        return context.getExternalFilesDirs(null);
                                    }
                                }.call();
                                int length = fileArr.length;
                                int i10 = 0;
                                while (true) {
                                    if (i10 < length) {
                                        File file = fileArr[i10];
                                        if (file != null && canonicalPath.startsWith(c(file))) {
                                            break;
                                        } else {
                                            i10++;
                                        }
                                    } else {
                                        try {
                                            File[] fileArr2 = (File[]) new Callable() { // from class: com.google.android.gms.internal.mlkit_common.a0
                                                @Override // java.util.concurrent.Callable
                                                public final Object call() {
                                                    String[] strArr = C2053g3.f18812a;
                                                    return context.getExternalCacheDirs();
                                                }
                                            }.call();
                                            int length2 = fileArr2.length;
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < length2) {
                                                    File file2 = fileArr2[i11];
                                                    if (file2 != null && canonicalPath.startsWith(c(file2))) {
                                                        break;
                                                    } else {
                                                        i11++;
                                                    }
                                                } else {
                                                    z10 = false;
                                                    break;
                                                }
                                            }
                                        } catch (NullPointerException e10) {
                                            throw e10;
                                        } catch (Exception e11) {
                                            throw new RuntimeException(e11);
                                        }
                                    }
                                }
                            } catch (NullPointerException e12) {
                                throw e12;
                            } catch (Exception e13) {
                                throw new RuntimeException(e13);
                            }
                        }
                    }
                    if (z10 == f10.f18625a) {
                        return;
                    }
                }
                throw new FileNotFoundException("Can't open file: ".concat(canonicalPath));
            } catch (ErrnoException e14) {
                throw new IOException(e14);
            }
        } catch (ErrnoException e15) {
            throw new IOException(e15);
        }
    }

    public static boolean e(Context context, Uri uri, F2 f10) {
        int i10;
        String authority = uri.getAuthority();
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
        if (providerInfoResolveContentProvider == null) {
            int iLastIndexOf = authority.lastIndexOf(64);
            if (iLastIndexOf >= 0) {
                authority = authority.substring(iLastIndexOf + 1);
                providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
            }
            if (providerInfoResolveContentProvider == null) {
                return !f10.f18625a;
            }
        }
        H3 h10 = new H3(uri, providerInfoResolveContentProvider, authority);
        AbstractC2049g abstractC2049g = f10.f18626b;
        int size = abstractC2049g.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i10 = 3;
                break;
            }
            int iA = ((AbstractC2074i4) abstractC2049g.get(i11)).a(context, h10) - 1;
            i11++;
            if (iA == 1) {
                i10 = 2;
                break;
            }
        }
        if (i10 - 1 == 1) {
            return false;
        }
        boolean zEquals = context.getPackageName().equals(providerInfoResolveContentProvider.packageName);
        boolean z10 = f10.f18625a;
        if (zEquals) {
            return z10;
        }
        if (z10) {
            return false;
        }
        if (context.checkUriPermission(uri, Process.myPid(), Process.myUid(), 1) != 0 && providerInfoResolveContentProvider.exported) {
            String[] strArr = f18813b;
            int length = strArr.length;
            for (int i12 = 0; i12 < 2; i12++) {
                if (strArr[i12].equals(authority)) {
                    return true;
                }
            }
            String[] strArr2 = f18814c;
            int length2 = strArr2.length;
            for (int i13 = 0; i13 < 3; i13++) {
                if (strArr2[i13].equals(authority)) {
                    return true;
                }
            }
            String[] strArr3 = f18812a;
            for (int i14 = 0; i14 < 6; i14++) {
                String str = strArr3[i14];
                if (str.charAt(str.length() - 1) == '.') {
                    if (providerInfoResolveContentProvider.packageName.startsWith(str)) {
                        return false;
                    }
                } else if (providerInfoResolveContentProvider.packageName.equals(str)) {
                    return false;
                }
            }
        }
        return true;
    }
}
