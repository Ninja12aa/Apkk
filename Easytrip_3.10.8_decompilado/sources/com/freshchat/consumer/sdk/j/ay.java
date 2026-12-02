package com.freshchat.consumer.sdk.j;

import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import androidx.appcompat.app.AlertDialog;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.beans.Message;
import java.util.List;

/* loaded from: classes3.dex */
public class ay {
    public static final String TAG = "com.freshchat.consumer.sdk.j.ay";

    private static void a(Context context, boolean z) {
        com.freshchat.consumer.sdk.b.e.i(context).putBoolean("XIAOMI_AUTOSTART_USER_NOTIFIED", z);
    }

    private static boolean b(Context context, List<Message> list) {
        boolean z = com.freshchat.consumer.sdk.b.e.i(context).getBoolean("XIAOMI_AUTOSTART_USER_NOTIFIED");
        boolean z2 = !z;
        if (!z) {
            z2 = bf(context);
        }
        if (!z2 || list == null || list.size() > 5) {
            return z2;
        }
        for (int i = 0; i < list.size() && i < 5; i++) {
            if (list.get(i).isUserMessage()) {
                return false;
            }
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void be(Context context) {
        try {
            context.startActivity(fd());
        } catch (Exception e) {
            ai.e(TAG, "Failed to launch AutoStart Screen - " + e.getMessage());
        }
    }

    private static boolean bf(Context context) {
        List<ResolveInfo> list;
        try {
            list = context.getPackageManager().queryIntentActivities(fd(), 65536);
        } catch (Exception e) {
            ai.e(TAG, "Failed to launch AutoStart Screen - " + e.getMessage());
            list = null;
        }
        return k.a(list);
    }

    public static void c(final Context context, List<Message> list) {
        if (context.getResources().getBoolean(R.bool.freshchat_xiaomi_autostart_prompt_enabled) && p.ew() && b(context, list)) {
            String string = context.getString(R.string.freshchat_xiaomi_auto_start_prompt_message);
            if (as.a(string)) {
                AlertDialog.Builder m = com.freshchat.consumer.sdk.b.i.m(context);
                m.setMessage(string);
                m.setPositiveButton(R.string.freshchat_xiaomi_auto_start_prompt_positive, new DialogInterface.OnClickListener() { // from class: com.freshchat.consumer.sdk.j.ay.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        ay.be(context);
                        dialogInterface.dismiss();
                    }
                });
                m.setNegativeButton(R.string.freshchat_xiaomi_auto_start_prompt_negative, (DialogInterface.OnClickListener) null);
                m.create().show();
            }
            a(context, true);
        }
    }

    private static Intent fd() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity"));
        return intent;
    }
}
