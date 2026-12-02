package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c implements ResourceEncoder {

    /* renamed from: b, reason: collision with root package name */
    public static final Option f6533b = Option.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* renamed from: c, reason: collision with root package name */
    public static final Option f6534c = Option.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* renamed from: a, reason: collision with root package name */
    private final ArrayPool f6535a;

    public c(ArrayPool arrayPool) {
        this.f6535a = arrayPool;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, com.bumptech.glide.load.e eVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) eVar.c(f6534c);
        if (compressFormat != null) {
            return compressFormat;
        }
        if (bitmap.hasAlpha()) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    public com.bumptech.glide.load.c b(com.bumptech.glide.load.e eVar) {
        return com.bumptech.glide.load.c.TRANSFORMED;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #1 {all -> 0x0052, blocks: (B:3:0x001f, B:14:0x004e, B:16:0x0063, B:18:0x006c, B:39:0x0059, B:37:0x005c, B:31:0x005f), top: B:2:0x001f }] */
    @Override // com.bumptech.glide.load.Encoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(Resource resource, File file, com.bumptech.glide.load.e eVar) {
        boolean z6;
        Bitmap bitmap = (Bitmap) resource.get();
        Bitmap.CompressFormat d6 = d(bitmap, eVar);
        b1.a.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), d6);
        try {
            long b7 = a1.f.b();
            int intValue = ((Integer) eVar.c(f6533b)).intValue();
            OutputStream outputStream = null;
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    if (this.f6535a != null) {
                        outputStream = new com.bumptech.glide.load.data.c(fileOutputStream, this.f6535a);
                    } else {
                        outputStream = fileOutputStream;
                    }
                    bitmap.compress(d6, intValue, outputStream);
                    outputStream.close();
                    try {
                        outputStream.close();
                    } catch (IOException unused) {
                    }
                    z6 = true;
                } catch (IOException unused2) {
                    outputStream = fileOutputStream;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    z6 = false;
                    if (Log.isLoggable("BitmapEncoder", 2)) {
                    }
                    return z6;
                } catch (Throwable th) {
                    th = th;
                    outputStream = fileOutputStream;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Objects.toString(d6);
                a1.k.h(bitmap);
                a1.f.a(b7);
                Objects.toString(eVar.c(f6534c));
                bitmap.hasAlpha();
            }
            return z6;
        } finally {
            b1.a.e();
        }
    }
}
