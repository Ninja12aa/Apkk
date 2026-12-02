package com.huawei.hms.scankit.p;

/* compiled from: MsModel.java */
/* loaded from: classes5.dex */
public class y4 {
    private static byte[] a;
    private static byte[] b;
    private static byte[] c;

    public static byte[] a() {
        return b;
    }

    public static byte[] b() {
        return c;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:16:0x005e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    public static void c(android.content.Context r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "loadModel inputStream.close() IOException"
            java.lang.String r1 = "inputStream"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "load model...."
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MsModel"
            com.huawei.hms.scankit.p.o4.d(r3, r2)
            byte[] r2 = com.huawei.hms.scankit.p.y4.a
            if (r2 == 0) goto L1c
            return
        L1c:
            r2 = 0
            android.content.res.AssetManager r4 = r4.getAssets()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            java.io.InputStream r2 = r4.open(r5)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r4.append(r2)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            com.huawei.hms.scankit.p.o4.d(r3, r4)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            int r4 = r2.available()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r2.read(r4)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r2.close()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            com.huawei.hms.scankit.p.y4.a = r4     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r2.close()     // Catch: java.io.IOException -> L5e
            goto L61
        L46:
            r4 = move-exception
            goto L62
        L48:
            java.lang.String r4 = "loadModel Exception"
            com.huawei.hms.scankit.p.o4.b(r3, r4)     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.io.IOException -> L5e
            goto L61
        L53:
            java.lang.String r4 = "loadModel IOException"
            com.huawei.hms.scankit.p.o4.b(r3, r4)     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.io.IOException -> L5e
            goto L61
        L5e:
            com.huawei.hms.scankit.p.o4.b(r3, r0)
        L61:
            return
        L62:
            if (r2 == 0) goto L6b
            r2.close()     // Catch: java.io.IOException -> L68
            goto L6b
        L68:
            com.huawei.hms.scankit.p.o4.b(r3, r0)
        L6b:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.y4.c(android.content.Context, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:16:0x005e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    public static void a(android.content.Context r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "loadAngleModel inputStream.close() IOException"
            java.lang.String r1 = "3inputStream"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "load angle model...."
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MsModel"
            com.huawei.hms.scankit.p.o4.d(r3, r2)
            byte[] r2 = com.huawei.hms.scankit.p.y4.b
            if (r2 == 0) goto L1c
            return
        L1c:
            r2 = 0
            android.content.res.AssetManager r4 = r4.getAssets()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            java.io.InputStream r2 = r4.open(r5)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r4.append(r2)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            com.huawei.hms.scankit.p.o4.d(r3, r4)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            int r4 = r2.available()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r2.read(r4)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r2.close()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            com.huawei.hms.scankit.p.y4.b = r4     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r2.close()     // Catch: java.io.IOException -> L5e
            goto L61
        L46:
            r4 = move-exception
            goto L62
        L48:
            java.lang.String r4 = "loadAngleModel Exception"
            com.huawei.hms.scankit.p.o4.b(r3, r4)     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.io.IOException -> L5e
            goto L61
        L53:
            java.lang.String r4 = "loadAngleModel IOException"
            com.huawei.hms.scankit.p.o4.b(r3, r4)     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.io.IOException -> L5e
            goto L61
        L5e:
            com.huawei.hms.scankit.p.o4.b(r3, r0)
        L61:
            return
        L62:
            if (r2 == 0) goto L6b
            r2.close()     // Catch: java.io.IOException -> L68
            goto L6b
        L68:
            com.huawei.hms.scankit.p.o4.b(r3, r0)
        L6b:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.y4.a(android.content.Context, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:16:0x005e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    public static void b(android.content.Context r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "loadConerModel inputStream.close() IOException"
            java.lang.String r1 = "4inputStream"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "load corner model...."
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MsModel"
            com.huawei.hms.scankit.p.o4.d(r3, r2)
            byte[] r2 = com.huawei.hms.scankit.p.y4.c
            if (r2 == 0) goto L1c
            return
        L1c:
            r2 = 0
            android.content.res.AssetManager r4 = r4.getAssets()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            java.io.InputStream r2 = r4.open(r5)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r4.append(r2)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            com.huawei.hms.scankit.p.o4.d(r3, r4)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            int r4 = r2.available()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r2.read(r4)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r2.close()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            com.huawei.hms.scankit.p.y4.c = r4     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48 java.io.IOException -> L53
            r2.close()     // Catch: java.io.IOException -> L5e
            goto L61
        L46:
            r4 = move-exception
            goto L62
        L48:
            java.lang.String r4 = "loadConerModel Exception"
            com.huawei.hms.scankit.p.o4.b(r3, r4)     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.io.IOException -> L5e
            goto L61
        L53:
            java.lang.String r4 = "loadConerModel IOException"
            com.huawei.hms.scankit.p.o4.b(r3, r4)     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.io.IOException -> L5e
            goto L61
        L5e:
            com.huawei.hms.scankit.p.o4.b(r3, r0)
        L61:
            return
        L62:
            if (r2 == 0) goto L6b
            r2.close()     // Catch: java.io.IOException -> L68
            goto L6b
        L68:
            com.huawei.hms.scankit.p.o4.b(r3, r0)
        L6b:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.y4.b(android.content.Context, java.lang.String):void");
    }

    public static byte[] c() {
        return a;
    }
}
