package com.huawei.hms.maps.utils;

import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes5.dex */
public abstract class maa {
    private volatile Bitmap a;

    public abstract Bitmap a(Context context);

    public Bitmap b(Context context) {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    this.a = a(context);
                }
            }
        }
        return this.a;
    }
}
