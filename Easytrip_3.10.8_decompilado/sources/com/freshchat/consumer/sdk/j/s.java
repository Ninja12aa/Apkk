package com.freshchat.consumer.sdk.j;

import android.graphics.Bitmap;
import com.squareup.picasso.Transformation;

/* loaded from: classes3.dex */
public class s implements Transformation {
    @Override // com.squareup.picasso.Transformation
    public String key() {
        return "circularly_cropped_bitmap";
    }

    @Override // com.squareup.picasso.Transformation
    public Bitmap transform(Bitmap bitmap) {
        Bitmap bitmap2;
        boolean z;
        try {
            Bitmap a = af.a(bitmap);
            if (a == null) {
                z = false;
                bitmap2 = bitmap;
            } else {
                bitmap2 = a;
                z = true;
            }
            if (!z) {
                return bitmap2;
            }
            bitmap.recycle();
            return bitmap2;
        } catch (Exception e) {
            q.a(e);
            return null;
        }
    }
}
