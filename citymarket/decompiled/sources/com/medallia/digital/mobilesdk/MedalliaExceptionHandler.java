package com.medallia.digital.mobilesdk;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class MedalliaExceptionHandler implements Thread.UncaughtExceptionHandler {
    protected static final String CRASHES_FOLDER = ".crashes";
    private static final String FILE_NAME = "crash.txt";
    protected static final String FILE_PATH = ".crashes/crash.txt";
    private Thread.UncaughtExceptionHandler defaultExceptionHandler;
    private String filePath;
    private boolean isRegistered;

    MedalliaExceptionHandler(Context context) {
        if (context != null) {
            this.filePath = getPath(CRASHES_FOLDER, context);
        }
    }

    private String getPath(String str, Context context) {
        if (context == null) {
            return null;
        }
        return String.format("%s/%s", getSdkDirectoryPath(context), str);
    }

    private String getSdkDirectoryPath(Context context) {
        if (context == null) {
            return null;
        }
        return String.format("%s/%s", context.getFilesDir().getPath(), "medalliaDigitalSDK");
    }

    private String getStackTrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        String obj = stringWriter.toString();
        printWriter.close();
        return obj;
    }

    private void saveCrashReport(Throwable th) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("stacktrace", getStackTrace(th));
            writeToFile(jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    private void writeToFile(String str) {
        if (TextUtils.isEmpty(FILE_NAME) || str == null || this.filePath == null) {
            return;
        }
        File file = new File(this.filePath + o2.f23978c + FILE_NAME);
        if (file.getParentFile() != null && !file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    protected boolean isRegistered() {
        return this.isRegistered;
    }

    protected void register() {
        if (this.isRegistered) {
            return;
        }
        this.isRegistered = true;
        this.defaultExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        saveCrashReport(th);
        this.defaultExceptionHandler.uncaughtException(thread, th);
    }

    protected void unregister() {
        if (this.isRegistered) {
            Thread.setDefaultUncaughtExceptionHandler(this.defaultExceptionHandler);
            this.isRegistered = false;
        }
    }

    protected void updateFilePath(Context context) {
        if (context != null) {
            this.filePath = getPath(CRASHES_FOLDER, context);
        }
    }
}
