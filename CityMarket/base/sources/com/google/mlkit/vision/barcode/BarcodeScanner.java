package com.google.mlkit.vision.barcode;

import J6.b;
import androidx.annotation.NonNull;
import androidx.lifecycle.B;
import androidx.lifecycle.Lifecycle;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.interfaces.Detector;
import java.util.List;
import p227o5.C3127d;
import p243p5.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public interface BarcodeScanner extends Detector<List<Barcode>>, j {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    @B(Lifecycle.Event.ON_DESTROY)
    void close();

    @Override // p243p5.j
    @NonNull
    /* synthetic */ C3127d[] getOptionalFeatures();

    @NonNull
    Task<List<Barcode>> process(@NonNull b bVar);

    @NonNull
    Task<List<Barcode>> process(@NonNull InputImage inputImage);
}
