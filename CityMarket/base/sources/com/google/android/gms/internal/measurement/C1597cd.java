package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.SystemClock;
import com.google.common.base.Suppliers;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.cd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1597cd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1898ua f17944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.common.base.A f17945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17946c;

    public C1597cd(final C1898ua c1898ua, final String str, String str2, boolean z10) {
        this.f17944a = c1898ua;
        this.f17946c = str;
        final boolean z11 = false;
        final String str3 = "";
        this.f17945b = Suppliers.a(new com.google.common.base.A(z11, c1898ua, str3, str) { // from class: com.google.android.gms.internal.measurement.Zc

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C1898ua f17865a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f17866b;

            {
                this.f17865a = c1898ua;
                this.f17866b = str;
            }

            @Override // com.google.common.base.A
            public final Object get() {
                Context context = this.f17865a.f18416b;
                Boolean bool = C1814pa.f18230a;
                File filesDir = context.getFilesDir();
                if (filesDir == null) {
                    SystemClock.sleep(100L);
                    filesDir = context.getFilesDir();
                    if (filesDir == null) {
                        throw new IllegalStateException("getFilesDir returned null twice.");
                    }
                }
                String strValueOf = String.valueOf(filesDir);
                String str4 = File.separator;
                int length = strValueOf.length();
                int length2 = String.valueOf(str4).length();
                int length3 = String.valueOf(str4).length();
                int length4 = String.valueOf(str4).length();
                String str5 = this.f17866b;
                StringBuilder sb2 = new StringBuilder(length + length2 + 9 + length3 + 6 + length4 + String.valueOf(str5).length() + 3);
                Dc.a.q(sb2, strValueOf, str4, "phenotype", str4);
                Dc.a.q(sb2, "shared", str4, "", str5);
                sb2.append(".pb");
                return sb2.toString();
            }
        });
    }

    public final C1580bd a() {
        String staticPackageName;
        int i10;
        Db db2;
        Db db3;
        C1898ua c1898ua = this.f17944a;
        if (!C1696ia.b(c1898ua.f18416b)) {
            return C1580bd.a(C1631ed.G(), new C1563ad(3, 17, false));
        }
        if (C1814pa.a()) {
            return C1580bd.a(C1631ed.G(), new C1563ad(3, 18, false));
        }
        Vc vcB = c1898ua.f18421g.b();
        zzaea androidBacking = zzaea.FILE;
        String str = this.f17946c;
        int iIndexOf = str.indexOf("#");
        if (iIndexOf >= 0) {
            staticPackageName = str.substring(0, iIndexOf);
        } else {
            if (str.contains("@")) {
                throw new IllegalArgumentException("Invalid package name: ".concat(str));
            }
            staticPackageName = str;
        }
        Intrinsics.checkNotNullParameter(androidBacking, "androidBacking");
        Intrinsics.checkNotNullParameter(staticPackageName, "staticPackageName");
        boolean z10 = vcB.f17779h;
        AbstractC1754m1 abstractC1754m1 = vcB.f17774c;
        if (z10) {
            Intrinsics.checkNotNullParameter(androidBacking, "androidBacking");
            if (!vcB.f17772a || !vcB.f17773b.contains(androidBacking)) {
                i10 = 3;
            } else if (abstractC1754m1.c() != 0) {
                List list = vcB.f17777f;
                if (list.isEmpty() || list.contains(staticPackageName)) {
                    i10 = vcB.f17778g.contains(staticPackageName) ? 6 : 0;
                } else {
                    i10 = 5;
                }
            } else {
                i10 = 4;
            }
        } else {
            i10 = 14;
        }
        if (i10 != 0) {
            db3 = new Db(null, new C1563ad(i10, true));
        } else {
            try {
                String str2 = vcB.f17776e;
                if (str2.isEmpty()) {
                    com.google.common.base.m mVar = (com.google.common.base.m) c1898ua.f18422h.get();
                    if (mVar.b()) {
                        str2 = ((ApplicationInfo) mVar.a()).dataDir;
                    } else {
                        Ka.a(Level.WARNING, c1898ua.a(), null, "Unable to get GMS application info, using defaults.", new Object[0]);
                        db2 = new Db(C1764mb.f18161c, new C1563ad(3, 7, false));
                        db3 = db2;
                    }
                }
                C1713jb c1713jb = new C1713jb(abstractC1754m1, str, "");
                String str3 = File.separator;
                String str4 = vcB.f17775d;
                String string = c1713jb.a().toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str3).length() + string.length());
                sb2.append(str2);
                sb2.append(str3);
                sb2.append(str4);
                sb2.append(str3);
                sb2.append(string);
                try {
                    FileInputStream fileInputStream = new FileInputStream(sb2.toString());
                    try {
                        Db db4 = new Db(C1764mb.a(AbstractC1805p1.h(fileInputStream)), new C1563ad(5, 2, false));
                        fileInputStream.close();
                        db3 = db4;
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (C1603d2 e10) {
                    Ka.a(Level.SEVERE, c1898ua.a(), e10, "Failed to parse snapshot from shared storage for %s", str);
                    db3 = new Db(null, new C1563ad(9, false));
                } catch (FileNotFoundException unused) {
                    Ka.a(Level.INFO, c1898ua.a(), null, "Shared storage file not found for %s", str);
                    db3 = new Db(null, new C1563ad(8, false));
                }
            } catch (Exception e11) {
                Ka.a(Level.WARNING, c1898ua.a(), e11, "Failed to read shared file for %s", str);
                db2 = new Db(C1764mb.f18161c, new C1563ad(3, 10, false));
            }
        }
        C1563ad c1563ad = db3.f17358b;
        C1764mb c1764mb = db3.f17357a;
        if (c1764mb != null) {
            return C1580bd.c(c1764mb, c1563ad);
        }
        try {
            FileInputStream fileInputStream2 = new FileInputStream((String) this.f17945b.get());
            try {
                A1 a10 = A1.f17265b;
                int i11 = C1585c1.f17929a;
                C1580bd c1580bdA = C1580bd.a(C1631ed.E(fileInputStream2, A1.f17266c), new C1563ad(4, c1563ad.f17884c, c1563ad.f17882a));
                fileInputStream2.close();
                return c1580bdA;
            } catch (Throwable th3) {
                try {
                    fileInputStream2.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException | RuntimeException unused2) {
            Ka.a(Level.INFO, c1898ua.a(), null, "Unable to retrieve flag snapshot for %s, using defaults.", str);
            return c1563ad.f17882a ? C1580bd.a(C1631ed.G(), new C1563ad(3, 11, true)) : C1580bd.c(C1764mb.f18161c, new C1563ad(3, 16, false));
        }
    }

    public final boolean b() {
        C1834qd c1834qd = this.f17944a.f18421g;
        zzaea zzaeaVar = zzaea.FILE;
        C1848rb c1848rbD = c1834qd.d();
        return c1848rbD.A() && c1848rbD.F().contains(zzaeaVar);
    }
}
