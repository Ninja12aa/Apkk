package zendesk.messaging.ui;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.format.Formatter;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.google.android.material.snackbar.Snackbar;
import com.zendesk.logger.Logger;
import com.zendesk.util.CollectionUtils;
import com.zendesk.util.FileUtils;
import com.zendesk.util.MimeUtils;
import java.util.List;
import zendesk.belvedere.Belvedere;
import zendesk.belvedere.MediaResult;
import zendesk.messaging.R;

/* loaded from: classes3.dex */
class UtilsAttachment {
    static final String BELVEDERE_BASE_PATH = "zendesk/messaging";
    private static final String LOG_TAG = "AttachmentUtils";

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String formatFileSize(Context context, long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            j = (((j * 1000) * 1000) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return Formatter.formatFileSize(context, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void openAttachment(View view, String str) {
        Context context = view.getContext();
        Uri parse = Uri.parse(str);
        String mimeTypeForFile = getMimeTypeForFile(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(parse, mimeTypeForFile);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
            return;
        }
        intent.setData(parse);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        } else {
            Logger.e(LOG_TAG, "Unable to open attachment. No app found that can receive the implicit intent", new Object[0]);
            Snackbar.make(view, R.string.zui_unable_open_file, -1).show();
        }
    }

    private static String getMimeTypeForFile(String str) {
        return MimeUtils.guessMimeTypeFromExtension(FileUtils.getFileExtension(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Drawable getAppIconForFile(Context context, String str, Drawable drawable) {
        PackageManager packageManager = context.getPackageManager();
        MediaResult file = Belvedere.from(context).getFile("tmp", str);
        if (file == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(file.getUri());
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        return !CollectionUtils.isEmpty(queryIntentActivities) ? getAppIcon(context, queryIntentActivities.get(0)) : drawable;
    }

    private static Drawable getAppIcon(Context context, ResolveInfo resolveInfo) {
        Drawable loadIcon = resolveInfo != null ? resolveInfo.loadIcon(context.getPackageManager()) : null;
        return loadIcon != null ? loadIcon : ContextCompat.getDrawable(context, android.R.drawable.sym_def_app_icon);
    }

    private UtilsAttachment() {
    }
}
