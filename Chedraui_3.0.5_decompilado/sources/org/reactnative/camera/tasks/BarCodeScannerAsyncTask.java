package org.reactnative.camera.tasks;

import android.os.AsyncTask;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;

/* loaded from: classes3.dex */
public class BarCodeScannerAsyncTask extends AsyncTask<Void, Void, Result> {
    private int mCameraViewHeight;
    private int mCameraViewWidth;
    private BarCodeScannerAsyncTaskDelegate mDelegate;
    private int mHeight;
    private byte[] mImageData;
    private boolean mLimitScanArea;
    private final MultiFormatReader mMultiFormatReader;
    private float mRatio;
    private float mScanAreaHeight;
    private float mScanAreaWidth;
    private float mScanAreaX;
    private float mScanAreaY;
    private int mWidth;

    public BarCodeScannerAsyncTask(BarCodeScannerAsyncTaskDelegate delegate, MultiFormatReader multiFormatReader, byte[] imageData, int width, int height, boolean limitScanArea, float scanAreaX, float scanAreaY, float scanAreaWidth, float scanAreaHeight, int cameraViewWidth, int cameraViewHeight, float ratio) {
        this.mImageData = imageData;
        this.mWidth = width;
        this.mHeight = height;
        this.mDelegate = delegate;
        this.mMultiFormatReader = multiFormatReader;
        this.mLimitScanArea = limitScanArea;
        this.mScanAreaX = scanAreaX;
        this.mScanAreaY = scanAreaY;
        this.mScanAreaWidth = scanAreaWidth;
        this.mScanAreaHeight = scanAreaHeight;
        this.mCameraViewWidth = cameraViewWidth;
        this.mCameraViewHeight = cameraViewHeight;
        this.mRatio = ratio;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Result doInBackground(Void... ignored) {
        if (!isCancelled() && this.mDelegate != null) {
            int i = (int) (this.mCameraViewHeight / this.mRatio);
            int i2 = this.mCameraViewWidth;
            float f = ((i - i2) / 2) + (this.mScanAreaY * i2);
            float f2 = i;
            float f3 = this.mScanAreaX;
            int i3 = this.mWidth;
            int i4 = (int) (f3 * i3);
            int i5 = this.mHeight;
            int i6 = (int) ((f / f2) * i5);
            int i7 = (int) (this.mScanAreaWidth * i3);
            int i8 = (int) (((this.mScanAreaHeight * i2) / f2) * i5);
            try {
                try {
                    try {
                        try {
                            try {
                                return this.mMultiFormatReader.decodeWithState(generateBitmapFromImageData(this.mImageData, i3, i5, false, i4, i6, i7, i8));
                            } catch (NotFoundException unused) {
                            }
                        } catch (NotFoundException unused2) {
                            byte[] bArr = this.mImageData;
                            int i9 = this.mWidth;
                            int i10 = this.mHeight;
                            return this.mMultiFormatReader.decodeWithState(generateBitmapFromImageData(bArr, i9, i10, true, (i9 - i7) - i4, (i10 - i8) - i6, i7, i8));
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } catch (NotFoundException unused3) {
                    byte[] rotateImage = rotateImage(this.mImageData, this.mWidth, this.mHeight);
                    int i11 = this.mHeight;
                    return this.mMultiFormatReader.decodeWithState(generateBitmapFromImageData(rotateImage, i11, this.mWidth, false, (i11 - i8) - i6, i4, i8, i7));
                }
            } catch (NotFoundException unused4) {
                byte[] rotateImage2 = rotateImage(this.mImageData, this.mWidth, this.mHeight);
                int i12 = this.mHeight;
                int i13 = this.mWidth;
                return this.mMultiFormatReader.decodeWithState(generateBitmapFromImageData(rotateImage2, i12, i13, true, i6, (i13 - i7) - i4, i8, i7));
            }
        }
        return null;
    }

    private byte[] rotateImage(byte[] imageData, int width, int height) {
        byte[] bArr = new byte[imageData.length];
        for (int i = 0; i < height; i++) {
            for (int i2 = 0; i2 < width; i2++) {
                bArr[(((i2 * height) + height) - i) - 1] = imageData[(i * width) + i2];
            }
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(Result result) {
        super.onPostExecute((BarCodeScannerAsyncTask) result);
        if (result != null) {
            this.mDelegate.onBarCodeRead(result, this.mWidth, this.mHeight, this.mImageData);
        }
        this.mDelegate.onBarCodeScanningTaskCompleted();
    }

    private BinaryBitmap generateBitmapFromImageData(byte[] imageData, int width, int height, boolean inverse, int left, int top, int sWidth, int sHeight) {
        PlanarYUVLuminanceSource planarYUVLuminanceSource;
        if (this.mLimitScanArea) {
            planarYUVLuminanceSource = new PlanarYUVLuminanceSource(imageData, width, height, left, top, sWidth, sHeight, false);
        } else {
            planarYUVLuminanceSource = new PlanarYUVLuminanceSource(imageData, width, height, 0, 0, width, height, false);
        }
        if (inverse) {
            return new BinaryBitmap(new HybridBinarizer(planarYUVLuminanceSource.invert()));
        }
        return new BinaryBitmap(new HybridBinarizer(planarYUVLuminanceSource));
    }
}
