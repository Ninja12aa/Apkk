package com.google.android.gms.internal.auth;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class X implements InterfaceC0814v, u2.p {

    /* renamed from: M, reason: collision with root package name */
    public static final K f6580M = new K(1);

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f6581H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f6582L;

    public /* synthetic */ X(int i6, Object obj) {
        this.f6581H = i6;
        this.f6582L = obj;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:8|(4:10|(1:12)|13|14)|15|(4:17|(1:19)|13|14)|20|(1:22)|23|24|25|26|27|28|(1:30)(1:82)|31|(6:33|34|35|36|37|(2:38|(3:40|(3:55|56|57)(7:42|43|(2:45|(1:48))|49|(1:51)|52|53)|54)(4:58|59|60|61)))(1:81)|62|14) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0073, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0074, code lost:
    
        android.util.Log.e("HermeticFileOverrides", "no data dir", r0);
        r6 = com.google.android.gms.internal.auth.C0811s.f6667H;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [Y.k] */
    @Override // com.google.android.gms.internal.auth.InterfaceC0814v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a() {
        HashMap hashMap;
        Map map;
        AbstractC0812t abstractC0812t;
        StrictMode.ThreadPolicy allowThreadDiskReads;
        AbstractC0812t abstractC0812t2;
        AbstractC0812t abstractC0812t3;
        switch (this.f6581H) {
            case 1:
                C0802j c0802j = (C0802j) this.f6582L;
                Cursor query = c0802j.f6629a.query(c0802j.f6630b, C0802j.f6628h, null, null, null);
                if (query == null) {
                    return Collections.EMPTY_MAP;
                }
                try {
                    int count = query.getCount();
                    if (count == 0) {
                        map = Collections.EMPTY_MAP;
                    } else {
                        if (count <= 256) {
                            hashMap = new Y.k(count);
                        } else {
                            hashMap = new HashMap(count, 1.0f);
                        }
                        map = hashMap;
                        while (query.moveToNext()) {
                            map.put(query.getString(0), query.getString(1));
                        }
                    }
                    return map;
                } finally {
                    query.close();
                }
            default:
                Context context = (Context) this.f6582L;
                Object obj = C0809p.f6654g;
                synchronized (AbstractC0806m.class) {
                    try {
                        abstractC0812t = AbstractC0806m.f6645a;
                        if (abstractC0812t == null) {
                            String str = Build.TYPE;
                            String str2 = Build.TAGS;
                            if (!str.equals("eng")) {
                                if (str.equals("userdebug")) {
                                }
                                abstractC0812t = C0811s.f6667H;
                                AbstractC0806m.f6645a = abstractC0812t;
                            }
                            if (!str2.contains("dev-keys")) {
                                if (str2.contains("test-keys")) {
                                }
                                abstractC0812t = C0811s.f6667H;
                                AbstractC0806m.f6645a = abstractC0812t;
                            }
                            if (!context.isDeviceProtectedStorage()) {
                                context = context.createDeviceProtectedStorageContext();
                            }
                            Context context2 = context;
                            allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            StrictMode.allowThreadDiskWrites();
                            File file = new File(context2.getDir("phenotype_hermetic", 0), "overrides.txt");
                            if (file.exists()) {
                                abstractC0812t2 = new C0813u(file);
                            } else {
                                abstractC0812t2 = C0811s.f6667H;
                            }
                            if (abstractC0812t2.b()) {
                                Object a6 = abstractC0812t2.a();
                                try {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream((File) a6)));
                                    try {
                                        Y.k kVar = new Y.k(0);
                                        HashMap hashMap2 = new HashMap();
                                        while (true) {
                                            String readLine = bufferedReader.readLine();
                                            if (readLine != null) {
                                                String[] split = readLine.split(" ", 3);
                                                if (split.length != 3) {
                                                    Log.e("HermeticFileOverrides", "Invalid: " + readLine);
                                                } else {
                                                    String str3 = new String(split[0]);
                                                    String decode = Uri.decode(new String(split[1]));
                                                    String str4 = (String) hashMap2.get(split[2]);
                                                    if (str4 == null) {
                                                        String str5 = new String(split[2]);
                                                        str4 = Uri.decode(str5);
                                                        if (str4.length() < 1024 || str4 == str5) {
                                                            hashMap2.put(str5, str4);
                                                        }
                                                    }
                                                    if (!kVar.containsKey(str3)) {
                                                        kVar.put(str3, new Y.k(0));
                                                    }
                                                    ((Y.k) kVar.get(str3)).put(decode, str4);
                                                }
                                            } else {
                                                Log.w("HermeticFileOverrides", "Parsed " + a6.toString() + " for Android package " + context2.getPackageName());
                                                C0804k c0804k = new C0804k(kVar);
                                                bufferedReader.close();
                                                abstractC0812t3 = new C0813u(c0804k);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            bufferedReader.close();
                                            throw th;
                                        } catch (Throwable th2) {
                                            try {
                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                                throw th;
                                            } catch (Exception unused) {
                                                throw th;
                                            }
                                        }
                                    }
                                } catch (IOException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } else {
                                abstractC0812t3 = C0811s.f6667H;
                            }
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                            abstractC0812t = abstractC0812t3;
                            AbstractC0806m.f6645a = abstractC0812t;
                        }
                    } catch (Throwable th3) {
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        throw th3;
                    } finally {
                    }
                }
                return abstractC0812t;
        }
    }

    @Override // u2.p
    public void accept(Object obj, Object obj2) {
        C0786b c0786b = (C0786b) this.f6582L;
        H0 h0 = (H0) ((G0) obj).q();
        J0 j02 = new J0((b3.j) obj2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(h0.f1416g);
        int i6 = AbstractC0792e.f6602a;
        obtain.writeStrongBinder(j02);
        AbstractC0792e.b(obtain, c0786b);
        h0.r(obtain, 2);
    }

    public /* synthetic */ X(C0784a c0784a, C0786b c0786b) {
        this.f6581H = 3;
        this.f6582L = c0786b;
    }

    public X() {
        InterfaceC0787b0 interfaceC0787b0;
        this.f6581H = 0;
        try {
            interfaceC0787b0 = (InterfaceC0787b0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            interfaceC0787b0 = f6580M;
        }
        W w6 = new W(K.f6571b, interfaceC0787b0);
        Charset charset = O.f6573a;
        this.f6582L = w6;
    }
}
