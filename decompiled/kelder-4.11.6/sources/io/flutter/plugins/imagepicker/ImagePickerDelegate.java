package io.flutter.plugins.imagepicker;

import R4.l;
import X2.AbstractC0328t4;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import com.facebook.appevents.internal.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.plugins.imagepicker.ImagePickerCache;
import io.flutter.plugins.imagepicker.ImagePickerDelegate;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class ImagePickerDelegate implements PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {
    static final int REQUEST_CAMERA_IMAGE_PERMISSION = 2345;
    static final int REQUEST_CAMERA_VIDEO_PERMISSION = 2355;
    static final int REQUEST_CODE_CHOOSE_IMAGE_FROM_GALLERY = 2342;
    static final int REQUEST_CODE_CHOOSE_MEDIA_FROM_GALLERY = 2347;
    static final int REQUEST_CODE_CHOOSE_MULTI_IMAGE_FROM_GALLERY = 2346;
    static final int REQUEST_CODE_CHOOSE_MULTI_VIDEO_FROM_GALLERY = 2348;
    static final int REQUEST_CODE_CHOOSE_VIDEO_FROM_GALLERY = 2352;
    static final int REQUEST_CODE_TAKE_IMAGE_WITH_CAMERA = 2343;
    static final int REQUEST_CODE_TAKE_VIDEO_WITH_CAMERA = 2353;
    private final Activity activity;
    private final ImagePickerCache cache;
    private CameraDevice cameraDevice;
    private final ExecutorService executor;
    final String fileProviderName;
    private final FileUriResolver fileUriResolver;
    private final FileUtils fileUtils;
    private final ImageResizer imageResizer;
    private PendingCallState pendingCallState;
    private final Object pendingCallStateLock;
    private Uri pendingCameraMediaUri;
    private final PermissionManager permissionManager;

    /* renamed from: io.flutter.plugins.imagepicker.ImagePickerDelegate$2, reason: invalid class name */
    public class AnonymousClass2 implements FileUriResolver {
        final /* synthetic */ Activity val$activity;

        public AnonymousClass2(Activity activity) {
            this.val$activity = activity;
        }

        @Override // io.flutter.plugins.imagepicker.ImagePickerDelegate.FileUriResolver
        public void getFullImagePath(Uri uri, final OnPathReadyListener onPathReadyListener) {
            MediaScannerConnection.scanFile(this.val$activity, new String[]{uri != null ? uri.getPath() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: io.flutter.plugins.imagepicker.f
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str, Uri uri2) {
                    ImagePickerDelegate.OnPathReadyListener.this.onPathReady(str);
                }
            });
        }

        @Override // io.flutter.plugins.imagepicker.ImagePickerDelegate.FileUriResolver
        public Uri resolveFileProviderUriForFile(String str, File file) {
            return l0.c.getUriForFile(this.val$activity, str, file);
        }
    }

    public enum CameraDevice {
        REAR,
        FRONT
    }

    public interface FileUriResolver {
        void getFullImagePath(Uri uri, OnPathReadyListener onPathReadyListener);

        Uri resolveFileProviderUriForFile(String str, File file);
    }

    public class MediaPath {
        final String mimeType;
        final String path;

        public MediaPath(String str, String str2) {
            this.path = str;
            this.mimeType = str2;
        }

        public String getMimeType() {
            return this.mimeType;
        }

        public String getPath() {
            return this.path;
        }
    }

    public interface OnPathReadyListener {
        void onPathReady(String str);
    }

    public static class PendingCallState {
        public final l callback;
        public final ImageSelectionOptions imageOptions;
        public final VideoSelectionOptions videoOptions;

        public PendingCallState(ImageSelectionOptions imageSelectionOptions, VideoSelectionOptions videoSelectionOptions, l lVar) {
            this.imageOptions = imageSelectionOptions;
            this.videoOptions = videoSelectionOptions;
            this.callback = lVar;
        }
    }

    public interface PermissionManager {
        void askForPermission(String str, int i5);

        boolean isPermissionGranted(String str);

        boolean needRequestCameraPermission();
    }

    public ImagePickerDelegate(final Activity activity, ImageResizer imageResizer, ImagePickerCache imagePickerCache) {
        this(activity, imageResizer, null, null, null, imagePickerCache, new PermissionManager() { // from class: io.flutter.plugins.imagepicker.ImagePickerDelegate.1
            @Override // io.flutter.plugins.imagepicker.ImagePickerDelegate.PermissionManager
            public void askForPermission(String str, int i5) {
                AbstractC0328t4.d(activity, new String[]{str}, i5);
            }

            @Override // io.flutter.plugins.imagepicker.ImagePickerDelegate.PermissionManager
            public boolean isPermissionGranted(String str) {
                return AbstractC0328t4.a(activity, str) == 0;
            }

            @Override // io.flutter.plugins.imagepicker.ImagePickerDelegate.PermissionManager
            public boolean needRequestCameraPermission() {
                return ImagePickerUtils.needRequestCameraPermission(activity);
            }
        }, new AnonymousClass2(activity), new FileUtils(), Executors.newSingleThreadExecutor());
    }

    private File createTemporaryWritableFile(String str) {
        String uuid = UUID.randomUUID().toString();
        File cacheDir = this.activity.getCacheDir();
        try {
            cacheDir.mkdirs();
            return File.createTempFile(uuid, str, cacheDir);
        } catch (IOException e6) {
            throw new RuntimeException(e6);
        }
    }

    private File createTemporaryWritableImageFile() {
        return createTemporaryWritableFile(".jpg");
    }

    private File createTemporaryWritableVideoFile() {
        return createTemporaryWritableFile(".mp4");
    }

    private void finishWithAlreadyActiveError(l lVar) {
        ResultUtilsKt.completeWithError(lVar, new FlutterError("already_active", "Image picker is already active", null));
    }

    private void finishWithError(String str, String str2) {
        l lVar;
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState = this.pendingCallState;
                lVar = pendingCallState != null ? pendingCallState.callback : null;
                this.pendingCallState = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lVar == null) {
            this.cache.saveResult(null, str, str2);
        } else {
            ResultUtilsKt.completeWithError(lVar, new FlutterError(str, str2, null));
        }
    }

    private void finishWithListSuccess(ArrayList<String> arrayList) {
        l lVar;
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState = this.pendingCallState;
                lVar = pendingCallState != null ? pendingCallState.callback : null;
                this.pendingCallState = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lVar == null) {
            this.cache.saveResult(arrayList, null, null);
        } else {
            ResultUtilsKt.completeWithValue(lVar, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishWithSuccess(String str) {
        l lVar;
        ArrayList<String> arrayList = new ArrayList<>();
        if (str != null) {
            arrayList.add(str);
        }
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState = this.pendingCallState;
                lVar = pendingCallState != null ? pendingCallState.callback : null;
                this.pendingCallState = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lVar != null) {
            ResultUtilsKt.completeWithValue(lVar, arrayList);
        } else {
            if (arrayList.isEmpty()) {
                return;
            }
            this.cache.saveResult(arrayList, null, null);
        }
    }

    private ArrayList<MediaPath> getPathsFromIntent(Intent intent, boolean z2) {
        String pathFromUri;
        ArrayList<MediaPath> arrayList = new ArrayList<>();
        Uri data = intent.getData();
        if (data != null) {
            String pathFromUri2 = this.fileUtils.getPathFromUri(this.activity, data);
            if (pathFromUri2 == null) {
                return null;
            }
            arrayList.add(new MediaPath(pathFromUri2, null));
            return arrayList;
        }
        if (intent.getClipData() == null) {
            return null;
        }
        for (int i5 = 0; i5 < intent.getClipData().getItemCount(); i5++) {
            Uri uri = intent.getClipData().getItemAt(i5).getUri();
            if (uri == null || (pathFromUri = this.fileUtils.getPathFromUri(this.activity, uri)) == null) {
                return null;
            }
            arrayList.add(new MediaPath(pathFromUri, z2 ? this.activity.getContentResolver().getType(uri) : null));
        }
        return arrayList;
    }

    private String getResizedImagePath(String str, ImageSelectionOptions imageSelectionOptions) {
        return this.imageResizer.resizeImageIfNeeded(str, imageSelectionOptions.getMaxWidth(), imageSelectionOptions.getMaxHeight(), (int) imageSelectionOptions.getQuality());
    }

    private void grantUriPermissions(Intent intent, Uri uri) {
        List<ResolveInfo> queryIntentActivitiesPreApi33;
        PackageManager.ResolveInfoFlags of;
        PackageManager packageManager = this.activity.getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            of = PackageManager.ResolveInfoFlags.of(65536L);
            queryIntentActivitiesPreApi33 = packageManager.queryIntentActivities(intent, of);
        } else {
            queryIntentActivitiesPreApi33 = queryIntentActivitiesPreApi33(packageManager, intent);
        }
        Iterator<ResolveInfo> it = queryIntentActivitiesPreApi33.iterator();
        while (it.hasNext()) {
            this.activity.grantUriPermission(it.next().activityInfo.packageName, uri, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleCaptureImageResult, reason: merged with bridge method [inline-methods] */
    public void lambda$onActivityResult$3(int i5) {
        if (i5 != -1) {
            finishWithSuccess(null);
            return;
        }
        Uri uri = this.pendingCameraMediaUri;
        FileUriResolver fileUriResolver = this.fileUriResolver;
        if (uri == null) {
            uri = Uri.parse(this.cache.retrievePendingCameraMediaUriPath());
        }
        fileUriResolver.getFullImagePath(uri, new e(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleCaptureVideoResult, reason: merged with bridge method [inline-methods] */
    public void lambda$onActivityResult$6(int i5) {
        if (i5 != -1) {
            finishWithSuccess(null);
            return;
        }
        Uri uri = this.pendingCameraMediaUri;
        FileUriResolver fileUriResolver = this.fileUriResolver;
        if (uri == null) {
            uri = Uri.parse(this.cache.retrievePendingCameraMediaUriPath());
        }
        fileUriResolver.getFullImagePath(uri, new e(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleChooseImageResult, reason: merged with bridge method [inline-methods] */
    public void lambda$onActivityResult$0(int i5, Intent intent) {
        if (i5 != -1 || intent == null) {
            finishWithSuccess(null);
            return;
        }
        ArrayList<MediaPath> pathsFromIntent = getPathsFromIntent(intent, false);
        if (pathsFromIntent == null) {
            finishWithError("no_valid_image_uri", "Cannot find the selected image.");
        } else {
            handleMediaResult(pathsFromIntent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleChooseMediaResult, reason: merged with bridge method [inline-methods] */
    public void lambda$onActivityResult$4(int i5, Intent intent) {
        if (i5 != -1 || intent == null) {
            finishWithSuccess(null);
            return;
        }
        ArrayList<MediaPath> pathsFromIntent = getPathsFromIntent(intent, true);
        if (pathsFromIntent == null) {
            finishWithError("no_valid_media_uri", "Cannot find the selected media.");
        } else {
            handleMediaResult(pathsFromIntent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleChooseMultiImageResult, reason: merged with bridge method [inline-methods] */
    public void lambda$onActivityResult$1(int i5, Intent intent) {
        if (i5 != -1 || intent == null) {
            finishWithSuccess(null);
            return;
        }
        ArrayList<MediaPath> pathsFromIntent = getPathsFromIntent(intent, false);
        if (pathsFromIntent == null) {
            finishWithError("missing_valid_image_uri", "Cannot find at least one of the selected images.");
        } else {
            handleMediaResult(pathsFromIntent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleChooseMultiVideoResult, reason: merged with bridge method [inline-methods] */
    public void lambda$onActivityResult$2(int i5, Intent intent) {
        if (i5 != -1 || intent == null) {
            finishWithSuccess(null);
            return;
        }
        ArrayList<MediaPath> pathsFromIntent = getPathsFromIntent(intent, false);
        if (pathsFromIntent == null) {
            finishWithError("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
        } else {
            handleMediaResult(pathsFromIntent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleChooseVideoResult, reason: merged with bridge method [inline-methods] */
    public void lambda$onActivityResult$5(int i5, Intent intent) {
        if (i5 != -1 || intent == null) {
            finishWithSuccess(null);
            return;
        }
        ArrayList<MediaPath> pathsFromIntent = getPathsFromIntent(intent, false);
        if (pathsFromIntent == null || pathsFromIntent.size() < 1) {
            finishWithError("no_valid_video_uri", "Cannot find the selected video.");
        } else {
            finishWithSuccess(pathsFromIntent.get(0).path);
        }
    }

    private void handleMediaResult(ArrayList<MediaPath> arrayList) {
        ImageSelectionOptions imageSelectionOptions;
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState = this.pendingCallState;
                imageSelectionOptions = pendingCallState != null ? pendingCallState.imageOptions : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        int i5 = 0;
        if (imageSelectionOptions == null) {
            while (i5 < arrayList.size()) {
                arrayList2.add(arrayList.get(i5).path);
                i5++;
            }
            finishWithListSuccess(arrayList2);
            return;
        }
        while (i5 < arrayList.size()) {
            MediaPath mediaPath = arrayList.get(i5);
            String str = mediaPath.path;
            String str2 = mediaPath.mimeType;
            if (str2 == null || !str2.startsWith("video/")) {
                str = getResizedImagePath(mediaPath.path, imageSelectionOptions);
            }
            arrayList2.add(str);
            i5++;
        }
        finishWithListSuccess(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleCaptureImageResult$7(String str) {
        handleImageResult(str, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r1 >= 2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r7 >= 2) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void launchMultiPickImageFromGalleryIntent(java.lang.Boolean r10, int r11) {
        /*
            r9 = this;
            boolean r10 = r10.booleanValue()
            r0 = 1
            if (r10 == 0) goto L53
            h.c r10 = new h.c
            r10.<init>(r11)
            android.app.Activity r11 = r9.activity
            h.e r1 = h.C1426e.f9865a
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 2
            r4 = 30
            r5 = 33
            if (r2 < r5) goto L1a
            goto L25
        L1a:
            r6 = 0
            if (r2 < r4) goto L24
            int r7 = G1.c.A()
            if (r7 < r3) goto L24
            goto L25
        L24:
            r0 = r6
        L25:
            if (r0 == 0) goto L2c
            int r0 = F1.b.a()
            goto L2f
        L2c:
            r0 = 2147483647(0x7fffffff, float:NaN)
        L2f:
            h.d r6 = h.C1425d.f9864a
            h.f r7 = h.C1427f.f9866a
            g.k r8 = new g.k
            r8.<init>()
            r8.f8937a = r1
            if (r2 < r5) goto L3d
            goto L45
        L3d:
            if (r2 < r4) goto L48
            int r1 = G1.c.A()
            if (r1 < r3) goto L48
        L45:
            F1.b.a()
        L48:
            r8.f8937a = r7
            r8.f8938b = r0
            r8.f8939c = r6
            android.content.Intent r10 = r10.a(r11, r8)
            goto L64
        L53:
            android.content.Intent r10 = new android.content.Intent
            java.lang.String r11 = "android.intent.action.GET_CONTENT"
            r10.<init>(r11)
            java.lang.String r11 = "image/*"
            r10.setType(r11)
            java.lang.String r11 = "android.intent.extra.ALLOW_MULTIPLE"
            r10.putExtra(r11, r0)
        L64:
            android.app.Activity r11 = r9.activity
            r0 = 2346(0x92a, float:3.287E-42)
            r11.startActivityForResult(r10, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.imagepicker.ImagePickerDelegate.launchMultiPickImageFromGalleryIntent(java.lang.Boolean, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r1 >= 2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r7 >= 2) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void launchMultiPickVideoFromGalleryIntent(java.lang.Boolean r10, int r11) {
        /*
            r9 = this;
            boolean r10 = r10.booleanValue()
            r0 = 1
            if (r10 == 0) goto L53
            h.c r10 = new h.c
            r10.<init>(r11)
            android.app.Activity r11 = r9.activity
            h.e r1 = h.C1426e.f9865a
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 2
            r4 = 30
            r5 = 33
            if (r2 < r5) goto L1a
            goto L25
        L1a:
            r6 = 0
            if (r2 < r4) goto L24
            int r7 = G1.c.A()
            if (r7 < r3) goto L24
            goto L25
        L24:
            r0 = r6
        L25:
            if (r0 == 0) goto L2c
            int r0 = F1.b.a()
            goto L2f
        L2c:
            r0 = 2147483647(0x7fffffff, float:NaN)
        L2f:
            h.d r6 = h.C1425d.f9864a
            h.g r7 = h.C1428g.f9867a
            g.k r8 = new g.k
            r8.<init>()
            r8.f8937a = r1
            if (r2 < r5) goto L3d
            goto L45
        L3d:
            if (r2 < r4) goto L48
            int r1 = G1.c.A()
            if (r1 < r3) goto L48
        L45:
            F1.b.a()
        L48:
            r8.f8937a = r7
            r8.f8938b = r0
            r8.f8939c = r6
            android.content.Intent r10 = r10.a(r11, r8)
            goto L64
        L53:
            android.content.Intent r10 = new android.content.Intent
            java.lang.String r11 = "android.intent.action.GET_CONTENT"
            r10.<init>(r11)
            java.lang.String r11 = "video/*"
            r10.setType(r11)
            java.lang.String r11 = "android.intent.extra.ALLOW_MULTIPLE"
            r10.putExtra(r11, r0)
        L64:
            android.app.Activity r11 = r9.activity
            r0 = 2348(0x92c, float:3.29E-42)
            r11.startActivityForResult(r10, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.imagepicker.ImagePickerDelegate.launchMultiPickVideoFromGalleryIntent(java.lang.Boolean, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r1 >= 2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if (r8 >= 2) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void launchPickImageFromGalleryIntent(java.lang.Boolean r11) {
        /*
            r10 = this;
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L54
            androidx.fragment.app.d0 r11 = new androidx.fragment.app.d0
            r0 = 1
            r11.<init>(r0)
            android.app.Activity r0 = r10.activity
            h.e r1 = h.C1426e.f9865a
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 2
            r4 = 30
            r5 = 33
            r6 = 1
            if (r2 < r5) goto L1b
            goto L26
        L1b:
            r7 = 0
            if (r2 < r4) goto L25
            int r8 = G1.c.A()
            if (r8 < r3) goto L25
            goto L26
        L25:
            r6 = r7
        L26:
            if (r6 == 0) goto L2d
            int r6 = F1.b.a()
            goto L30
        L2d:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L30:
            h.d r7 = h.C1425d.f9864a
            h.f r8 = h.C1427f.f9866a
            g.k r9 = new g.k
            r9.<init>()
            r9.f8937a = r1
            if (r2 < r5) goto L3e
            goto L46
        L3e:
            if (r2 < r4) goto L49
            int r1 = G1.c.A()
            if (r1 < r3) goto L49
        L46:
            F1.b.a()
        L49:
            r9.f8937a = r8
            r9.f8938b = r6
            r9.f8939c = r7
            android.content.Intent r11 = r11.d(r0, r9)
            goto L60
        L54:
            android.content.Intent r11 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.GET_CONTENT"
            r11.<init>(r0)
            java.lang.String r0 = "image/*"
            r11.setType(r0)
        L60:
            android.app.Activity r0 = r10.activity
            r1 = 2342(0x926, float:3.282E-42)
            r0.startActivityForResult(r11, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.imagepicker.ImagePickerDelegate.launchPickImageFromGalleryIntent(java.lang.Boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r5 >= 2) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r8 >= 2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        if (r5 >= 2) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002e, code lost:
    
        if (r8 >= 2) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void launchPickMediaFromGalleryIntent(io.flutter.plugins.imagepicker.GeneralOptions r10) {
        /*
            r9 = this;
            boolean r0 = r10.getUsePhotoPicker()
            if (r0 == 0) goto L8d
            boolean r0 = r10.getAllowMultiple()
            h.d r1 = h.C1425d.f9864a
            h.e r2 = h.C1426e.f9865a
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = 2
            r5 = 30
            r6 = 33
            if (r0 == 0) goto L54
            int r10 = io.flutter.plugins.imagepicker.ImagePickerUtils.getLimitFromOption(r10)
            h.c r0 = new h.c
            r0.<init>(r10)
            android.app.Activity r10 = r9.activity
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r6) goto L28
            goto L30
        L28:
            if (r7 < r5) goto L34
            int r8 = G1.c.A()
            if (r8 < r4) goto L34
        L30:
            int r3 = F1.b.a()
        L34:
            g.k r8 = new g.k
            r8.<init>()
            r8.f8937a = r2
            if (r7 < r6) goto L3e
            goto L46
        L3e:
            if (r7 < r5) goto L49
            int r5 = G1.c.A()
            if (r5 < r4) goto L49
        L46:
            F1.b.a()
        L49:
            r8.f8937a = r2
            r8.f8938b = r3
            r8.f8939c = r1
            android.content.Intent r10 = r0.a(r10, r8)
            goto Lb0
        L54:
            androidx.fragment.app.d0 r10 = new androidx.fragment.app.d0
            r0 = 1
            r10.<init>(r0)
            android.app.Activity r0 = r9.activity
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r6) goto L61
            goto L69
        L61:
            if (r7 < r5) goto L6d
            int r8 = G1.c.A()
            if (r8 < r4) goto L6d
        L69:
            int r3 = F1.b.a()
        L6d:
            g.k r8 = new g.k
            r8.<init>()
            r8.f8937a = r2
            if (r7 < r6) goto L77
            goto L7f
        L77:
            if (r7 < r5) goto L82
            int r5 = G1.c.A()
            if (r5 < r4) goto L82
        L7f:
            F1.b.a()
        L82:
            r8.f8937a = r2
            r8.f8938b = r3
            r8.f8939c = r1
            android.content.Intent r10 = r10.d(r0, r8)
            goto Lb0
        L8d:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.GET_CONTENT"
            r0.<init>(r1)
        */
        //  java.lang.String r1 = "*/*"
        /*
            r0.setType(r1)
            java.lang.String r1 = "video/*"
            java.lang.String r2 = "image/*"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            java.lang.String r2 = "CONTENT_TYPE"
            r0.putExtra(r2, r1)
            java.lang.String r1 = "android.intent.extra.ALLOW_MULTIPLE"
            boolean r10 = r10.getAllowMultiple()
            r0.putExtra(r1, r10)
            r10 = r0
        Lb0:
            android.app.Activity r0 = r9.activity
            r1 = 2347(0x92b, float:3.289E-42)
            r0.startActivityForResult(r10, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.imagepicker.ImagePickerDelegate.launchPickMediaFromGalleryIntent(io.flutter.plugins.imagepicker.GeneralOptions):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r1 >= 2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if (r8 >= 2) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void launchPickVideoFromGalleryIntent(java.lang.Boolean r11) {
        /*
            r10 = this;
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L54
            androidx.fragment.app.d0 r11 = new androidx.fragment.app.d0
            r0 = 1
            r11.<init>(r0)
            android.app.Activity r0 = r10.activity
            h.e r1 = h.C1426e.f9865a
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 2
            r4 = 30
            r5 = 33
            r6 = 1
            if (r2 < r5) goto L1b
            goto L26
        L1b:
            r7 = 0
            if (r2 < r4) goto L25
            int r8 = G1.c.A()
            if (r8 < r3) goto L25
            goto L26
        L25:
            r6 = r7
        L26:
            if (r6 == 0) goto L2d
            int r6 = F1.b.a()
            goto L30
        L2d:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L30:
            h.d r7 = h.C1425d.f9864a
            h.g r8 = h.C1428g.f9867a
            g.k r9 = new g.k
            r9.<init>()
            r9.f8937a = r1
            if (r2 < r5) goto L3e
            goto L46
        L3e:
            if (r2 < r4) goto L49
            int r1 = G1.c.A()
            if (r1 < r3) goto L49
        L46:
            F1.b.a()
        L49:
            r9.f8937a = r8
            r9.f8938b = r6
            r9.f8939c = r7
            android.content.Intent r11 = r11.d(r0, r9)
            goto L60
        L54:
            android.content.Intent r11 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.GET_CONTENT"
            r11.<init>(r0)
            java.lang.String r0 = "video/*"
            r11.setType(r0)
        L60:
            android.app.Activity r0 = r10.activity
            r1 = 2352(0x930, float:3.296E-42)
            r0.startActivityForResult(r11, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.imagepicker.ImagePickerDelegate.launchPickVideoFromGalleryIntent(java.lang.Boolean):void");
    }

    private void launchTakeImageWithCameraIntent() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (this.cameraDevice == CameraDevice.FRONT) {
            useFrontCamera(intent);
        }
        File createTemporaryWritableImageFile = createTemporaryWritableImageFile();
        this.pendingCameraMediaUri = Uri.parse("file:" + createTemporaryWritableImageFile.getAbsolutePath());
        Uri resolveFileProviderUriForFile = this.fileUriResolver.resolveFileProviderUriForFile(this.fileProviderName, createTemporaryWritableImageFile);
        intent.putExtra("output", resolveFileProviderUriForFile);
        grantUriPermissions(intent, resolveFileProviderUriForFile);
        try {
            try {
                this.activity.startActivityForResult(intent, REQUEST_CODE_TAKE_IMAGE_WITH_CAMERA);
            } catch (ActivityNotFoundException unused) {
                createTemporaryWritableImageFile.delete();
                finishWithError("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (SecurityException e6) {
            e6.printStackTrace();
            finishWithError("no_available_camera", "No cameras available for taking pictures.");
        }
    }

    private void launchTakeVideoWithCameraIntent() {
        VideoSelectionOptions videoSelectionOptions;
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState = this.pendingCallState;
                videoSelectionOptions = pendingCallState != null ? pendingCallState.videoOptions : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (videoSelectionOptions != null && videoSelectionOptions.getMaxDurationSeconds() != null) {
            intent.putExtra("android.intent.extra.durationLimit", videoSelectionOptions.getMaxDurationSeconds().intValue());
        }
        if (this.cameraDevice == CameraDevice.FRONT) {
            useFrontCamera(intent);
        }
        File createTemporaryWritableVideoFile = createTemporaryWritableVideoFile();
        this.pendingCameraMediaUri = Uri.parse("file:" + createTemporaryWritableVideoFile.getAbsolutePath());
        Uri resolveFileProviderUriForFile = this.fileUriResolver.resolveFileProviderUriForFile(this.fileProviderName, createTemporaryWritableVideoFile);
        intent.putExtra("output", resolveFileProviderUriForFile);
        grantUriPermissions(intent, resolveFileProviderUriForFile);
        try {
            try {
                this.activity.startActivityForResult(intent, REQUEST_CODE_TAKE_VIDEO_WITH_CAMERA);
            } catch (ActivityNotFoundException unused) {
                createTemporaryWritableVideoFile.delete();
                finishWithError("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (SecurityException e6) {
            e6.printStackTrace();
            finishWithError("no_available_camera", "No cameras available for taking pictures.");
        }
    }

    private boolean needRequestCameraPermission() {
        PermissionManager permissionManager = this.permissionManager;
        if (permissionManager == null) {
            return false;
        }
        return permissionManager.needRequestCameraPermission();
    }

    private static List<ResolveInfo> queryIntentActivitiesPreApi33(PackageManager packageManager, Intent intent) {
        return packageManager.queryIntentActivities(intent, 65536);
    }

    private boolean setPendingOptionsAndResult(ImageSelectionOptions imageSelectionOptions, VideoSelectionOptions videoSelectionOptions, l lVar) {
        synchronized (this.pendingCallStateLock) {
            try {
                if (this.pendingCallState != null) {
                    return false;
                }
                this.pendingCallState = new PendingCallState(imageSelectionOptions, videoSelectionOptions, lVar);
                this.cache.clear();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void useFrontCamera(Intent intent) {
        intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
        if (Build.VERSION.SDK_INT >= 26) {
            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
        }
    }

    public void chooseImageFromGallery(ImageSelectionOptions imageSelectionOptions, boolean z2, l lVar) {
        if (setPendingOptionsAndResult(imageSelectionOptions, null, lVar)) {
            launchPickImageFromGalleryIntent(Boolean.valueOf(z2));
        } else {
            finishWithAlreadyActiveError(lVar);
        }
    }

    public void chooseMediaFromGallery(MediaSelectionOptions mediaSelectionOptions, GeneralOptions generalOptions, l lVar) {
        if (setPendingOptionsAndResult(mediaSelectionOptions.getImageSelectionOptions(), null, lVar)) {
            launchPickMediaFromGalleryIntent(generalOptions);
        } else {
            finishWithAlreadyActiveError(lVar);
        }
    }

    public void chooseMultiImageFromGallery(ImageSelectionOptions imageSelectionOptions, boolean z2, int i5, l lVar) {
        if (setPendingOptionsAndResult(imageSelectionOptions, null, lVar)) {
            launchMultiPickImageFromGalleryIntent(Boolean.valueOf(z2), i5);
        } else {
            finishWithAlreadyActiveError(lVar);
        }
    }

    public void chooseMultiVideoFromGallery(VideoSelectionOptions videoSelectionOptions, boolean z2, int i5, l lVar) {
        if (setPendingOptionsAndResult(null, videoSelectionOptions, lVar)) {
            launchMultiPickVideoFromGalleryIntent(Boolean.valueOf(z2), i5);
        } else {
            finishWithAlreadyActiveError(lVar);
        }
    }

    public void chooseVideoFromGallery(VideoSelectionOptions videoSelectionOptions, boolean z2, l lVar) {
        if (setPendingOptionsAndResult(null, videoSelectionOptions, lVar)) {
            launchPickVideoFromGalleryIntent(Boolean.valueOf(z2));
        } else {
            finishWithAlreadyActiveError(lVar);
        }
    }

    public void handleImageResult(String str, boolean z2) {
        ImageSelectionOptions imageSelectionOptions;
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState = this.pendingCallState;
                imageSelectionOptions = pendingCallState != null ? pendingCallState.imageOptions : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (imageSelectionOptions == null) {
            finishWithSuccess(str);
            return;
        }
        String resizedImagePath = getResizedImagePath(str, imageSelectionOptions);
        if (resizedImagePath != null && !resizedImagePath.equals(str) && z2) {
            new File(str).delete();
        }
        finishWithSuccess(resizedImagePath);
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i5, final int i6, final Intent intent) {
        Runnable runnable;
        if (i5 == REQUEST_CODE_CHOOSE_IMAGE_FROM_GALLERY) {
            final int i7 = 0;
            runnable = new Runnable(this) { // from class: io.flutter.plugins.imagepicker.c

                /* renamed from: T, reason: collision with root package name */
                public final /* synthetic */ ImagePickerDelegate f10162T;

                {
                    this.f10162T = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i7) {
                        case 0:
                            this.f10162T.lambda$onActivityResult$0(i6, intent);
                            break;
                        case 1:
                            this.f10162T.lambda$onActivityResult$1(i6, intent);
                            break;
                        case 2:
                            this.f10162T.lambda$onActivityResult$2(i6, intent);
                            break;
                        case 3:
                            this.f10162T.lambda$onActivityResult$4(i6, intent);
                            break;
                        default:
                            this.f10162T.lambda$onActivityResult$5(i6, intent);
                            break;
                    }
                }
            };
        } else if (i5 == REQUEST_CODE_TAKE_IMAGE_WITH_CAMERA) {
            final int i8 = 0;
            runnable = new Runnable(this) { // from class: io.flutter.plugins.imagepicker.d

                /* renamed from: T, reason: collision with root package name */
                public final /* synthetic */ ImagePickerDelegate f10166T;

                {
                    this.f10166T = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i8) {
                        case 0:
                            this.f10166T.lambda$onActivityResult$3(i6);
                            break;
                        default:
                            this.f10166T.lambda$onActivityResult$6(i6);
                            break;
                    }
                }
            };
        } else if (i5 == REQUEST_CODE_CHOOSE_VIDEO_FROM_GALLERY) {
            final int i9 = 4;
            runnable = new Runnable(this) { // from class: io.flutter.plugins.imagepicker.c

                /* renamed from: T, reason: collision with root package name */
                public final /* synthetic */ ImagePickerDelegate f10162T;

                {
                    this.f10162T = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i9) {
                        case 0:
                            this.f10162T.lambda$onActivityResult$0(i6, intent);
                            break;
                        case 1:
                            this.f10162T.lambda$onActivityResult$1(i6, intent);
                            break;
                        case 2:
                            this.f10162T.lambda$onActivityResult$2(i6, intent);
                            break;
                        case 3:
                            this.f10162T.lambda$onActivityResult$4(i6, intent);
                            break;
                        default:
                            this.f10162T.lambda$onActivityResult$5(i6, intent);
                            break;
                    }
                }
            };
        } else if (i5 != REQUEST_CODE_TAKE_VIDEO_WITH_CAMERA) {
            switch (i5) {
                case REQUEST_CODE_CHOOSE_MULTI_IMAGE_FROM_GALLERY /* 2346 */:
                    final int i10 = 1;
                    runnable = new Runnable(this) { // from class: io.flutter.plugins.imagepicker.c

                        /* renamed from: T, reason: collision with root package name */
                        public final /* synthetic */ ImagePickerDelegate f10162T;

                        {
                            this.f10162T = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i10) {
                                case 0:
                                    this.f10162T.lambda$onActivityResult$0(i6, intent);
                                    break;
                                case 1:
                                    this.f10162T.lambda$onActivityResult$1(i6, intent);
                                    break;
                                case 2:
                                    this.f10162T.lambda$onActivityResult$2(i6, intent);
                                    break;
                                case 3:
                                    this.f10162T.lambda$onActivityResult$4(i6, intent);
                                    break;
                                default:
                                    this.f10162T.lambda$onActivityResult$5(i6, intent);
                                    break;
                            }
                        }
                    };
                    break;
                case REQUEST_CODE_CHOOSE_MEDIA_FROM_GALLERY /* 2347 */:
                    final int i11 = 3;
                    runnable = new Runnable(this) { // from class: io.flutter.plugins.imagepicker.c

                        /* renamed from: T, reason: collision with root package name */
                        public final /* synthetic */ ImagePickerDelegate f10162T;

                        {
                            this.f10162T = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i11) {
                                case 0:
                                    this.f10162T.lambda$onActivityResult$0(i6, intent);
                                    break;
                                case 1:
                                    this.f10162T.lambda$onActivityResult$1(i6, intent);
                                    break;
                                case 2:
                                    this.f10162T.lambda$onActivityResult$2(i6, intent);
                                    break;
                                case 3:
                                    this.f10162T.lambda$onActivityResult$4(i6, intent);
                                    break;
                                default:
                                    this.f10162T.lambda$onActivityResult$5(i6, intent);
                                    break;
                            }
                        }
                    };
                    break;
                case REQUEST_CODE_CHOOSE_MULTI_VIDEO_FROM_GALLERY /* 2348 */:
                    final int i12 = 2;
                    runnable = new Runnable(this) { // from class: io.flutter.plugins.imagepicker.c

                        /* renamed from: T, reason: collision with root package name */
                        public final /* synthetic */ ImagePickerDelegate f10162T;

                        {
                            this.f10162T = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i12) {
                                case 0:
                                    this.f10162T.lambda$onActivityResult$0(i6, intent);
                                    break;
                                case 1:
                                    this.f10162T.lambda$onActivityResult$1(i6, intent);
                                    break;
                                case 2:
                                    this.f10162T.lambda$onActivityResult$2(i6, intent);
                                    break;
                                case 3:
                                    this.f10162T.lambda$onActivityResult$4(i6, intent);
                                    break;
                                default:
                                    this.f10162T.lambda$onActivityResult$5(i6, intent);
                                    break;
                            }
                        }
                    };
                    break;
                default:
                    return false;
            }
        } else {
            final int i13 = 1;
            runnable = new Runnable(this) { // from class: io.flutter.plugins.imagepicker.d

                /* renamed from: T, reason: collision with root package name */
                public final /* synthetic */ ImagePickerDelegate f10166T;

                {
                    this.f10166T = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i13) {
                        case 0:
                            this.f10166T.lambda$onActivityResult$3(i6);
                            break;
                        default:
                            this.f10166T.lambda$onActivityResult$6(i6);
                            break;
                    }
                }
            };
        }
        this.executor.execute(runnable);
        return true;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        boolean z2 = iArr.length > 0 && iArr[0] == 0;
        if (i5 != REQUEST_CAMERA_IMAGE_PERMISSION) {
            if (i5 != REQUEST_CAMERA_VIDEO_PERMISSION) {
                return false;
            }
            if (z2) {
                launchTakeVideoWithCameraIntent();
            }
        } else if (z2) {
            launchTakeImageWithCameraIntent();
        }
        if (!z2 && (i5 == REQUEST_CAMERA_IMAGE_PERMISSION || i5 == REQUEST_CAMERA_VIDEO_PERMISSION)) {
            finishWithError("camera_access_denied", "The user did not allow camera access.");
        }
        return true;
    }

    public CacheRetrievalResult retrieveLostImage() {
        Map<String, Object> cacheMap = this.cache.getCacheMap();
        if (cacheMap.isEmpty()) {
            return null;
        }
        CacheRetrievalType cacheRetrievalType = (CacheRetrievalType) cacheMap.get(Constants.GP_IAP_TYPE);
        ArrayList arrayList = (ArrayList) cacheMap.get("pathList");
        if (cacheRetrievalType == null || arrayList == null) {
            this.cache.clear();
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Double d4 = (Double) cacheMap.get("maxWidth");
            Double d6 = (Double) cacheMap.get("maxHeight");
            Integer num = (Integer) cacheMap.get("imageQuality");
            arrayList2.add(this.imageResizer.resizeImageIfNeeded(str, d4, d6, num == null ? 100 : num.intValue()));
        }
        this.cache.clear();
        return new CacheRetrievalResult(cacheRetrievalType, (CacheRetrievalError) cacheMap.get(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR), arrayList2);
    }

    public void saveStateBeforeResult() {
        synchronized (this.pendingCallStateLock) {
            try {
                PendingCallState pendingCallState = this.pendingCallState;
                if (pendingCallState == null) {
                    return;
                }
                ImageSelectionOptions imageSelectionOptions = pendingCallState.imageOptions;
                this.cache.saveType(imageSelectionOptions != null ? ImagePickerCache.CacheType.IMAGE : ImagePickerCache.CacheType.VIDEO);
                if (imageSelectionOptions != null) {
                    this.cache.saveDimensionWithOutputOptions(imageSelectionOptions);
                }
                Uri uri = this.pendingCameraMediaUri;
                if (uri != null) {
                    this.cache.savePendingCameraMediaUriPath(uri);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setCameraDevice(CameraDevice cameraDevice) {
        this.cameraDevice = cameraDevice;
    }

    public void takeImageWithCamera(ImageSelectionOptions imageSelectionOptions, l lVar) {
        if (!setPendingOptionsAndResult(imageSelectionOptions, null, lVar)) {
            finishWithAlreadyActiveError(lVar);
        } else if (!needRequestCameraPermission() || this.permissionManager.isPermissionGranted("android.permission.CAMERA")) {
            launchTakeImageWithCameraIntent();
        } else {
            this.permissionManager.askForPermission("android.permission.CAMERA", REQUEST_CAMERA_IMAGE_PERMISSION);
        }
    }

    public void takeVideoWithCamera(VideoSelectionOptions videoSelectionOptions, l lVar) {
        if (!setPendingOptionsAndResult(null, videoSelectionOptions, lVar)) {
            finishWithAlreadyActiveError(lVar);
        } else if (!needRequestCameraPermission() || this.permissionManager.isPermissionGranted("android.permission.CAMERA")) {
            launchTakeVideoWithCameraIntent();
        } else {
            this.permissionManager.askForPermission("android.permission.CAMERA", REQUEST_CAMERA_VIDEO_PERMISSION);
        }
    }

    public ImagePickerDelegate(Activity activity, ImageResizer imageResizer, ImageSelectionOptions imageSelectionOptions, VideoSelectionOptions videoSelectionOptions, l lVar, ImagePickerCache imagePickerCache, PermissionManager permissionManager, FileUriResolver fileUriResolver, FileUtils fileUtils, ExecutorService executorService) {
        this.pendingCallStateLock = new Object();
        this.activity = activity;
        this.imageResizer = imageResizer;
        this.fileProviderName = activity.getPackageName() + ".flutter.image_provider";
        if (lVar != null) {
            this.pendingCallState = new PendingCallState(imageSelectionOptions, videoSelectionOptions, lVar);
        }
        this.permissionManager = permissionManager;
        this.fileUriResolver = fileUriResolver;
        this.fileUtils = fileUtils;
        this.cache = imagePickerCache;
        this.executor = executorService;
    }
}
