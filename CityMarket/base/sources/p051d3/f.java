package p051d3;

import F2.c;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.webkit.URLUtil;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p083f3.d;
import p098g3.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0016\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/emarsys/core/util/ImageUtils;", "", "<init>", "()V", "RETRY_COUNT", "", "loadOptimizedBitmap", "Landroid/graphics/Bitmap;", "fileDownloader", "Lcom/emarsys/core/util/FileDownloader;", "imageUrl", "", "deviceInfo", "Lcom/emarsys/core/device/DeviceInfo;", "isImageUrlValid", "", "downloadImage", "isRemoteUrl", "loadBitmap", "imageFileUrl", "width", "calculateInSampleSize", "options", "Landroid/graphics/BitmapFactory$Options;", "reqWidth", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f26444a = new f();

    private f() {
    }

    @Nullable
    public static Bitmap a(@NotNull e fileDownloader, @Nullable String str, @NotNull c deviceInfo) {
        boolean zExists;
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        int i10 = 1;
        if (str == null) {
            zExists = false;
        } else {
            zExists = !URLUtil.isHttpsUrl(str) ? new File(str).exists() : true;
        }
        Bitmap bitmapDecodeFile = null;
        if (zExists) {
            String path = (!URLUtil.isHttpsUrl(str) || str == null) ? str : fileDownloader.a(3, str);
            if (path != null) {
                int i11 = deviceInfo.f1984n.widthPixels;
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(path, options);
                    Intrinsics.checkNotNullParameter(options, "options");
                    while (i11 <= options.outWidth / i10) {
                        i10 *= 2;
                    }
                    options.inSampleSize = i10;
                    options.inJustDecodeBounds = false;
                    bitmapDecodeFile = BitmapFactory.decodeFile(path, options);
                } catch (Exception e10) {
                    d.a aVar = d.f27256h;
                    b bVar = new b(e10, null, 2, null);
                    aVar.getClass();
                    d.a.b(bVar);
                }
                if (URLUtil.isHttpsUrl(str)) {
                    fileDownloader.getClass();
                    Intrinsics.checkNotNullParameter(path, "path");
                    File file = new File(path);
                    if (!file.exists()) {
                        throw new IllegalArgumentException(android.support.v4.media.session.c.k("File ", path, " does not exists.").toString());
                    }
                    file.delete();
                }
            }
        }
        return bitmapDecodeFile;
    }
}
