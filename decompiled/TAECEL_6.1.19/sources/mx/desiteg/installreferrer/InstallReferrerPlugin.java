package mx.desiteg.installreferrer;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

@CapacitorPlugin(name = "InstallReferrer")
/* loaded from: classes2.dex */
public class InstallReferrerPlugin extends Plugin {
    private static final String META = "meta.";
    private static final String PLAY = "play.";
    private static final String PREFS = "mx.desiteg.installreferrer";
    private final Handler principal = new Handler(Looper.getMainLooper());
    private static final String[] PROVEEDORES_META = {"com.facebook.katana.provider.InstallReferrerProvider", "com.instagram.contentprovider.InstallReferrerProvider", "com.facebook.lite.provider.InstallReferrerProvider"};
    private static final long[] ESPERAS_MS = {0, 5000, 30000};

    /* JADX INFO: Access modifiers changed from: private */
    interface Listo {
        void con(JSObject jSObject);
    }

    @Override // com.getcapacitor.Plugin
    public void load() {
        capturar(0);
    }

    @Override // com.getcapacitor.Plugin
    protected void handleOnDestroy() {
        this.principal.removeCallbacksAndMessages(null);
    }

    @PluginMethod
    public void getReferrer(final PluginCall pluginCall) {
        JSObject guardado = guardado(PLAY);
        if (guardado != null) {
            pluginCall.resolve(guardado);
        } else {
            Objects.requireNonNull(pluginCall);
            leerPlay(new Listo() { // from class: mx.desiteg.installreferrer.InstallReferrerPlugin$$ExternalSyntheticLambda0
                @Override // mx.desiteg.installreferrer.InstallReferrerPlugin.Listo
                public final void con(JSObject jSObject) {
                    PluginCall.this.resolve(jSObject);
                }
            });
        }
    }

    @PluginMethod
    public void getMetaReferrer(PluginCall pluginCall) {
        JSObject guardado = guardado(META);
        if (guardado == null) {
            guardado = leerMeta();
        }
        if (guardado != null) {
            pluginCall.resolve(guardado);
        } else {
            resolverError(pluginCall, "sin dato");
        }
    }

