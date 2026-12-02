package com.huawei.wisesecurity.ucs_credential;

import android.content.Context;
import android.os.Build;
import com.huawei.wisesecurity.ucs.common.exception.UcsErrorCode;
import com.huawei.wisesecurity.ucs.common.exception.UcsException;
import com.huawei.wisesecurity.ucs.common.log.LogUcs;
import com.huawei.wisesecurity.ucs.common.utils.SpUtil;
import com.huawei.wisesecurity.ucs.credential.outer.NetworkCapability;
import com.huawei.wisesecurity.ucs.credential.outer.NetworkRequest;
import com.huawei.wisesecurity.ucs.credential.outer.NetworkResponse;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class x {
    public NetworkCapability a;
    public Context b;
    public p c;

    public x(Context context, p pVar, NetworkCapability networkCapability) {
        this.b = context;
        this.a = networkCapability;
        this.c = pVar;
    }

    public final void a(NetworkResponse networkResponse, g0 g0Var) throws UcsException {
        StringBuilder sb;
        Context createDeviceProtectedStorageContext;
        if (networkResponse.isSuccessful()) {
            w.a(this.b, networkResponse.getBody());
            Context context = this.b;
            Map<String, List<String>> headers = networkResponse.getHeaders();
            LogUcs.d("LocalCDNFile", "Update local meta data : ucscomponent", new Object[0]);
            if (headers.containsKey("etag")) {
                LogUcs.d("LocalCDNFile", "Update local meta data -etag: ucscomponent", new Object[0]);
                SpUtil.putString("ETag_ucscomponent", headers.get("etag").get(0), context);
            }
            if (headers.containsKey("last-modified")) {
                LogUcs.d("LocalCDNFile", "Update local meta data -last-modified: ucscomponent", new Object[0]);
                SpUtil.putString("Last-Modified_ucscomponent", headers.get("last-modified").get(0), context);
            }
            SpUtil.putLong(g0Var.a(), System.currentTimeMillis(), this.b);
            Context context2 = this.b;
            if (Build.VERSION.SDK_INT >= 24) {
                sb = new StringBuilder();
                createDeviceProtectedStorageContext = context2.createDeviceProtectedStorageContext();
                sb.append(createDeviceProtectedStorageContext.getFilesDir());
                sb.append("/ucscomponent.jws");
            } else {
                sb = new StringBuilder();
                sb.append(context2.getApplicationContext().getFilesDir());
                sb.append("ucscomponent.jws");
            }
            String sb2 = sb.toString();
            SpUtil.putString("ucscomponent.jws", sb2, this.b);
            String body = networkResponse.getBody();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(sb2));
                try {
                    fileOutputStream.write(body.getBytes(StandardCharsets.UTF_8));
                    fileOutputStream.close();
                    return;
                } finally {
                }
            } catch (IOException e) {
                StringBuilder a = f.a("Write file data failed : ");
                a.append(e.getMessage());
                LogUcs.e("KeyComponentLocalHandler", a.toString(), new Object[0]);
                StringBuilder a2 = f.a("Write file data failed : ");
                a2.append(e.getMessage());
                throw new UcsException(UcsErrorCode.SAVE_KEY_COMPONENT_ERROR, a2.toString());
            }
        }
        if (networkResponse.getCode() != 304) {
            LogUcs.i("KeyComponentManger", "file data update failed And statusCode = {0}", Integer.valueOf(networkResponse.getCode()));
            return;
        }
        LogUcs.i("KeyComponentManger", "file data has not modified!", new Object[0]);
        SpUtil.putLong(g0Var.a(), System.currentTimeMillis(), this.b);
        w.a(this.b, g0Var);
    }

    public synchronized void a(boolean z, g0 g0Var) throws UcsException {
        LogUcs.i("KeyComponentManger", "start download C1 file from Service", new Object[0]);
        try {
            Map hashMap = new HashMap();
            if (!z) {
                hashMap = g0Var.a(this.b);
            }
            String a = this.c.a("ucscomponent", "ucscomponent.jws");
            LogUcs.i("KeyComponentManger", "updateFileFromCDN domain is {0}", a);
            a(this.a.get(new NetworkRequest(a, hashMap)), g0Var);
            LogUcs.i("KeyComponentManger", "updateFileFromCDN OK", new Object[0]);
        } catch (IOException e) {
            StringBuilder a2 = f.a("Update file data get IOException，exception: ");
            a2.append(e.getMessage());
            String sb = a2.toString();
            throw h.a("KeyComponentManger", sb, new Object[0], UcsErrorCode.DOWNLOAD_KEY_COMPONENT_ERROR, sb);
        }
    }
}
