package com.google.android.libraries.barhopper;

import B.AbstractC0025m0;
import android.graphics.Bitmap;
import android.util.Log;
import c3.C0776a;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0855q0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.U;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import x4.C1891a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class BarhopperV3 implements Closeable {
    private static final long NULLPTR = 0;
    private static final String TAG = "BarhopperV3";
    private long nativePointer;

    public BarhopperV3() {
        System.loadLibrary("barhopper_v3");
    }

    private native void closeNative(long j);

    private native long createNative();

    private native long createNativeWithClientOptions(byte[] bArr);

    private native byte[] recognizeBitmapNative(long j, Bitmap bitmap, RecognitionOptions recognitionOptions);

    private native byte[] recognizeBufferNative(long j, int i6, int i7, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native byte[] recognizeNative(long j, int i6, int i7, byte[] bArr, RecognitionOptions recognitionOptions);

    private native byte[] recognizeStridedBufferNative(long j, int i6, int i7, int i8, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native byte[] recognizeStridedNative(long j, int i6, int i7, int i8, byte[] bArr, RecognitionOptions recognitionOptions);

    private static C1891a toProto(byte[] bArr) {
        bArr.getClass();
        try {
            X x6 = X.f6786b;
            D0 d02 = D0.f6711c;
            return C1891a.n(bArr, X.f6786b);
        } catch (C0855q0 e5) {
            throw new IllegalStateException("Received unexpected BarhopperResponse buffer: {0}", e5);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.nativePointer;
        if (j != 0) {
            closeNative(j);
            this.nativePointer = 0L;
        }
    }

    public void create() {
        if (this.nativePointer != 0) {
            Log.w(TAG, "Native pointer already exists.");
            return;
        }
        long createNative = createNative();
        this.nativePointer = createNative;
        if (createNative == 0) {
            throw new IllegalStateException("Failed to create native pointer.");
        }
    }

    public C1891a recognize(int i6, int i7, int i8, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions) {
        long j = this.nativePointer;
        if (j != 0) {
            return toProto(recognizeStridedBufferNative(j, i6, i7, i8, byteBuffer, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }

    public void create(C0776a c0776a) {
        if (this.nativePointer != 0) {
            Log.w(TAG, "Native pointer already exists.");
            return;
        }
        c0776a.getClass();
        try {
            int c6 = c0776a.c();
            byte[] bArr = new byte[c6];
            U u6 = new U(bArr, c6);
            c0776a.l(u6);
            if (c6 - u6.f6782d == 0) {
                long createNativeWithClientOptions = createNativeWithClientOptions(bArr);
                this.nativePointer = createNativeWithClientOptions;
                if (createNativeWithClientOptions == 0) {
                    throw new IllegalArgumentException("Failed to create native pointer with client options.");
                }
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e5) {
            throw new RuntimeException(AbstractC0025m0.D("Serializing ", C0776a.class.getName(), " to a byte array threw an IOException (should never happen)."), e5);
        }
    }

    public C1891a recognize(int i6, int i7, int i8, byte[] bArr, RecognitionOptions recognitionOptions) {
        long j = this.nativePointer;
        if (j != 0) {
            return toProto(recognizeStridedNative(j, i6, i7, i8, bArr, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }

    public C1891a recognize(int i6, int i7, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions) {
        long j = this.nativePointer;
        if (j != 0) {
            return toProto(recognizeBufferNative(j, i6, i7, byteBuffer, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }

    public C1891a recognize(int i6, int i7, byte[] bArr, RecognitionOptions recognitionOptions) {
        long j = this.nativePointer;
        if (j != 0) {
            return toProto(recognizeNative(j, i6, i7, bArr, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }

    public C1891a recognize(Bitmap bitmap, RecognitionOptions recognitionOptions) {
        if (this.nativePointer != 0) {
            Bitmap.Config config = bitmap.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            if (config != config2) {
                Log.d(TAG, "Input bitmap config is not ARGB_8888. Converting it to ARGB_8888 from ".concat(String.valueOf(bitmap.getConfig())));
                bitmap = bitmap.copy(config2, bitmap.isMutable());
            }
            return toProto(recognizeBitmapNative(this.nativePointer, bitmap, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }
}
