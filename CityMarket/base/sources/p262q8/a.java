package p262q8;

import J8.i;
import S8.c;
import S8.e;
import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: PushEncrypter.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static String a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strE = i.e(context);
        if (TextUtils.isEmpty(str)) {
            e.a("CBC", "decrypt 1 content is null");
            return "";
        }
        if (TextUtils.isEmpty(strE)) {
            e.a("CBC", "decrypt 1 key is null");
            return "";
        }
        byte[] bArrB = c.b(strE);
        if (bArrB.length >= 16) {
            return P8.a.a(str, bArrB);
        }
        e.a("CBC", "decrypt 1 key error: 1 key length less than 16 bytes.");
        return "";
    }

    public static String b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strE = i.e(context);
        if (TextUtils.isEmpty(str)) {
            e.a("CBC", "encrypt 1 content is null");
            return "";
        }
        if (TextUtils.isEmpty(strE)) {
            e.a("CBC", "encrypt 1 key is null");
            return "";
        }
        byte[] bArrB = c.b(strE);
        if (bArrB.length >= 16) {
            return P8.a.c(str, bArrB);
        }
        e.a("CBC", "encrypt 1 key error: 1 key length less than 16 bytes.");
        return "";
    }
}
