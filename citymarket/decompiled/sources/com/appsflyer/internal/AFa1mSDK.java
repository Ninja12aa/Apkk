package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Base64;
import com.appsflyer.AFLogger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFa1mSDK {
    final AFc1xSDK AFKeystoreWrapper;

    public AFa1mSDK() {
    }

    public AFa1mSDK(AFc1xSDK aFc1xSDK) {
        this.AFKeystoreWrapper = aFc1xSDK;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0027: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:25:0x0027 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static AFa1bSDK AFInAppEventParameterName(File file) {
        FileReader fileReader;
        Reader reader;
        Reader reader2 = null;
        try {
            try {
                fileReader = new FileReader(file);
                try {
                    char[] cArr = new char[(int) file.length()];
                    fileReader.read(cArr);
                    AFa1bSDK aFa1bSDK = new AFa1bSDK(cArr);
                    aFa1bSDK.AFKeystoreWrapper = file.getName();
                    try {
                        fileReader.close();
                    } catch (IOException e10) {
                        AFLogger.afErrorLogForExcManagerOnly("could not close load reader", e10);
                    }
                    return aFa1bSDK;
                } catch (Exception e11) {
                    e = e11;
                    AFLogger.afErrorLogForExcManagerOnly("error while loading request from cache", e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (IOException e12) {
                            AFLogger.afErrorLogForExcManagerOnly("could not close load reader", e12);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                reader2 = reader;
                if (reader2 != null) {
                    try {
                        reader2.close();
                    } catch (IOException e13) {
                        AFLogger.afErrorLogForExcManagerOnly("could not close load reader", e13);
                    }
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (reader2 != null) {
            }
            throw th;
        }
    }

    private static List<Object> AFInAppEventType(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            Object obj = jSONArray.get(i10);
            if (obj instanceof JSONArray) {
                obj = AFInAppEventType((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = AFKeystoreWrapper((JSONObject) obj);
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static JSONObject valueOf(Map<String, ?> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), AFInAppEventParameterName(entry.getValue()));
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String AFKeystoreWrapper(AFa1bSDK aFa1bSDK) {
        OutputStreamWriter outputStreamWriter;
        OutputStreamWriter outputStreamWriter2 = null;
        try {
            File file = new File(this.AFKeystoreWrapper.valueOf.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
                return null;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length > 40) {
                AFLogger.afInfoLog("CACHE: reached cache limit, not caching request");
                return null;
            }
            StringBuilder sb2 = new StringBuilder("CACHE: caching request with URL: ");
            sb2.append(aFa1bSDK.values);
            AFLogger.afInfoLog(sb2.toString());
            String l10 = Long.toString(System.currentTimeMillis());
            File file2 = new File(new File(this.AFKeystoreWrapper.valueOf.getFilesDir(), "AFRequestCache"), l10);
            file2.createNewFile();
            outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file2.getPath(), true));
            try {
                try {
                    outputStreamWriter.write("version=");
                    outputStreamWriter.write(aFa1bSDK.valueOf);
                    outputStreamWriter.write(10);
                    outputStreamWriter.write("url=");
                    outputStreamWriter.write(aFa1bSDK.values);
                    outputStreamWriter.write(10);
                    outputStreamWriter.write("data=");
                    outputStreamWriter.write(Base64.encodeToString(aFa1bSDK.valueOf(), 2));
                    outputStreamWriter.write(10);
                    AFc1fSDK aFc1fSDK = aFa1bSDK.AFInAppEventParameterName;
                    if (aFc1fSDK != null) {
                        outputStreamWriter.write("type=");
                        outputStreamWriter.write(aFc1fSDK.name());
                        outputStreamWriter.write(10);
                    }
                    outputStreamWriter.flush();
                    AFLogger.afInfoLog("CACHE: done, cacheKey: ".concat(String.valueOf(l10)));
                    try {
                        outputStreamWriter.close();
                    } catch (IOException e10) {
                        AFLogger.afErrorLogForExcManagerOnly("could not close cache writer", e10);
                    }
                    return l10;
                } catch (Exception e11) {
                    e = e11;
                    AFLogger.afErrorLog("CACHE: Could not cache request", e);
                    if (outputStreamWriter != null) {
                        try {
                            outputStreamWriter.close();
                        } catch (IOException e12) {
                            AFLogger.afErrorLogForExcManagerOnly("could not close cache writer", e12);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                outputStreamWriter2 = outputStreamWriter;
                if (outputStreamWriter2 != null) {
                    try {
                        outputStreamWriter2.close();
                    } catch (IOException e13) {
                        AFLogger.afErrorLogForExcManagerOnly("could not close cache writer", e13);
                    }
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            outputStreamWriter = null;
        } catch (Throwable th2) {
            th = th2;
            if (outputStreamWriter2 != null) {
            }
            throw th;
        }
    }

    static AFe1xSDK AFInAppEventParameterName(Context context) {
        return context instanceof Activity ? AFe1xSDK.activity : context instanceof Application ? AFe1xSDK.application : AFe1xSDK.other;
    }

    public static Map<String, Object> AFKeystoreWrapper(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONArray) {
                obj = AFInAppEventType((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = AFKeystoreWrapper((JSONObject) obj);
            }
            hashMap.put(next, obj);
        }
        return hashMap;
    }

    public final boolean valueOf(String str) {
        File file = new File(new File(this.AFKeystoreWrapper.valueOf.getFilesDir(), "AFRequestCache"), str);
        StringBuilder sb2 = new StringBuilder("CACHE: Deleting ");
        sb2.append(str);
        sb2.append(" from cache");
        AFLogger.afInfoLog(sb2.toString());
        if (!file.exists()) {
            return true;
        }
        try {
            return file.delete();
        } catch (Exception e10) {
            StringBuilder sb3 = new StringBuilder("CACHE: Could not delete ");
            sb3.append(str);
            sb3.append(" from cache");
            AFLogger.afErrorLog(sb3.toString(), e10);
            return false;
        }
    }

    private static Object AFInAppEventParameterName(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        try {
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(AFInAppEventParameterName(it.next()));
                }
                return jSONArray;
            }
            if (!obj.getClass().isArray()) {
                return obj instanceof Map ? valueOf((Map<String, ?>) obj) : ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) ? obj : obj.toString();
            }
            int length = Array.getLength(obj);
            JSONArray jSONArray2 = new JSONArray();
            for (int i10 = 0; i10 < length; i10++) {
                jSONArray2.put(AFInAppEventParameterName(Array.get(obj, i10)));
            }
            return jSONArray2;
        } catch (Exception unused) {
            return JSONObject.NULL;
        }
    }

    public final List<AFa1bSDK> AFInAppEventParameterName() {
        File[] listFiles;
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(this.AFKeystoreWrapper.valueOf.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
            }
            listFiles = file.listFiles();
        } catch (Exception e10) {
            AFLogger.afErrorLog("CACHE: Could not get cached requests", e10);
        }
        if (listFiles == null) {
            return arrayList;
        }
        for (File file2 : listFiles) {
            StringBuilder sb2 = new StringBuilder("CACHE: Found cached request");
            sb2.append(file2.getName());
            AFLogger.afInfoLog(sb2.toString());
            arrayList.add(AFInAppEventParameterName(file2));
        }
        return arrayList;
    }
}
