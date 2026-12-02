package zendesk.belvedere;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
class ImageStreamService {
    private final Context context;
    private final ImageStreamCursorProvider imageStreamCursorProvider;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageStreamService(Context context) {
        this.context = context.getApplicationContext();
        this.imageStreamCursorProvider = new ImageStreamCursorProvider(context, Build.VERSION.SDK_INT);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<MediaResult> queryRecentImages(int i) {
        int lastIndexOf;
        ArrayList arrayList = new ArrayList();
        Cursor cursor = this.imageStreamCursorProvider.getCursor(i);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    Uri contentUri = MediaStore.Files.getContentUri("external", cursor.getLong(cursor.getColumnIndex("_id")));
                    long j = cursor.getLong(cursor.getColumnIndex("_size"));
                    long j2 = cursor.getLong(cursor.getColumnIndex("width"));
                    long j3 = cursor.getLong(cursor.getColumnIndex("height"));
                    String string = cursor.getString(cursor.getColumnIndex("_display_name"));
                    String str = "image/jpeg";
                    if (!TextUtils.isEmpty(string) && (lastIndexOf = string.lastIndexOf(".")) != -1) {
                        str = MimeTypeMap.getSingleton().getMimeTypeFromExtension(string.substring(lastIndexOf + 1));
                    }
                    arrayList.add(new MediaResult(null, contentUri, contentUri, string, str, j, j2, j3));
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isAppAvailable(String str) {
        return Utils.isAppAvailable(str, this.context);
    }
}
