package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.mlkit.common.model.RemoteModel;
import java.util.UUID;
import p261q7.a;
import p261q7.b;
import p261q7.d;
import p261q7.i;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public class SharedPrefManager {

    @NonNull
    public static final a<?> COMPONENT;

    @NonNull
    public static final String PREF_FILE = "com.google.mlkit.internal";

    @NonNull
    protected final Context zza;

    static {
        a.b bVarA = a.a(SharedPrefManager.class);
        bVarA.a(i.e(MlKitContext.class));
        bVarA.a(i.e(Context.class));
        bVarA.f35217f = new d() { // from class: com.google.mlkit.common.sdkinternal.zzs
            @Override // p261q7.d
            public final Object create(b bVar) {
                return new SharedPrefManager((Context) bVar.get(Context.class));
            }
        };
        COMPONENT = bVarA.b();
    }

    public SharedPrefManager(@NonNull Context context) {
        this.zza = context;
    }

    @NonNull
    public static SharedPrefManager getInstance(@NonNull MlKitContext mlKitContext) {
        return (SharedPrefManager) mlKitContext.get(SharedPrefManager.class);
    }

    public synchronized void clearDownloadingModelInfo(@NonNull RemoteModel remoteModel) {
        String downloadingModelHash = getDownloadingModelHash(remoteModel);
        zza().edit().remove("downloading_model_id_" + remoteModel.getUniqueModelNameForPersist()).remove("downloading_model_hash_" + remoteModel.getUniqueModelNameForPersist()).remove("downloading_model_type_" + downloadingModelHash).remove("downloading_begin_time_" + remoteModel.getUniqueModelNameForPersist()).remove("model_first_use_time_" + remoteModel.getUniqueModelNameForPersist()).apply();
    }

    public synchronized void clearIncompatibleModelInfo(@NonNull RemoteModel remoteModel) {
        zza().edit().remove("bad_hash_" + remoteModel.getUniqueModelNameForPersist()).remove("app_version").apply();
    }

    public synchronized void clearLatestModelHash(@NonNull RemoteModel remoteModel) {
        zza().edit().remove("current_model_hash_" + remoteModel.getUniqueModelNameForPersist()).commit();
    }

    public synchronized String getDownloadingModelHash(@NonNull RemoteModel remoteModel) {
        return zza().getString("downloading_model_hash_" + remoteModel.getUniqueModelNameForPersist(), null);
    }

    public synchronized Long getDownloadingModelId(@NonNull RemoteModel remoteModel) {
        long j10 = zza().getLong("downloading_model_id_" + remoteModel.getUniqueModelNameForPersist(), -1L);
        if (j10 < 0) {
            return null;
        }
        return Long.valueOf(j10);
    }

    public synchronized String getIncompatibleModelHash(@NonNull RemoteModel remoteModel) {
        return zza().getString("bad_hash_" + remoteModel.getUniqueModelNameForPersist(), null);
    }

    public synchronized String getLatestModelHash(@NonNull RemoteModel remoteModel) {
        return zza().getString("current_model_hash_" + remoteModel.getUniqueModelNameForPersist(), null);
    }

    @NonNull
    public synchronized String getMlSdkInstanceId() {
        String string = zza().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        zza().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }

    public synchronized long getModelDownloadBeginTimeMs(@NonNull RemoteModel remoteModel) {
        return zza().getLong("downloading_begin_time_" + remoteModel.getUniqueModelNameForPersist(), 0L);
    }

    public synchronized long getModelFirstUseTimeMs(@NonNull RemoteModel remoteModel) {
        return zza().getLong("model_first_use_time_" + remoteModel.getUniqueModelNameForPersist(), 0L);
    }

    public synchronized String getPreviousAppVersion() {
        return zza().getString("app_version", null);
    }

    public synchronized void setDownloadingModelInfo(long j10, @NonNull ModelInfo modelInfo) {
        String modelNameForPersist = modelInfo.getModelNameForPersist();
        String modelHash = modelInfo.getModelHash();
        zza().edit().putString("downloading_model_hash_" + modelNameForPersist, modelHash).putLong("downloading_model_id_" + modelNameForPersist, j10).putLong("downloading_begin_time_" + modelNameForPersist, SystemClock.elapsedRealtime()).apply();
    }

    public synchronized void setIncompatibleModelInfo(@NonNull RemoteModel remoteModel, @NonNull String str, @NonNull String str2) {
        zza().edit().putString("bad_hash_" + remoteModel.getUniqueModelNameForPersist(), str).putString("app_version", str2).apply();
    }

    public synchronized void setLatestModelHash(@NonNull RemoteModel remoteModel, @NonNull String str) {
        zza().edit().putString("current_model_hash_" + remoteModel.getUniqueModelNameForPersist(), str).apply();
    }

    public synchronized void setModelFirstUseTimeMs(@NonNull RemoteModel remoteModel, long j10) {
        zza().edit().putLong("model_first_use_time_" + remoteModel.getUniqueModelNameForPersist(), j10).apply();
    }

    @NonNull
    public final SharedPreferences zza() {
        return this.zza.getSharedPreferences(PREF_FILE, 0);
    }

    public final synchronized String zzb(@NonNull String str, long j10) {
        SharedPreferences sharedPreferencesZza;
        sharedPreferencesZza = zza();
        C3247p.h(str);
        return sharedPreferencesZza.getString(String.format("cached_local_model_hash_%1s_%2s", str, Long.valueOf(j10)), null);
    }

    public final synchronized void zzc(@NonNull String str, long j10, @NonNull String str2) {
        SharedPreferences.Editor editorEdit = zza().edit();
        C3247p.h(str);
        editorEdit.putString(String.format("cached_local_model_hash_%1s_%2s", str, Long.valueOf(j10)), str2).apply();
    }
}
