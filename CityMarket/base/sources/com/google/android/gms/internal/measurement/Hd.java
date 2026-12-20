package com.google.android.gms.internal.measurement;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Hd extends AbstractC1615de {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Md f17470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f17471c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile String f17472d;

    public /* synthetic */ Hd(Gd gd2, byte[] bArr) {
        this.f17470b = new Md(gd2.f17450b);
        this.f17469a = gd2.f17449a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final InputStream a(Uri uri) throws Pd {
        if (i(uri)) {
            throw new Pd("Android backend cannot perform remote operations without a remote backend");
        }
        return Ud.a(B8.h.x(h(uri)));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final boolean b(Uri uri) throws Pd {
        if (i(uri)) {
            throw new Pd("Android backend cannot perform remote operations without a remote backend");
        }
        return B8.h.x(h(uri)).exists();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final File c(Uri uri) throws IOException {
        byte b10;
        File filesDir;
        Account account;
        if (i(uri)) {
            throw new IOException("operation is not permitted in other authorities.");
        }
        Context context = this.f17469a;
        if (!uri.getScheme().equals("android")) {
            throw new Rd("Scheme must be 'android'");
        }
        if (uri.getPathSegments().isEmpty()) {
            throw new Rd(String.format("Path must start with a valid logical location: %s", uri));
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new Rd("Did not expect uri to have query");
        }
        ArrayList arrayList = new ArrayList(uri.getPathSegments());
        switch ((String) arrayList.get(0)) {
            case "external":
                b10 = 5;
                break;
            case "cache":
                b10 = 3;
                break;
            case "files":
                b10 = 2;
                break;
            case "managed":
                b10 = 4;
                break;
            case "directboot-cache":
                b10 = 1;
                break;
            case "directboot-files":
                b10 = 0;
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0) {
            filesDir = context.createDeviceProtectedStorageContext().getFilesDir();
        } else if (b10 == 1) {
            filesDir = context.createDeviceProtectedStorageContext().getCacheDir();
        } else if (b10 == 2) {
            filesDir = Id.a(context);
        } else if (b10 == 3) {
            filesDir = context.getCacheDir();
        } else if (b10 == 4) {
            File file = new File(Id.a(context), "managed");
            if (arrayList.size() >= 3) {
                try {
                    String str = (String) arrayList.get(2);
                    Account account2 = Ed.f17386a;
                    if ("shared".equals(str)) {
                        account = Ed.f17386a;
                    } else {
                        int iIndexOf = str.indexOf(58);
                        Ca.a(iIndexOf >= 0, "Malformed account", new Object[0]);
                        account = new Account(str.substring(iIndexOf + 1), str.substring(0, iIndexOf));
                    }
                    if (!Ed.f17386a.equals(account)) {
                        throw new Rd("AccountManager cannot be null");
                    }
                } catch (IllegalArgumentException e10) {
                    throw new Rd(e10);
                }
            }
            filesDir = file;
        } else {
            if (b10 != 5) {
                throw new Rd(String.format("Path must start with a valid logical location: %s", uri));
            }
            filesDir = context.getExternalFilesDir(null);
        }
        File file2 = new File(filesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
        if (!C1696ia.b(context)) {
            String absolutePath = this.f17472d;
            if (absolutePath == null) {
                synchronized (this.f17471c) {
                    try {
                        absolutePath = this.f17472d;
                        if (absolutePath == null) {
                            absolutePath = Id.a(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                            this.f17472d = absolutePath;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (!file2.getAbsolutePath().startsWith(absolutePath)) {
                throw new Pd("Cannot access credential-protected data from direct boot");
            }
        }
        return file2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1615de
    public final Md g() {
        return this.f17470b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1615de
    public final Uri h(Uri uri) throws IOException {
        if (i(uri)) {
            throw new Rd("Operation across authorities is not allowed.");
        }
        File fileC = c(uri);
        String strConcat = null;
        Ld ld2 = new Ld(null);
        String absolutePath = fileC.getAbsolutePath();
        Uri.Builder builder = ld2.f17549a;
        builder.path(absolutePath);
        com.google.common.collect.V vF = ld2.f17550b.f();
        Pattern pattern = Yd.f17840a;
        if (!vF.isEmpty()) {
            com.google.common.base.j jVarB = com.google.common.base.j.b("+");
            Iterator it = vF.iterator();
            StringBuilder sb2 = new StringBuilder();
            jVarB.a(sb2, it);
            strConcat = "transform=".concat(String.valueOf(sb2.toString()));
        }
        return builder.encodedFragment(strConcat).build();
    }

    public final boolean i(Uri uri) {
        return (TextUtils.isEmpty(uri.getAuthority()) || this.f17469a.getPackageName().equals(uri.getAuthority())) ? false : true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final String zzc() {
        return "android";
    }
}
