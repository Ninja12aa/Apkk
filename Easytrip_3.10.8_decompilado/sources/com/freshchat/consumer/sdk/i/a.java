package com.freshchat.consumer.sdk.i;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import android.widget.ImageView;
import com.freshchat.consumer.sdk.activity.PictureAttachmentActivity;
import com.freshchat.consumer.sdk.j.ad;
import com.freshchat.consumer.sdk.j.af;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.p;
import com.freshchat.consumer.sdk.j.q;
import com.freshchat.consumer.sdk.j.x;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class a extends AsyncTask<Uri, Void, Bitmap> {
    private static String TAG = "com.freshchat.consumer.sdk.i.a";
    private final Context context;
    private final WeakReference<ImageView> gS;
    private final WeakReference<PictureAttachmentActivity.a> gT;
    private final int gU;
    private final WeakReference<com.freshchat.consumer.sdk.f.a> lm;

    public a(Context context, ImageView imageView, int i, PictureAttachmentActivity.a aVar, com.freshchat.consumer.sdk.f.a aVar2) {
        this.gS = new WeakReference<>(imageView);
        this.gU = i;
        this.context = context.getApplicationContext();
        this.gT = new WeakReference<>(aVar);
        this.lm = new WeakReference<>(aVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int a(Uri uri) {
        long j;
        ai.d(TAG, "Handling URI " + uri);
        InputStream b = b(uri);
        int cq = p.cq(this.context);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(b, null, options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        ai.d(TAG, "Orig " + i + " " + i2);
        long j2 = (long) cq;
        long j3 = 2073600;
        if (j2 < 2073600) {
            j3 = 921600;
            if (j2 < 921600) {
                j = (i * i2) / 409920;
                double d = j;
                int i3 = d > 1.0d ? 1 : d < 3.0d ? 2 : 4;
                ai.d(TAG, "Calculated scale " + i3);
                ad.a(b);
                return i3;
            }
        }
        j = (i * i2) / j3;
        double d2 = j;
        if (d2 > 1.0d) {
        }
        ai.d(TAG, "Calculated scale " + i3);
        ad.a(b);
        return i3;
    }

    private com.freshchat.consumer.sdk.f.a fu() {
        WeakReference<com.freshchat.consumer.sdk.f.a> weakReference = this.lm;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    InputStream b(Uri uri) {
        return this.gU == 126 ? ad.aE(uri.getPath()) : ad.d(this.context, uri);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Bitmap doInBackground(Uri... uriArr) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Bitmap createBitmap;
        File file;
        File file2;
        FileOutputStream fileOutputStream3 = null;
        if (uriArr == null || uriArr.length == 0) {
            return null;
        }
        Uri uri = uriArr[0];
        InputStream b = b(uri);
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = a(uri);
            int aG = af.aG(uri.getPath());
            Matrix matrix = new Matrix();
            if (aG != 0) {
                matrix.postRotate(aG);
            }
            Bitmap decodeStream = BitmapFactory.decodeStream(b, null, options);
            createBitmap = Bitmap.createBitmap(decodeStream, 0, 0, decodeStream.getWidth(), decodeStream.getHeight(), matrix, true);
            File R = com.freshchat.consumer.sdk.j.a.d.R(this.context, "freshchat");
            long nanoTime = System.nanoTime();
            file = new File(R, nanoTime + ".img");
            file2 = new File(R, nanoTime + ".img.t");
            fileOutputStream2 = new FileOutputStream(file);
        } catch (Exception e) {
            e = e;
            fileOutputStream2 = null;
            fileOutputStream = null;
        } catch (Throwable th) {
            th = th;
            fileOutputStream = null;
            ad.a(b, fileOutputStream3, fileOutputStream);
            throw th;
        }
        try {
            fileOutputStream = new FileOutputStream(file2);
            try {
                try {
                    createBitmap.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStream2);
                    createBitmap.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
                    ai.d(TAG, "Pic saved to " + file.getAbsolutePath());
                    PictureAttachmentActivity.a aVar = this.gT.get();
                    if (aVar != null) {
                        aVar.l(file.getAbsolutePath());
                        aVar.k(file2.getAbsolutePath());
                        aVar.setHeight(createBitmap.getHeight());
                        aVar.setWidth(createBitmap.getWidth());
                    }
                    x.bs(uri.toString());
                    ad.a(b, fileOutputStream2, fileOutputStream);
                    return createBitmap;
                } catch (Exception e2) {
                    e = e2;
                    q.a(e);
                    ad.a(b, fileOutputStream2, fileOutputStream);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream3 = fileOutputStream2;
                ad.a(b, fileOutputStream3, fileOutputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
            fileOutputStream3 = fileOutputStream2;
            ad.a(b, fileOutputStream3, fileOutputStream);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(Bitmap bitmap) {
        WeakReference<ImageView> weakReference = this.gS;
        if (weakReference == null || bitmap == null) {
            ai.e("FRESHCHAT_WARNING", " image view not present or bitmap is null");
            if (fu() != null) {
                fu().aI();
                return;
            }
            return;
        }
        ImageView imageView = weakReference.get();
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        if (fu() != null) {
            fu().aH();
        }
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
        if (fu() != null) {
            fu().aG();
        }
    }
}
