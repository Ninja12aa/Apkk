package org.reactnative.barcodedetector;

import android.content.Context;
import android.util.Log;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;

/* loaded from: classes3.dex */
public class RNBarcodeDetector {
    public static int ALL_FORMATS = 0;
    public static int ALTERNATE_MODE = 1;
    public static int INVERTED_MODE = 2;
    public static int NORMAL_MODE;
    private BarcodeScanner mBarcodeDetector = null;
    private int mBarcodeType = 0;
    private BarcodeScannerOptions.Builder mBuilder = new BarcodeScannerOptions.Builder().setBarcodeFormats(this.mBarcodeType, new int[0]);

    public boolean isOperational() {
        return true;
    }

    public RNBarcodeDetector(Context context) {
    }

    public BarcodeScanner getDetector() {
        if (this.mBarcodeDetector == null) {
            createBarcodeDetector();
        }
        return this.mBarcodeDetector;
    }

    public void setBarcodeType(int barcodeType) {
        if (barcodeType != this.mBarcodeType) {
            release();
            this.mBuilder.setBarcodeFormats(barcodeType, new int[0]);
            this.mBarcodeType = barcodeType;
        }
    }

    public void release() {
        BarcodeScanner barcodeScanner = this.mBarcodeDetector;
        if (barcodeScanner != null) {
            try {
                barcodeScanner.close();
            } catch (Exception unused) {
                Log.e("RNCamera", "Attempt to close BarcodeDetector failed");
            }
            this.mBarcodeDetector = null;
        }
    }

    private void createBarcodeDetector() {
        this.mBarcodeDetector = BarcodeScanning.getClient(this.mBuilder.build());
    }
}
