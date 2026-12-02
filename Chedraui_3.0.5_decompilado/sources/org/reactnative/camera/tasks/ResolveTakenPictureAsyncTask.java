package org.reactnative.camera.tasks;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.reactnative.camera.RNCameraViewHelper;
import org.reactnative.camera.utils.RNFileUtils;

/* loaded from: classes3.dex */
public class ResolveTakenPictureAsyncTask extends AsyncTask<Void, Void, WritableMap> {
    private static final String ERROR_TAG = "E_TAKING_PICTURE_FAILED";
    private Bitmap mBitmap;
    private File mCacheDirectory;
    private int mDeviceOrientation;
    private byte[] mImageData;
    private ReadableMap mOptions;
    private PictureSavedDelegate mPictureSavedDelegate;
    private Promise mPromise;
    private int mSoftwareRotation;

    private int getImageRotation(int orientation) {
        if (orientation == 3) {
            return 180;
        }
        if (orientation != 6) {
            return orientation != 8 ? 0 : 270;
        }
        return 90;
    }

    public ResolveTakenPictureAsyncTask(byte[] imageData, Promise promise, ReadableMap options, File cacheDirectory, int deviceOrientation, int softwareRotation, PictureSavedDelegate delegate) {
        this.mPromise = promise;
        this.mOptions = options;
        this.mImageData = imageData;
        this.mCacheDirectory = cacheDirectory;
        this.mDeviceOrientation = deviceOrientation;
        this.mSoftwareRotation = softwareRotation;
        this.mPictureSavedDelegate = delegate;
    }

    private int getQuality() {
        return (int) (this.mOptions.getDouble("quality") * 100.0d);
    }

