package com.emarsys.core.storage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.datastore.preferences.protobuf.C1443e;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.emarsys.core.storage.h, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SharedPreferencesV3Provider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u000f\u001a\u00020\u0007R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/emarsys/core/storage/SharedPreferencesV3Provider;", "", "context", "Landroid/content/Context;", "fileName", "", "oldSharedPreferences", "Landroid/content/SharedPreferences;", "crypto", "Lcom/emarsys/core/crypto/SharedPreferenceCrypto;", "migration", "Lcom/emarsys/core/storage/EncryptedSharedPreferencesToSharedPreferencesMigration;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/SharedPreferences;Lcom/emarsys/core/crypto/SharedPreferenceCrypto;Lcom/emarsys/core/storage/EncryptedSharedPreferencesToSharedPreferencesMigration;)V", "sharedPreferences", "provide", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SharedPreferencesV3Provider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final EmarsysEncryptedSharedPreferencesV3 f16991a;

    public SharedPreferencesV3Provider(@NotNull Context context, @NotNull String fileName, @NotNull SharedPreferences oldSharedPreferences, @NotNull p399z2.c crypto, @NotNull EncryptedSharedPreferencesToSharedPreferencesMigration migration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(oldSharedPreferences, "oldSharedPreferences");
        Intrinsics.checkNotNullParameter(crypto, "crypto");
        Intrinsics.checkNotNullParameter(migration, "migration");
        EmarsysEncryptedSharedPreferencesV3 newSharedPreferences = new EmarsysEncryptedSharedPreferencesV3(context, fileName, crypto);
        EmarsysEncryptedSharedPreferencesV3.a aVar = newSharedPreferences.f16987c;
        this.f16991a = newSharedPreferences;
        migration.getClass();
        Intrinsics.checkNotNullParameter(oldSharedPreferences, "oldSharedPreferences");
        Intrinsics.checkNotNullParameter(newSharedPreferences, "newSharedPreferences");
        try {
            Map<String, ?> all = oldSharedPreferences.getAll();
            Intrinsics.c(all);
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                try {
                    if (value instanceof String) {
                        aVar.putString(key, (String) value);
                    } else if (value instanceof Integer) {
                        aVar.putInt(key, ((Number) value).intValue());
                    } else if (value instanceof Boolean) {
                        aVar.putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Float) {
                        aVar.putFloat(key, ((Number) value).floatValue());
                    } else if (value instanceof Long) {
                        aVar.putLong(key, ((Number) value).longValue());
                    } else if (value instanceof Set) {
                        Intrinsics.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                        aVar.putStringSet(key, (Set) value);
                    }
                } catch (Exception e10) {
                    f3.d.a aVar2 = p083f3.d.f27256h;
                    p098g3.k kVar = new p098g3.k(EncryptedSharedPreferencesToSharedPreferencesMigration.class, "migrate#perKey", I.h(new Pair(Constants.KEY, key), new Pair("value", value), new Pair(Constants.EXCEPTION, e10.getMessage())), null, 8, null);
                    aVar2.getClass();
                    f3.d.a.b(kVar);
                    throw e10;
                }
            }
            aVar.apply();
            oldSharedPreferences.edit().clear().apply();
        } catch (Exception e11) {
            f3.d.a aVar3 = p083f3.d.f27256h;
            p098g3.k kVar2 = new p098g3.k(EncryptedSharedPreferencesToSharedPreferencesMigration.class, "migrate", C1443e.r(Constants.EXCEPTION, e11.getMessage()), null, 8, null);
            aVar3.getClass();
            f3.d.a.b(kVar2);
            try {
                oldSharedPreferences.edit().clear().apply();
            } catch (Exception e12) {
                f3.d.a aVar4 = p083f3.d.f27256h;
                p098g3.k kVar3 = new p098g3.k(EncryptedSharedPreferencesToSharedPreferencesMigration.class, "migrate#clearOld", C1443e.r(Constants.EXCEPTION, e12.getMessage()), null, 8, null);
                aVar4.getClass();
                f3.d.a.b(kVar3);
            }
            try {
                aVar.f16989b.clear();
                aVar.apply();
            } catch (Exception e13) {
                f3.d.a aVar5 = p083f3.d.f27256h;
                p098g3.k kVar4 = new p098g3.k(EncryptedSharedPreferencesToSharedPreferencesMigration.class, "migrate#clearNew", C1443e.r(Constants.EXCEPTION, e13.getMessage()), null, 8, null);
                aVar5.getClass();
                f3.d.a.b(kVar4);
            }
        }
    }
}
