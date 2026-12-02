package com.freshchat.consumer.sdk.j.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.b.i;
import com.freshchat.consumer.sdk.j.a.b;
import com.freshchat.consumer.sdk.j.ad;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.q;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* loaded from: classes3.dex */
public class h extends e {
    private static b sf = null;
    private static File sg = null;
    private static boolean sh = true;
    private static final Object si = new Object();
    private static h sj;

    public h(Context context, int i) {
        super(context, i);
        if (sj == null) {
            synchronized (h.class) {
                if (sj == null) {
                    sj = this;
                    d(context);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Bitmap bK(String str) {
        Bitmap bitmap;
        Bitmap bitmap2;
        ai.d("ImageFetcher", "processBitmap - " + str);
        String bJ = d.bJ(str);
        synchronized (si) {
            while (sh) {
                try {
                    si.wait();
                } catch (InterruptedException unused) {
                }
            }
            b bVar = sf;
            bitmap = null;
            bitmap = null;
            Closeable closeable = null;
            String str2 = null;
            if (bVar != null) {
                try {
                    try {
                        b.c bE = bVar.bE(bJ);
                        if (bE == null) {
                            ai.d("ImageFetcher", "processBitmap, not found in http cache, downloading...");
                            b.a bF = sf.bF(bJ);
                            if (bF != null) {
                                if (a(str, bF.x(0))) {
                                    bF.commit();
                                } else {
                                    bF.abort();
                                }
                            }
                            bE = sf.bE(bJ);
                        }
                        if (bE != null) {
                            FileInputStream fileInputStream = (FileInputStream) bE.ad(0);
                            try {
                                FileDescriptor fd = fileInputStream.getFD();
                                closeable = fileInputStream;
                                bitmap2 = fd != null ? a(fd, this.ka, this.kb) : null;
                            } catch (IOException e) {
                                bJ = fileInputStream;
                                e = e;
                                q.a(e);
                                ad.a(bJ);
                                return bitmap;
                            } catch (IllegalStateException e2) {
                                bJ = fileInputStream;
                                e = e2;
                                q.a(e);
                                ad.a(bJ);
                                return bitmap;
                            } catch (Throwable th) {
                                str2 = fileInputStream;
                                th = th;
                                ad.a(str2);
                                throw th;
                            }
                        } else {
                            bitmap2 = null;
                        }
                        ad.a(closeable);
                        bitmap = bitmap2;
                    } catch (Throwable th2) {
                        th = th2;
                        str2 = bJ;
                    }
                } catch (IOException e3) {
                    e = e3;
                    bJ = null;
                } catch (IllegalStateException e4) {
                    e = e4;
                    bJ = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
        return bitmap;
    }

    private void bi(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
            i.a(context, R.string.freshchat_error_message_not_connected_to_internet);
        }
    }

    private void d(Context context) {
        bi(context);
        sg = d.R(context, "http");
    }

    private void ka() {
        synchronized (si) {
            b bVar = sf;
            if ((bVar == null || bVar.isClosed()) && d.c(sg) > 10485760) {
                try {
                    sf = b.a(sg, 1, 1, 10485760L);
                    ai.d("ImageFetcher", "HTTP cache initialized");
                } catch (IOException unused) {
                    sf = null;
                }
            }
            sh = false;
            si.notifyAll();
        }
    }

    public static void kb() {
    }

    public boolean a(String str, OutputStream outputStream) {
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        if (as.isEmpty(str)) {
            return false;
        }
        kb();
        URLConnection uRLConnection = null;
        try {
            URLConnection openConnection = new URL(str).openConnection();
            try {
                bufferedInputStream = new BufferedInputStream(openConnection.getInputStream(), 8192);
                try {
                    bufferedOutputStream = new BufferedOutputStream(outputStream, 8192);
                    while (true) {
                        try {
                            int read = bufferedInputStream.read();
                            if (read == -1) {
                                break;
                            }
                            bufferedOutputStream.write(read);
                        } catch (IOException e) {
                            e = e;
                            uRLConnection = openConnection;
                            try {
                                ai.d("FRESHCHAT", "Failed to load URL " + str);
                                q.a(e);
                                if (uRLConnection != null && (uRLConnection instanceof HttpURLConnection)) {
                                    ((HttpURLConnection) uRLConnection).disconnect();
                                }
                                ad.a(bufferedInputStream, bufferedOutputStream);
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                if (uRLConnection != null && (uRLConnection instanceof HttpURLConnection)) {
                                    ((HttpURLConnection) uRLConnection).disconnect();
                                }
                                ad.a(bufferedInputStream, bufferedOutputStream);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            uRLConnection = openConnection;
                            if (uRLConnection != null) {
                                ((HttpURLConnection) uRLConnection).disconnect();
                            }
                            ad.a(bufferedInputStream, bufferedOutputStream);
                            throw th;
                        }
                    }
                    if (openConnection != null && (openConnection instanceof HttpURLConnection)) {
                        ((HttpURLConnection) openConnection).disconnect();
                    }
                    ad.a(bufferedInputStream, bufferedOutputStream);
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    bufferedOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = null;
                }
            } catch (IOException e3) {
                e = e3;
                bufferedInputStream = null;
                bufferedOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = null;
                bufferedOutputStream = null;
            }
        } catch (IOException e4) {
            e = e4;
            bufferedInputStream = null;
            bufferedOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
            bufferedOutputStream = null;
        }
    }

    @Override // com.freshchat.consumer.sdk.j.a.e, com.freshchat.consumer.sdk.j.a.f
    protected Bitmap d(Object obj) {
        return bK(String.valueOf(obj));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.j.a.f
    public void fp() {
        super.fp();
        ka();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.j.a.f
    public void fr() {
        super.fr();
        synchronized (si) {
            b bVar = sf;
            if (bVar != null && !bVar.isClosed()) {
                try {
                    sf.delete();
                    ai.d("ImageFetcher", "HTTP cache cleared");
                } catch (IOException e) {
                    q.a(e);
                }
                sf = null;
                sh = true;
                ka();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.j.a.f
    public void fs() {
        super.fs();
        synchronized (si) {
            b bVar = sf;
            if (bVar != null) {
                try {
                    bVar.flush();
                    ai.d("ImageFetcher", "HTTP cache flushed");
                } catch (IOException e) {
                    q.a(e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.j.a.f
    public void ft() {
        super.ft();
        synchronized (si) {
            b bVar = sf;
            if (bVar != null) {
                try {
                    if (!bVar.isClosed()) {
                        sf.close();
                        sf = null;
                        ai.d("ImageFetcher", "HTTP cache closed");
                    }
                } catch (IOException e) {
                    q.a(e);
                }
            }
        }
    }
}
