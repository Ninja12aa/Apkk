package com.freshchat.consumer.sdk.j.a;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.StatFs;
import androidx.collection.LruCache;
import com.freshchat.consumer.sdk.j.a.b;
import com.freshchat.consumer.sdk.j.aa;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.aw;
import com.freshchat.consumer.sdk.j.q;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public class d {
    private static b rP;
    private static LruCache<String, Bitmap> rQ;
    private static a rR;
    private static d rU;
    private static final Bitmap.CompressFormat rO = Bitmap.CompressFormat.PNG;
    private static final Object rS = new Object();
    private static boolean rT = true;

    /* loaded from: classes3.dex */
    public static class a {
        public File rY;
        public int rW = 10485760;
        public int rX = 20971520;
        public Bitmap.CompressFormat rZ = d.rO;
        public int sa = 90;
        public boolean sb = true;
        public boolean sc = true;
        public boolean sd = false;
        public boolean se = false;

        public a(Context context, String str) {
            this.rY = d.R(context, str);
        }

        private static int bh(Context context) {
            return ((ActivityManager) context.getSystemService("activity")).getMemoryClass();
        }

        public void a(Context context, float f) {
            if (f < 0.05f || f > 0.8f) {
                throw new IllegalArgumentException("setMemCacheSizePercent - percent must be between 0.05 and 0.8 (inclusive)");
            }
            this.rW = Math.round(f * bh(context) * 1024.0f * 1024.0f);
        }
    }

    public d(a aVar) {
        b(aVar);
    }

    public static File R(Context context, String str) {
        File file = new File(context.getCacheDir().getPath() + File.separator + str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static d a(a aVar) {
        d dVar;
        synchronized (d.class) {
            if (rU == null) {
                rU = new d(aVar);
            }
            dVar = rU;
        }
        return dVar;
    }

    public static int b(Bitmap bitmap) {
        return bitmap.getRowBytes() * bitmap.getHeight();
    }

    private void b(a aVar) {
        rR = aVar;
        if (aVar.sb) {
            ai.d("ImageCache", "Memory cache created (size = " + rR.rW + ")");
            rQ = new g(this, rR.rW);
        }
        if (aVar.se) {
            jX();
        }
    }

    public static String bJ(String str) {
        return aa.aA(str);
    }

    public static long c(File file) {
        if (aw.eR()) {
            return file.getUsableSpace();
        }
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getBlockSize() * statFs.getAvailableBlocks();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r1 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0062, code lost:
    
        if (0 == 0) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return;
        }
        LruCache<String, Bitmap> lruCache = rQ;
        if (lruCache != null && lruCache.get(str) == null) {
            rQ.put(str, bitmap);
        }
        synchronized (rS) {
            if (rP != null) {
                String bJ = bJ(str);
                OutputStream outputStream = null;
                try {
                    try {
                        try {
                            b.c bE = rP.bE(bJ);
                            if (bE == null) {
                                b.a bF = rP.bF(bJ);
                                if (bF != null) {
                                    outputStream = bF.x(0);
                                    bitmap.compress(rR.rZ, rR.sa, outputStream);
                                    bF.commit();
                                    outputStream.close();
                                }
                            } else {
                                bE.ad(0).close();
                            }
                        } catch (Exception e) {
                            q.a(e);
                            if (0 != 0) {
                                try {
                                    outputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                        }
                    } catch (IOException e2) {
                        q.a(e2);
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            outputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            }
        }
    }

    public Bitmap bH(String str) {
        Bitmap bitmap;
        LruCache<String, Bitmap> lruCache = rQ;
        if (lruCache == null || (bitmap = lruCache.get(str)) == null) {
            return null;
        }
        ai.d("ImageCache", "Memory cache hit");
        return bitmap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0031, code lost:
    
        if (r4 != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0033, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x003e, code lost:
    
        if (r4 == null) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap bI(String str) {
        InputStream inputStream;
        String bJ = bJ(str);
        synchronized (rS) {
            while (rT) {
                try {
                    rS.wait();
                } catch (InterruptedException unused) {
                }
            }
            b bVar = rP;
            ?? r2 = 0;
            try {
                if (bVar != null) {
                    try {
                        b.c bE = bVar.bE(bJ);
                        if (bE != null) {
                            inputStream = bE.ad(0);
                            if (inputStream != null) {
                                try {
                                    Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    return decodeStream;
                                } catch (IOException e) {
                                    e = e;
                                    q.a(e);
                                }
                            }
                        } else {
                            inputStream = null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        inputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                r2 = bJ;
            }
        }
    }

    public void clearCache() {
        jY();
        synchronized (rS) {
            rT = true;
            b bVar = rP;
            if (bVar != null && !bVar.isClosed()) {
                try {
                    rP.delete();
                    ai.d("ImageCache", "Disk cache cleared");
                } catch (IOException e) {
                    q.a(e);
                }
                rP = null;
                jX();
            }
        }
    }

    public void close() {
        synchronized (rS) {
            b bVar = rP;
            if (bVar != null) {
                try {
                    if (!bVar.isClosed()) {
                        rP.close();
                        rP = null;
                        ai.d("ImageCache", "Disk cache closed");
                    }
                } catch (IOException e) {
                    q.a(e);
                }
            }
        }
    }

    public void flush() {
        synchronized (rS) {
            b bVar = rP;
            if (bVar != null) {
                try {
                    bVar.flush();
                    ai.d("ImageCache", "Disk cache flushed");
                } catch (IOException e) {
                    q.a(e);
                }
            }
        }
    }

    public void jX() {
        synchronized (rS) {
            b bVar = rP;
            if (bVar == null || bVar.isClosed()) {
                File file = rR.rY;
                if (rR.sc && file != null) {
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    if (c(file) > rR.rX) {
                        try {
                            rP = b.a(file, 1, 1, rR.rX);
                            ai.d("ImageCache", "Disk cache initialized");
                        } catch (IOException e) {
                            rR.rY = null;
                            q.a(e);
                        }
                    }
                }
            }
            rT = false;
            rS.notifyAll();
        }
    }

    public void jY() {
        LruCache<String, Bitmap> lruCache = rQ;
        if (lruCache != null) {
            lruCache.evictAll();
            ai.d("ImageCache", "Memory cache cleared");
        }
    }
}
