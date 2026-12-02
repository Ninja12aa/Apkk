package com.google.android.gms.tflite.internal;

import android.content.Context;
import com.google.android.gms.internal.tflite_java.zzi;
import com.google.android.gms.internal.tflite_java.zzo;
import com.google.android.gms.tflite.dynamite.TfLiteDynamite;

/* compiled from: com.google.android.gms:play-services-tflite-java@@16.3.0 */
/* loaded from: classes2.dex */
public class TfLiteJavaInitializerBase extends zzi {
    public TfLiteJavaInitializerBase(Context context) {
        super(context, TfLiteDynamite.createDefaultExecutor(), zzo.CUSTOMER_3P_JAVA_API);
    }

    @Override // com.google.android.gms.internal.tflite_java.zzi
    protected native void initializeNative(Object obj);
}