    private void loadBitmap() throws IOException {
        if (this.mBitmap == null) {
            byte[] bArr = this.mImageData;
            this.mBitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        if (this.mBitmap == null) {
            throw new IOException("Failed to decode Image Bitmap");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't wrap try/catch for region: R(33:8|9|(1:11)|12|13|(1:120)(2:17|(26:21|22|(1:24)|25|(1:29)|30|(1:118)(1:34)|35|(2:37|(1:(1:40)(10:41|42|43|(7:97|(4:102|103|(2:105|(1:107))|(1:109))|112|(1:114)|103|(0)|(0))(1:46)|47|48|(4:50|(3:66|(1:(1:72))(1:69)|70)|54|(1:58))(2:73|(4:75|76|77|78)(4:83|(3:92|(1:95)|96)|87|(1:91)))|59|60|61))(17:115|116|43|(0)|97|(10:102|103|(0)|(0)|47|48|(0)(0)|59|60|61)|112|(0)|103|(0)|(0)|47|48|(0)(0)|59|60|61))|117|42|43|(0)|97|(0)|112|(0)|103|(0)|(0)|47|48|(0)(0)|59|60|61))|119|22|(0)|25|(2:27|29)|30|(1:32)|118|35|(0)|117|42|43|(0)|97|(0)|112|(0)|103|(0)|(0)|47|48|(0)(0)|59|60|61) */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x010c, code lost:
    
        r2 = new androidx.exifinterface.media.ExifInterface(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0261, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0262, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011e A[Catch: IOException -> 0x0267, NotFoundException -> 0x0269, all -> 0x029a, TryCatch #6 {all -> 0x029a, blocks: (B:9:0x0038, B:11:0x003c, B:12:0x0049, B:15:0x0055, B:17:0x005d, B:19:0x0068, B:21:0x006e, B:22:0x0081, B:24:0x0089, B:25:0x009a, B:27:0x00a2, B:29:0x00aa, B:30:0x00b5, B:32:0x00bd, B:35:0x00c8, B:37:0x00d1, B:41:0x00e4, B:47:0x013f, B:50:0x0149, B:52:0x0168, B:54:0x01bc, B:56:0x01c4, B:58:0x01cc, B:66:0x0170, B:69:0x0190, B:70:0x01b1, B:72:0x01a2, B:73:0x01d8, B:75:0x01fb, B:83:0x020e, B:85:0x0216, B:87:0x0241, B:89:0x0249, B:91:0x0251, B:92:0x021e, B:95:0x0226, B:96:0x0231, B:97:0x00ff, B:103:0x011a, B:105:0x011e, B:107:0x0130, B:109:0x0135, B:111:0x010c, B:112:0x0111, B:114:0x0117, B:115:0x00eb, B:130:0x0271, B:122:0x0283), top: B:5:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0135 A[Catch: IOException -> 0x0267, NotFoundException -> 0x0269, all -> 0x029a, TryCatch #6 {all -> 0x029a, blocks: (B:9:0x0038, B:11:0x003c, B:12:0x0049, B:15:0x0055, B:17:0x005d, B:19:0x0068, B:21:0x006e, B:22:0x0081, B:24:0x0089, B:25:0x009a, B:27:0x00a2, B:29:0x00aa, B:30:0x00b5, B:32:0x00bd, B:35:0x00c8, B:37:0x00d1, B:41:0x00e4, B:47:0x013f, B:50:0x0149, B:52:0x0168, B:54:0x01bc, B:56:0x01c4, B:58:0x01cc, B:66:0x0170, B:69:0x0190, B:70:0x01b1, B:72:0x01a2, B:73:0x01d8, B:75:0x01fb, B:83:0x020e, B:85:0x0216, B:87:0x0241, B:89:0x0249, B:91:0x0251, B:92:0x021e, B:95:0x0226, B:96:0x0231, B:97:0x00ff, B:103:0x011a, B:105:0x011e, B:107:0x0130, B:109:0x0135, B:111:0x010c, B:112:0x0111, B:114:0x0117, B:115:0x00eb, B:130:0x0271, B:122:0x0283), top: B:5:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0117 A[Catch: IOException -> 0x0267, NotFoundException -> 0x0269, all -> 0x029a, TryCatch #6 {all -> 0x029a, blocks: (B:9:0x0038, B:11:0x003c, B:12:0x0049, B:15:0x0055, B:17:0x005d, B:19:0x0068, B:21:0x006e, B:22:0x0081, B:24:0x0089, B:25:0x009a, B:27:0x00a2, B:29:0x00aa, B:30:0x00b5, B:32:0x00bd, B:35:0x00c8, B:37:0x00d1, B:41:0x00e4, B:47:0x013f, B:50:0x0149, B:52:0x0168, B:54:0x01bc, B:56:0x01c4, B:58:0x01cc, B:66:0x0170, B:69:0x0190, B:70:0x01b1, B:72:0x01a2, B:73:0x01d8, B:75:0x01fb, B:83:0x020e, B:85:0x0216, B:87:0x0241, B:89:0x0249, B:91:0x0251, B:92:0x021e, B:95:0x0226, B:96:0x0231, B:97:0x00ff, B:103:0x011a, B:105:0x011e, B:107:0x0130, B:109:0x0135, B:111:0x010c, B:112:0x0111, B:114:0x0117, B:115:0x00eb, B:130:0x0271, B:122:0x0283), top: B:5:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089 A[Catch: IOException -> 0x0267, NotFoundException -> 0x0269, all -> 0x029a, TryCatch #6 {all -> 0x029a, blocks: (B:9:0x0038, B:11:0x003c, B:12:0x0049, B:15:0x0055, B:17:0x005d, B:19:0x0068, B:21:0x006e, B:22:0x0081, B:24:0x0089, B:25:0x009a, B:27:0x00a2, B:29:0x00aa, B:30:0x00b5, B:32:0x00bd, B:35:0x00c8, B:37:0x00d1, B:41:0x00e4, B:47:0x013f, B:50:0x0149, B:52:0x0168, B:54:0x01bc, B:56:0x01c4, B:58:0x01cc, B:66:0x0170, B:69:0x0190, B:70:0x01b1, B:72:0x01a2, B:73:0x01d8, B:75:0x01fb, B:83:0x020e, B:85:0x0216, B:87:0x0241, B:89:0x0249, B:91:0x0251, B:92:0x021e, B:95:0x0226, B:96:0x0231, B:97:0x00ff, B:103:0x011a, B:105:0x011e, B:107:0x0130, B:109:0x0135, B:111:0x010c, B:112:0x0111, B:114:0x0117, B:115:0x00eb, B:130:0x0271, B:122:0x0283), top: B:5:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1 A[Catch: IOException -> 0x0267, NotFoundException -> 0x0269, all -> 0x029a, TryCatch #6 {all -> 0x029a, blocks: (B:9:0x0038, B:11:0x003c, B:12:0x0049, B:15:0x0055, B:17:0x005d, B:19:0x0068, B:21:0x006e, B:22:0x0081, B:24:0x0089, B:25:0x009a, B:27:0x00a2, B:29:0x00aa, B:30:0x00b5, B:32:0x00bd, B:35:0x00c8, B:37:0x00d1, B:41:0x00e4, B:47:0x013f, B:50:0x0149, B:52:0x0168, B:54:0x01bc, B:56:0x01c4, B:58:0x01cc, B:66:0x0170, B:69:0x0190, B:70:0x01b1, B:72:0x01a2, B:73:0x01d8, B:75:0x01fb, B:83:0x020e, B:85:0x0216, B:87:0x0241, B:89:0x0249, B:91:0x0251, B:92:0x021e, B:95:0x0226, B:96:0x0231, B:97:0x00ff, B:103:0x011a, B:105:0x011e, B:107:0x0130, B:109:0x0135, B:111:0x010c, B:112:0x0111, B:114:0x0117, B:115:0x00eb, B:130:0x0271, B:122:0x0283), top: B:5:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0149 A[Catch: IOException -> 0x0267, NotFoundException -> 0x0269, all -> 0x029a, TRY_ENTER, TryCatch #6 {all -> 0x029a, blocks: (B:9:0x0038, B:11:0x003c, B:12:0x0049, B:15:0x0055, B:17:0x005d, B:19:0x0068, B:21:0x006e, B:22:0x0081, B:24:0x0089, B:25:0x009a, B:27:0x00a2, B:29:0x00aa, B:30:0x00b5, B:32:0x00bd, B:35:0x00c8, B:37:0x00d1, B:41:0x00e4, B:47:0x013f, B:50:0x0149, B:52:0x0168, B:54:0x01bc, B:56:0x01c4, B:58:0x01cc, B:66:0x0170, B:69:0x0190, B:70:0x01b1, B:72:0x01a2, B:73:0x01d8, B:75:0x01fb, B:83:0x020e, B:85:0x0216, B:87:0x0241, B:89:0x0249, B:91:0x0251, B:92:0x021e, B:95:0x0226, B:96:0x0231, B:97:0x00ff, B:103:0x011a, B:105:0x011e, B:107:0x0130, B:109:0x0135, B:111:0x010c, B:112:0x0111, B:114:0x0117, B:115:0x00eb, B:130:0x0271, B:122:0x0283), top: B:5:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d8 A[Catch: IOException -> 0x0267, NotFoundException -> 0x0269, all -> 0x029a, TryCatch #6 {all -> 0x029a, blocks: (B:9:0x0038, B:11:0x003c, B:12:0x0049, B:15:0x0055, B:17:0x005d, B:19:0x0068, B:21:0x006e, B:22:0x0081, B:24:0x0089, B:25:0x009a, B:27:0x00a2, B:29:0x00aa, B:30:0x00b5, B:32:0x00bd, B:35:0x00c8, B:37:0x00d1, B:41:0x00e4, B:47:0x013f, B:50:0x0149, B:52:0x0168, B:54:0x01bc, B:56:0x01c4, B:58:0x01cc, B:66:0x0170, B:69:0x0190, B:70:0x01b1, B:72:0x01a2, B:73:0x01d8, B:75:0x01fb, B:83:0x020e, B:85:0x0216, B:87:0x0241, B:89:0x0249, B:91:0x0251, B:92:0x021e, B:95:0x0226, B:96:0x0231, B:97:0x00ff, B:103:0x011a, B:105:0x011e, B:107:0x0130, B:109:0x0135, B:111:0x010c, B:112:0x0111, B:114:0x0117, B:115:0x00eb, B:130:0x0271, B:122:0x0283), top: B:5:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0103 A[ADDED_TO_REGION] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WritableMap doInBackground(Void... voids) {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayInputStream byteArrayInputStream2;
        ExifInterface exifInterface;
        boolean z;
        boolean z2;
        ReadableMap readableMap;
        boolean z3;
        WritableMap exifData;
        Bitmap bitmap;
        Bitmap bitmap2;
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("deviceOrientation", this.mDeviceOrientation);
        createMap.putInt("pictureOrientation", this.mOptions.hasKey("orientation") ? this.mOptions.getInt("orientation") : this.mDeviceOrientation);
        try {
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = "pictureOrientation";
        }
        try {
            try {
                byteArrayInputStream2 = new ByteArrayInputStream(this.mImageData);
                try {
                    if (this.mSoftwareRotation != 0) {
                        loadBitmap();
                        this.mBitmap = rotateBitmap(this.mBitmap, this.mSoftwareRotation);
                    }
                    if (this.mOptions.hasKey("fixOrientation") && this.mOptions.getBoolean("fixOrientation")) {
                        exifInterface = new ExifInterface(byteArrayInputStream2);
                        int attributeInt = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 0);
                        if (attributeInt != 0 && getImageRotation(attributeInt) != 0) {
                            loadBitmap();
                            this.mBitmap = rotateBitmap(this.mBitmap, getImageRotation(attributeInt));
                            z = true;
                            if (this.mOptions.hasKey("width")) {
                                loadBitmap();
                                this.mBitmap = resizeBitmap(this.mBitmap, this.mOptions.getInt("width"));
                            }
                            if (this.mOptions.hasKey("mirrorImage") && this.mOptions.getBoolean("mirrorImage")) {
                                loadBitmap();
                                this.mBitmap = flipHorizontally(this.mBitmap);
                            }
                            z2 = !this.mOptions.hasKey("exif") && this.mOptions.getBoolean("exif");
                            if (this.mOptions.hasKey("writeExif")) {
                                int i = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[this.mOptions.getType("writeExif").ordinal()];
                                if (i == 1) {
                                    z3 = this.mOptions.getBoolean("writeExif");
                                    readableMap = null;
                                    if (z2) {
                                    }
                                    if (this.mBitmap == null) {
                                        exifData = null;
                                        bitmap = this.mBitmap;
                                        if (bitmap != null) {
                                        }
                                        if (z2) {
                                        }
                                        bitmap2 = this.mBitmap;
                                        if (bitmap2 == null) {
                                        }
                                        byteArrayInputStream2.close();
                                        return createMap;
                                    }
                                    exifData = RNCameraViewHelper.getExifData(exifInterface);
                                    if (readableMap != null) {
                                    }
                                    bitmap = this.mBitmap;
                                    if (bitmap != null) {
                                    }
                                    if (z2) {
                                    }
                                    bitmap2 = this.mBitmap;
                                    if (bitmap2 == null) {
                                    }
                                    byteArrayInputStream2.close();
                                    return createMap;
                                }
                                if (i == 2) {
                                    readableMap = this.mOptions.getMap("writeExif");
                                    z3 = true;
                                    if (!z2 || z3) {
                                        if (this.mBitmap == null && readableMap == null && !z2) {
                                            exifData = null;
                                            bitmap = this.mBitmap;
                                            if (bitmap != null) {
                                                exifData.putInt("width", bitmap.getWidth());
                                                exifData.putInt("height", this.mBitmap.getHeight());
                                                if (z) {
                                                    exifData.putInt(ExifInterface.TAG_ORIENTATION, 1);
                                                }
                                            }
                                            if (z2) {
                                                WritableMap createMap2 = Arguments.createMap();
                                                createMap2.merge(exifData);
                                                createMap.putMap("exif", createMap2);
                                            }
                                        }
                                        exifData = RNCameraViewHelper.getExifData(exifInterface);
                                        if (readableMap != null) {
                                            exifData.merge(readableMap);
                                        }
                                        bitmap = this.mBitmap;
                                        if (bitmap != null) {
                                        }
                                        if (z2) {
                                        }
                                    } else {
                                        exifData = null;
                                    }
                                    bitmap2 = this.mBitmap;
                                    if (bitmap2 == null) {
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        byte[] bArr = this.mImageData;
                                        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                                        createMap.putInt("width", options.outWidth);
                                        createMap.putInt("height", options.outHeight);
                                        if (!this.mOptions.hasKey("doNotSave") || !this.mOptions.getBoolean("doNotSave")) {
                                            File file = new File(getImagePath());
                                            file.createNewFile();
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            fileOutputStream.write(this.mImageData);
                                            fileOutputStream.flush();
                                            fileOutputStream.close();
                                            if (z3 && readableMap != null) {
                                                ExifInterface exifInterface2 = new ExifInterface(file.getAbsolutePath());
                                                RNCameraViewHelper.setExifData(exifInterface2, readableMap);
                                                exifInterface2.saveAttributes();
                                            } else if (!z3) {
                                                ExifInterface exifInterface3 = new ExifInterface(file.getAbsolutePath());
                                                RNCameraViewHelper.clearExifData(exifInterface3);
                                                exifInterface3.saveAttributes();
                                            }
                                            createMap.putString("uri", Uri.fromFile(file).toString());
                                        }
                                        if (this.mOptions.hasKey("base64") && this.mOptions.getBoolean("base64")) {
                                            createMap.putString("base64", Base64.encodeToString(this.mImageData, 2));
                                        }
                                    } else {
                                        createMap.putInt("width", bitmap2.getWidth());
                                        createMap.putInt("height", this.mBitmap.getHeight());
                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                        if (!this.mBitmap.compress(Bitmap.CompressFormat.JPEG, getQuality(), byteArrayOutputStream)) {
                                            this.mPromise.reject(ERROR_TAG, "Could not compress image to JPEG");
                                            try {
                                                byteArrayInputStream2.close();
                                                return null;
                                            } catch (IOException e) {
                                                e.printStackTrace();
                                                return null;
                                            }
                                        }
                                        if (!this.mOptions.hasKey("doNotSave") || !this.mOptions.getBoolean("doNotSave")) {
                                            String writeStreamToFile = writeStreamToFile(byteArrayOutputStream);
                                            if (z3 && exifData != null) {
                                                ExifInterface exifInterface4 = new ExifInterface(writeStreamToFile);
                                                RNCameraViewHelper.setExifData(exifInterface4, exifData);
                                                exifInterface4.saveAttributes();
                                            }
                                            createMap.putString("uri", Uri.fromFile(new File(writeStreamToFile)).toString());
                                        }
                                        if (this.mOptions.hasKey("base64") && this.mOptions.getBoolean("base64")) {
                                            createMap.putString("base64", Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2));
                                        }
                                    }
                                    byteArrayInputStream2.close();
                                    return createMap;
                                }
                            }
                            readableMap = null;
                            z3 = true;
                            if (z2) {
                            }
                            if (this.mBitmap == null) {
                            }
                            exifData = RNCameraViewHelper.getExifData(exifInterface);
                            if (readableMap != null) {
                            }
                            bitmap = this.mBitmap;
                            if (bitmap != null) {
                            }
                            if (z2) {
                            }
                            bitmap2 = this.mBitmap;
                            if (bitmap2 == null) {
                            }
                            byteArrayInputStream2.close();
                            return createMap;
                        }
                    } else {
                        exifInterface = null;
                    }
                    z = false;
                    if (this.mOptions.hasKey("width")) {
                    }
                    if (this.mOptions.hasKey("mirrorImage")) {
                        loadBitmap();
                        this.mBitmap = flipHorizontally(this.mBitmap);
                    }
                    if (this.mOptions.hasKey("exif")) {
                    }
                    if (this.mOptions.hasKey("writeExif")) {
                    }
                    readableMap = null;
                    z3 = true;
                    if (z2) {
                    }
                    if (this.mBitmap == null) {
                    }
                    exifData = RNCameraViewHelper.getExifData(exifInterface);
                    if (readableMap != null) {
                    }
                    bitmap = this.mBitmap;
                    if (bitmap != null) {
                    }
                    if (z2) {
                    }
                    bitmap2 = this.mBitmap;
                    if (bitmap2 == null) {
                    }
                    byteArrayInputStream2.close();
                    return createMap;
                } catch (Resources.NotFoundException e2) {
                    e = e2;
                    this.mPromise.reject(ERROR_TAG, "Documents directory of the app could not be found.", e);
                    e.printStackTrace();
                    if (byteArrayInputStream2 == null) {
                        return null;
                    }
                    byteArrayInputStream2.close();
                    return null;
                } catch (IOException e3) {
                    e = e3;
                    this.mPromise.reject(ERROR_TAG, "An unknown I/O exception has occurred.", e);
                    e.printStackTrace();
                    if (byteArrayInputStream2 == null) {
                        return null;
                    }
                    byteArrayInputStream2.close();
                    return null;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
                return null;
            }
        } catch (Resources.NotFoundException e5) {
            e = e5;
            byteArrayInputStream2 = null;
        } catch (IOException e6) {
            e = e6;
            byteArrayInputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream = 0;
            if (byteArrayInputStream == 0) {
                throw th;
            }
            try {
                byteArrayInputStream.close();
                throw th;
            } catch (IOException e7) {
                e7.printStackTrace();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.reactnative.camera.tasks.ResolveTakenPictureAsyncTask$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$facebook$react$bridge$ReadableType;

        static {
            int[] iArr = new int[ReadableType.values().length];
            $SwitchMap$com$facebook$react$bridge$ReadableType = iArr;
            try {
                iArr[ReadableType.Boolean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Map.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private Bitmap rotateBitmap(Bitmap source, int angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
    }

    private Bitmap resizeBitmap(Bitmap bm, int newWidth) {
        return Bitmap.createScaledBitmap(bm, newWidth, (int) (bm.getHeight() * (newWidth / bm.getWidth())), true);
    }

    private Bitmap flipHorizontally(Bitmap source) {
        Matrix matrix = new Matrix();
        matrix.preScale(-1.0f, 1.0f);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
    }

    private String getImagePath() throws IOException {
        if (this.mOptions.hasKey("path")) {
            return this.mOptions.getString("path");
        }
        return RNFileUtils.getOutputFilePath(this.mCacheDirectory, ".jpg");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String writeStreamToFile(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        String str;
        FileOutputStream fileOutputStream;
        IOException iOException = null;
        iOException = null;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    str = getImagePath();
                    try {
                        fileOutputStream = new FileOutputStream(str);
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream = null;
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                th = th;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            str = null;
            fileOutputStream = null;
        }
        try {
            try {
                byteArrayOutputStream.writeTo(fileOutputStream);
                fileOutputStream.close();
            } catch (IOException e5) {
                e = e5;
                iOException = e;
                iOException.printStackTrace();
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                if (iOException != null) {
                }
            }
            if (iOException != null) {
                return str;
            }
            throw iOException;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(WritableMap response) {
        super.onPostExecute((ResolveTakenPictureAsyncTask) response);
        if (response != null) {
            if (this.mOptions.hasKey("fastMode") && this.mOptions.getBoolean("fastMode")) {
                WritableMap createMap = Arguments.createMap();
                createMap.putInt("id", this.mOptions.getInt("id"));
                createMap.putMap("data", response);
                this.mPictureSavedDelegate.onPictureSaved(createMap);
                return;
            }
            this.mPromise.resolve(response);
        }
    }
}
