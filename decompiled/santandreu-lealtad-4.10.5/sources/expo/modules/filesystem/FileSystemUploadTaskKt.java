package expo.modules.filesystem;

import expo.modules.filesystem.unifiedfile.UnifiedFileInterface;
import java.net.URLConnection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* compiled from: FileSystemUploadTask.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0016\u0010\u0006\u001a\u00020\u0001*\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¨\u0006\t"}, d2 = {"createMultipartRequestBody", "Lokhttp3/RequestBody;", "file", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "options", "Lexpo/modules/filesystem/UploadTaskOptions;", "asRequestBody", "contentType", "", "expo-file-system_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FileSystemUploadTaskKt {
    public static final RequestBody createMultipartRequestBody(UnifiedFileInterface file, UploadTaskOptions options) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(options, "options");
        MultipartBody.Builder type = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM);
        Map<String, String> parameters = options.getParameters();
        if (parameters != null) {
            for (Map.Entry<String, String> entry : parameters.entrySet()) {
                type.addFormDataPart(entry.getKey(), entry.getValue());
            }
        }
        String fileName = file.getFileName();
        if (fileName == null) {
            fileName = "upload";
        }
        String mimeType = options.getMimeType();
        if (mimeType == null && (mimeType = file.getType()) == null && (mimeType = URLConnection.guessContentTypeFromName(fileName)) == null) {
            mimeType = "application/octet-stream";
        }
        String fieldName = options.getFieldName();
        if (fieldName == null) {
            fieldName = fileName;
        }
        type.addFormDataPart(fieldName, fileName, asRequestBody(file, mimeType));
        return type.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RequestBody asRequestBody(UnifiedFileInterface unifiedFileInterface, String str) {
        return new FileSystemUploadTaskKt$asRequestBody$1(unifiedFileInterface, str);
    }
}
