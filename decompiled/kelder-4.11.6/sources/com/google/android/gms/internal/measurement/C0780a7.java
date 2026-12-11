package com.google.android.gms.internal.measurement;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.appevents.codeless.internal.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import n3.C1653d;

/* renamed from: com.google.android.gms.internal.measurement.a7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0780a7 implements InterfaceC0910n7 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f7239a;

    /* renamed from: d, reason: collision with root package name */
    public String f7242d;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7241c = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final C0810d7 f7240b = new C0810d7();

    public C0780a7(C0961t5 c0961t5) {
        this.f7239a = c0961t5.f7571T;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final C0840g7 a(Uri uri) {
        if (h(uri)) {
            throw new C0830f7("Android backend cannot perform remote operations without a remote backend");
        }
        File b2 = AbstractC0801c8.b(g(uri));
        return new C0840g7(new FileInputStream(b2), b2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final boolean b(Uri uri) {
        if (h(uri)) {
            throw new C0830f7("Android backend cannot perform remote operations without a remote backend");
        }
        return AbstractC0801c8.b(g(uri)).exists();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final OutputStream c(Uri uri) {
        return this.f7240b.c(g(uri));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final void d(Uri uri) {
        this.f7240b.d(g(uri));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final void e(Uri uri, Uri uri2) {
        this.f7240b.e(g(uri), g(uri2));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final File f(Uri uri) {
        char c6;
        File filesDir;
        String str;
        Account account;
        if (h(uri)) {
            throw new IOException("operation is not permitted in other authorities.");
        }
        Context context = this.f7239a;
        if (!uri.getScheme().equals(Constants.PLATFORM)) {
            throw new P4.c("Scheme must be 'android'");
        }
        if (uri.getPathSegments().isEmpty()) {
            throw new P4.c(String.format("Path must start with a valid logical location: %s", uri));
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new P4.c("Did not expect uri to have query");
        }
        ArrayList arrayList = new ArrayList(uri.getPathSegments());
        String str2 = (String) arrayList.get(0);
        switch (str2.hashCode()) {
            case -1820761141:
                if (str2.equals("external")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 94416770:
                if (str2.equals("cache")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 97434231:
                if (str2.equals("files")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 835260319:
                if (str2.equals("managed")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 988548496:
                if (str2.equals("directboot-cache")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 991565957:
                if (str2.equals("directboot-files")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        if (c6 == 0) {
            filesDir = context.createDeviceProtectedStorageContext().getFilesDir();
        } else if (c6 == 1) {
            filesDir = context.createDeviceProtectedStorageContext().getCacheDir();
        } else if (c6 == 2) {
            filesDir = AbstractC0926p5.c(context);
        } else if (c6 == 3) {
            filesDir = context.getCacheDir();
        } else if (c6 == 4) {
            File file = new File(AbstractC0926p5.c(context), "managed");
            if (arrayList.size() >= 3) {
                try {
                    String str3 = (String) arrayList.get(2);
                    Account account2 = Z6.f7229a;
                    if ("shared".equals(str3)) {
                        account = Z6.f7229a;
                    } else {
                        int indexOf = str3.indexOf(58);
                        AbstractC0842h.e(indexOf >= 0, "Malformed account", new Object[0]);
                        account = new Account(str3.substring(indexOf + 1), str3.substring(0, indexOf));
                    }
                    if (!Z6.f7229a.equals(account)) {
                        throw new P4.c("AccountManager cannot be null");
                    }
                } catch (IllegalArgumentException e6) {
                    throw new P4.c(e6);
                }
            }
            filesDir = file;
        } else {
            if (c6 != 5) {
                throw new P4.c(String.format("Path must start with a valid logical location: %s", uri));
            }
            filesDir = context.getExternalFilesDir(null);
        }
        File file2 = new File(filesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
        if (!AbstractC0868j5.i(context)) {
            synchronized (this.f7241c) {
                try {
                    if (this.f7242d == null) {
                        this.f7242d = AbstractC0926p5.c(context.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                    }
                    str = this.f7242d;
                } finally {
                }
            }
            if (!file2.getAbsolutePath().startsWith(str)) {
                throw new C0830f7("Cannot access credential-protected data from direct boot");
            }
        }
        return file2;
    }

    public final Uri g(Uri uri) {
        if (h(uri)) {
            throw new P4.c("Operation across authorities is not allowed.");
        }
        File f6 = f(uri);
        Uri.Builder path = new Uri.Builder().scheme(io.flutter.plugins.firebase.crashlytics.Constants.FILE).authority(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING).path("/");
        C1653d c1653d = n3.h.f11355T;
        Y2.Q.b(4, "initialCapacity");
        path.path(f6.getAbsolutePath());
        return path.encodedFragment(AbstractC0880k7.a(n3.h.o(0, new Object[4]))).build();
    }

    public final boolean h(Uri uri) {
        return (TextUtils.isEmpty(uri.getAuthority()) || this.f7239a.getPackageName().equals(uri.getAuthority())) ? false : true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final String zzc() {
        return Constants.PLATFORM;
    }
}
