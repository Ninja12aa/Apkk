package zendesk.belvedere;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import androidx.core.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class MediaSource {
    private final Context context;
    private final IntentRegistry intentRegistry;
    private final Storage storage;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaSource(Context context, Storage storage, IntentRegistry intentRegistry) {
        this.context = context;
        this.storage = storage;
        this.intentRegistry = intentRegistry;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaIntent getGalleryIntent(int i, String str, boolean z, List<String> list) {
        if (hasDocumentApp(this.context)) {
            return new MediaIntent(i, getDocumentAndroidIntent(str, z, list), null, true, 1);
        }
        return MediaIntent.notAvailable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pair<MediaIntent, MediaResult> getCameraIntent(int i) {
        if (canPickImageFromCamera(this.context)) {
            return pickImageFromCameraInternal(this.context, i);
        }
        return new Pair<>(MediaIntent.notAvailable(), null);
    }

    private boolean canPickImageFromCamera(Context context) {
        return hasCamera(context);
    }

    private boolean hasCamera(Context context) {
        Intent intent = new Intent();
        intent.setAction("android.media.action.IMAGE_CAPTURE");
        PackageManager packageManager = context.getPackageManager();
        boolean z = packageManager.hasSystemFeature("android.hardware.camera") || packageManager.hasSystemFeature("android.hardware.camera.front");
        boolean isIntentResolvable = isIntentResolvable(intent, context);
        L.d("Belvedere", String.format(Locale.US, "Camera present: %b, Camera App present: %b", Boolean.valueOf(z), Boolean.valueOf(isIntentResolvable)));
        return z && isIntentResolvable;
    }

    private boolean hasDocumentApp(Context context) {
        return isIntentResolvable(getDocumentAndroidIntent("*/*", false, new ArrayList()), context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getFilesFromActivityOnResult(Context context, int i, int i2, Intent intent, Callback<List<MediaResult>> callback, boolean z) {
        ArrayList arrayList = new ArrayList();
        MediaResult forRequestCode = this.intentRegistry.getForRequestCode(i);
        if (forRequestCode != null) {
            if (forRequestCode.getFile() == null || forRequestCode.getUri() == null) {
                Locale locale = Locale.US;
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(i2 == -1);
                L.d("Belvedere", String.format(locale, "Parsing activity result - Gallery - Ok: %s", objArr));
                if (i2 == -1) {
                    List<Uri> extractUrisFromIntent = extractUrisFromIntent(intent);
                    L.d("Belvedere", String.format(Locale.US, "Number of items received from gallery: %s", Integer.valueOf(extractUrisFromIntent.size())));
                    if (z) {
                        L.d("Belvedere", "Resolving items");
                        ResolveUriTask.start(context, this.storage, callback, extractUrisFromIntent);
                        return;
                    } else {
                        L.d("Belvedere", "Resolving items turned off");
                        Iterator<Uri> it = extractUrisFromIntent.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Storage.getMediaResultForUri(context, it.next()));
                        }
                    }
                }
            } else {
                Locale locale2 = Locale.US;
                Object[] objArr2 = new Object[1];
                objArr2[0] = Boolean.valueOf(i2 == -1);
                L.d("Belvedere", String.format(locale2, "Parsing activity result - Camera - Ok: %s", objArr2));
                this.storage.revokePermissionsFromUri(context, forRequestCode.getUri(), 3);
                if (i2 == -1) {
                    MediaResult mediaResultForUri = Storage.getMediaResultForUri(context, forRequestCode.getUri());
                    arrayList.add(new MediaResult(forRequestCode.getFile(), forRequestCode.getUri(), forRequestCode.getOriginalUri(), forRequestCode.getName(), mediaResultForUri.getMimeType(), mediaResultForUri.getSize(), mediaResultForUri.getWidth(), mediaResultForUri.getHeight()));
                    L.d("Belvedere", String.format(Locale.US, "Image from camera: %s", forRequestCode.getFile()));
                }
                this.intentRegistry.freeSlot(i);
            }
        }
        if (callback != null) {
            callback.internalSuccess(arrayList);
        }
    }

    private boolean isIntentResolvable(Intent intent, Context context) {
        return (intent == null || intent.resolveActivity(context.getPackageManager()) == null) ? false : true;
    }

    private List<Uri> extractUrisFromIntent(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 16 && intent.getClipData() != null) {
            ClipData clipData = intent.getClipData();
            int itemCount = clipData.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                ClipData.Item itemAt = clipData.getItemAt(i);
                if (itemAt.getUri() != null) {
                    arrayList.add(itemAt.getUri());
                }
            }
        } else if (intent.getData() != null) {
            arrayList.add(intent.getData());
        }
        return arrayList;
    }

    private Pair<MediaIntent, MediaResult> pickImageFromCameraInternal(Context context, int i) {
        File fileForCamera = this.storage.getFileForCamera(context);
        if (fileForCamera == null) {
            L.w("Belvedere", "Camera Intent: Image path is null. There's something wrong with the storage.");
            return null;
        }
        Uri fileProviderUri = this.storage.getFileProviderUri(context, fileForCamera);
        if (fileProviderUri == null) {
            L.w("Belvedere", "Camera Intent: Uri to file is null. There's something wrong with the storage or FileProvider configuration.");
            return null;
        }
        L.d("Belvedere", String.format(Locale.US, "Camera Intent: Request Id: %s - File: %s - Uri: %s", Integer.valueOf(i), fileForCamera, fileProviderUri));
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", fileProviderUri);
        this.storage.grantPermissionsForUri(context, intent, fileProviderUri, 3);
        boolean z = PermissionUtil.hasPermissionInManifest(context, "android.permission.CAMERA") && !PermissionUtil.isPermissionGranted(context, "android.permission.CAMERA");
        MediaResult mediaResultForUri = Storage.getMediaResultForUri(context, fileProviderUri);
        return new Pair<>(new MediaIntent(i, intent, z ? "android.permission.CAMERA" : null, true, 2), new MediaResult(fileForCamera, fileProviderUri, fileProviderUri, fileForCamera.getName(), mediaResultForUri.getMimeType(), mediaResultForUri.getSize(), mediaResultForUri.getWidth(), mediaResultForUri.getHeight()));
    }

    private Intent getDocumentAndroidIntent(String str, boolean z, List<String> list) {
        Intent intent;
        if (Build.VERSION.SDK_INT >= 19) {
            L.d("Belvedere", "Gallery Intent, using 'ACTION_OPEN_DOCUMENT'");
            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        } else {
            L.d("Belvedere", "Gallery Intent, using 'ACTION_GET_CONTENT'");
            intent = new Intent("android.intent.action.GET_CONTENT");
        }
        intent.setType(str);
        intent.addCategory("android.intent.category.OPENABLE");
        if (Build.VERSION.SDK_INT >= 18) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z);
        }
        if (list != null && !list.isEmpty()) {
            intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) list.toArray(new String[0]));
        }
        return intent;
    }
}
