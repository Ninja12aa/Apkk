package w6;

import android.text.TextUtils;
import android.util.Log;
import org.apache.tika.metadata.TikaCoreProperties;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: w6.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1422b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f17335a = System.getProperty("line.separator");

    public static void a(String str) {
        b(null, 5, str);
    }

    public static void b(String str, int i9, String str2) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String fileName = stackTrace[4].getFileName();
        String methodName = stackTrace[4].getMethodName();
        int lineNumber = stackTrace[4].getLineNumber();
        if (str == null) {
            str = fileName;
        }
        StringBuilder sb = new StringBuilder();
        int i10 = 0;
        sb.append(methodName.substring(0, 1).toUpperCase());
        sb.append(methodName.substring(1));
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder("[ (");
        sb3.append(fileName);
        sb3.append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
        sb3.append(lineNumber);
        sb3.append(")#");
        sb3.append(sb2);
        sb3.append(" ] ");
        String obj = str2 == null ? "Log with null Object" : str2.toString();
        if (obj != null && i9 != 7) {
            sb3.append(obj);
        }
        String sb4 = sb3.toString();
        switch (i9) {
            case 1:
                Log.v(str, sb4);
                break;
            case 2:
                Log.d(str, sb4);
                break;
            case 3:
                Log.i(str, sb4);
                break;
            case 4:
                Log.w(str, sb4);
                break;
            case 5:
                Log.e(str, sb4);
                break;
            case 6:
                Log.wtf(str, sb4);
                break;
            case 7:
                if (TextUtils.isEmpty(obj)) {
                    Log.d(str, "Empty or Null json content");
                    break;
                } else {
                    try {
                        String jSONObject = obj.startsWith("{") ? new JSONObject(obj).toString(4) : obj.startsWith("[") ? new JSONArray(obj).toString(4) : null;
                        Log.w(str, "╔═══════════════════════════════════════════════════════════════════════════════════════");
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(sb4);
                        String str3 = f17335a;
                        sb5.append(str3);
                        sb5.append(jSONObject);
                        String[] split = sb5.toString().split(str3);
                        StringBuilder sb6 = new StringBuilder();
                        for (String str4 : split) {
                            sb6.append("║ ");
                            sb6.append(str4);
                            sb6.append(str3);
                        }
                        if (sb6.toString().length() > 3200) {
                            Log.w(str, "jsonContent.length = " + sb6.toString().length());
                            int length = sb6.toString().length() / 3200;
                            while (i10 <= length) {
                                int i11 = i10 + 1;
                                int i12 = i11 * 3200;
                                if (i12 >= sb6.toString().length()) {
                                    Log.w(str, sb6.toString().substring(i10 * 3200));
                                } else {
                                    Log.w(str, sb6.toString().substring(i10 * 3200, i12));
                                }
                                i10 = i11;
                            }
                        } else {
                            Log.w(str, sb6.toString());
                        }
                        Log.w(str, "╚═══════════════════════════════════════════════════════════════════════════════════════");
                        break;
                    } catch (JSONException e9) {
                        b(str, 5, e9.getCause().getMessage() + "\n" + obj);
                        return;
                    }
                }
        }
    }
}
