package com.freshchat.consumer.sdk.j.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.freshchat.consumer.sdk.j.ai;
import java.io.FileDescriptor;

/* loaded from: classes3.dex */
public class e extends f {
    protected int ka;
    protected int kb;

    public e(Context context, int i) {
        super(context);
        A(i);
    }

    private Bitmap B(int i) {
        ai.d("ImageResizer", "processBitmap - " + i);
        return a(this.kj, i, this.ka, this.kb);
    }

    public static int a(BitmapFactory.Options options, int i, int i2) {
        float f;
        float f2;
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 <= i2 && i4 <= i) {
            return 1;
        }
        if (i4 > i3) {
            f = i3;
            f2 = i2;
        } else {
            f = i4;
            f2 = i;
        }
        int round = Math.round(f / f2);
        while ((i4 * i3) / (round * round) > i * i2 * 2) {
            round++;
        }
        return round;
    }

    public static Bitmap a(Resources resources, int i, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, i, options);
        options.inSampleSize = a(options, i2, i3);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(resources, i, options);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap a(FileDescriptor fileDescriptor, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        Boolean bool = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
        options.inSampleSize = a(options, i, i2);
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 > i2 || i4 > i) {
            if (i4 > i3) {
                if (2048 < i4) {
                    i3 = Math.round(i3 * (2048 / i4));
                    i4 = 2048;
                }
            } else if (2048 < i3) {
                i4 = Math.round(i4 * (2048 / i3));
                i3 = 2048;
            }
            options.inJustDecodeBounds = false;
            Bitmap decodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
            return !bool.booleanValue() ? Bitmap.createScaledBitmap(decodeFileDescriptor, i4, i3, false) : decodeFileDescriptor;
        }
        bool = false;
        options.inJustDecodeBounds = false;
        Bitmap decodeFileDescriptor2 = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
        if (!bool.booleanValue()) {
        }
    }

    public void A(int i) {
        c(i, i);
    }

    public void c(int i, int i2) {
        this.ka = i;
        this.kb = i2;
    }

    @Override // com.freshchat.consumer.sdk.j.a.f
    protected Bitmap d(Object obj) {
        return B(Integer.parseInt(String.valueOf(obj)));
    }
}