    private void capturar(final int i) {
        long[] jArr = ESPERAS_MS;
        if (i >= jArr.length) {
            return;
        }
        this.principal.postDelayed(new Runnable() { // from class: mx.desiteg.installreferrer.InstallReferrerPlugin$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                InstallReferrerPlugin.this.lambda$capturar$2(i);
            }
        }, jArr[i]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$capturar$2(final int i) {
        execute(new Runnable() { // from class: mx.desiteg.installreferrer.InstallReferrerPlugin$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                InstallReferrerPlugin.this.lambda$capturar$1(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$capturar$1(final int i) {
        try {
            final boolean z = guardado(META) == null && leerMeta() == null;
            if (guardado(PLAY) == null) {
                leerPlay(new Listo() { // from class: mx.desiteg.installreferrer.InstallReferrerPlugin$$ExternalSyntheticLambda3
                    @Override // mx.desiteg.installreferrer.InstallReferrerPlugin.Listo
                    public final void con(JSObject jSObject) {
                        InstallReferrerPlugin.this.lambda$capturar$0(z, i, jSObject);
                    }
                });
            } else if (z) {
                capturar(i + 1);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$capturar$0(boolean z, int i, JSObject jSObject) {
        if (z || !jSObject.has("referrer")) {
            capturar(i + 1);
        }
    }

    private void leerPlay(final Listo listo) {
        try {
            final InstallReferrerClient build = InstallReferrerClient.newBuilder(getContext()).build();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
                build.startConnection(new InstallReferrerStateListener() { // from class: mx.desiteg.installreferrer.InstallReferrerPlugin.1
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0066 -> B:13:0x005d). Please report as a decompilation issue!!! */
                    @Override // com.android.installreferrer.api.InstallReferrerStateListener
                    public void onInstallReferrerSetupFinished(int i) {
                        JSObject error;
                        if (atomicBoolean.compareAndSet(false, true)) {
                            try {
                                try {
                                    if (i == 0) {
                                        ReferrerDetails installReferrer = build.getInstallReferrer();
                                        String installReferrer2 = installReferrer.getInstallReferrer();
                                        if (installReferrer2 != null && !installReferrer2.isEmpty()) {
                                            error = new JSObject();
                                            error.put("referrer", installReferrer2);
                                            error.put("clickTimestamp", installReferrer.getReferrerClickTimestampSeconds());
                                            error.put("installTimestamp", installReferrer.getInstallBeginTimestampSeconds());
                                            InstallReferrerPlugin.this.guardar(InstallReferrerPlugin.PLAY, error);
                                        }
                                        error = InstallReferrerPlugin.error("sin dato");
                                    } else {
                                        error = InstallReferrerPlugin.error("codigo " + i);
                                    }
                                } finally {
                                    try {
                                        build.endConnection();
                                    } catch (Exception unused) {
                                    }
                                }
                            } catch (Exception e) {
                                error = InstallReferrerPlugin.error(e.getMessage());
                            }
                            listo.con(error);
                        }
                    }

                    @Override // com.android.installreferrer.api.InstallReferrerStateListener
                    public void onInstallReferrerServiceDisconnected() {
                        if (atomicBoolean.compareAndSet(false, true)) {
                            listo.con(InstallReferrerPlugin.error("desconectado"));
                        }
                    }
                });
            } catch (Exception e) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    listo.con(error("conexion: " + e.getMessage()));
                }
            }
        } catch (Exception e2) {
            listo.con(error("cliente: " + e2.getMessage()));
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:14|15|(2:16|17)|(3:26|27|(1:29)(8:30|(10:35|(1:39)|(1:43)|44|45|46|47|49|(1:51)|52)|68|(2:70|13)|21|22|23|13))|19|(2:25|13)|21|22|23|13) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e3, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private JSObject leerMeta() {
        int i;
        int i2;
        Cursor query;
        String facebookAppId = facebookAppId();
        if (facebookAppId == null) {
            return null;
        }
        String[] strArr = {"install_referrer", "is_ct", "actual_timestamp"};
        String[] strArr2 = PROVEEDORES_META;
        int length = strArr2.length;
        while (i < length) {
            String str = strArr2[i];
            if (getContext().getPackageManager().resolveContentProvider(str, 0) != null) {
                i2 = i;
                try {
                    query = getContext().getContentResolver().query(Uri.parse("content://" + str + RemoteSettings.FORWARD_SLASH_STRING + facebookAppId), strArr, null, null, null);
                } catch (Exception unused) {
                }
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            String string = query.getString(query.getColumnIndexOrThrow("install_referrer"));
                            if (string != null && !string.isEmpty()) {
                                JSObject jSObject = new JSObject();
                                jSObject.put("referrer", string);
                                int columnIndex = query.getColumnIndex("is_ct");
                                int columnIndex2 = query.getColumnIndex("actual_timestamp");
                                if (columnIndex >= 0 && !query.isNull(columnIndex)) {
                                    jSObject.put("isCt", query.getInt(columnIndex));
                                }
                                if (columnIndex2 >= 0 && !query.isNull(columnIndex2)) {
                                    jSObject.put("actualTimestamp", query.getLong(columnIndex2));
                                }
                                jSObject.put("fuente", str);
                                try {
                                    guardar(META, jSObject);
                                    if (query != null) {
                                        query.close();
                                    }
                                    return jSObject;
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    if (query == null) {
                                        throw th2;
                                    }
                                    try {
                                        query.close();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                        throw th2;
                                    }
                                }
                            }
                            i = query == null ? i2 + 1 : 0;
                            query.close();
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                if (query == null) {
                }
                query.close();
            }
            i2 = i;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void guardar(String str, JSObject jSObject) {
        long primeraInstalacion = primeraInstalacion();
        if (primeraInstalacion <= 0) {
            return;
        }
        try {
            prefs().edit().putString(str + "datos", jSObject.toString()).putLong(str + "instalacion", primeraInstalacion).putLong(str + "guardado", System.currentTimeMillis()).commit();
        } catch (Exception unused) {
        }
    }

    private JSObject guardado(String str) {
        try {
            SharedPreferences prefs = prefs();
            String string = prefs.getString(str + "datos", null);
            if (string == null) {
                return null;
            }
            if (prefs.getLong(str + "instalacion", -1L) != primeraInstalacion()) {
                return null;
            }
            JSObject jSObject = new JSObject(string);
            if (jSObject.has("referrer")) {
                return jSObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private SharedPreferences prefs() {
        return getContext().getSharedPreferences(PREFS, 0);
    }

    private long primeraInstalacion() {
        try {
            Context context = getContext();
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
        } catch (Exception unused) {
            return -1L;
        }
    }

    private String facebookAppId() {
        String string;
        Context context = getContext();
        int identifier = context.getResources().getIdentifier("facebook_app_id", TypedValues.Custom.S_STRING, context.getPackageName());
        if (identifier == 0 || (string = context.getString(identifier)) == null || !string.matches("\\d{6,}") || string.matches("10+")) {
            return null;
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSObject error(String str) {
        JSObject jSObject = new JSObject();
        jSObject.put("error", String.valueOf(str));
        return jSObject;
    }

    private void resolverError(PluginCall pluginCall, String str) {
        pluginCall.resolve(error(str));
    }
}
