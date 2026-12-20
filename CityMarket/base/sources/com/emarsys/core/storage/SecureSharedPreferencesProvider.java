package com.emarsys.core.storage;

import W6.C1248a;
import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import java.security.GeneralSecurityException;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.emarsys.core.storage.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SecureSharedPreferencesProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0006\u0010\r\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/emarsys/core/storage/SecureSharedPreferencesProvider;", "", "context", "Landroid/content/Context;", "fileName", "", "oldSharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/SharedPreferences;)V", "sharedPreferences", "createMasterKey", "Landroidx/security/crypto/MasterKey;", "provide", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SecureSharedPreferencesProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f16990a;

    public SecureSharedPreferencesProvider(@NotNull Context context, @NotNull String fileName, @NotNull SharedPreferences oldSharedPreferences) throws GeneralSecurityException {
        SharedPreferences emarsysSecureSharedPreferences;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(oldSharedPreferences, "oldSharedPreferences");
        try {
            emarsysSecureSharedPreferences = EncryptedSharedPreferences.a(context, fileName, a(context), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        } catch (Exception unused) {
            EmarsysSecureSharedPreferences.f16969f.getClass();
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(context, "context");
            p007a7.d.a();
            C1248a.a();
            Context applicationContext = context.getApplicationContext();
            p039c7.a.C0216a c0216a = new p039c7.a.C0216a();
            c0216a.f16528f = V6.h.a("AES256_SIV");
            c0216a.h(applicationContext, "__emarsys_encrypted_prefs_key_keyset__", fileName);
            com.google.crypto.tink.a aVarA = c0216a.a().a();
            Intrinsics.checkNotNullExpressionValue(aVarA, "getKeysetHandle(...)");
            p039c7.a.C0216a c0216a2 = new p039c7.a.C0216a();
            c0216a2.f16528f = V6.h.a("AES256_GCM");
            c0216a2.h(applicationContext, "__emarsys_encrypted_prefs_value_keyset__", fileName);
            com.google.crypto.tink.a aVarA2 = c0216a2.a().a();
            Intrinsics.checkNotNullExpressionValue(aVarA2, "getKeysetHandle(...)");
            Object objH = aVarA.h(V6.d.class);
            Intrinsics.checkNotNullExpressionValue(objH, "getPrimitive(...)");
            V6.d dVar = (V6.d) objH;
            Object objH2 = aVarA2.h(V6.a.class);
            Intrinsics.checkNotNullExpressionValue(objH2, "getPrimitive(...)");
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(fileName, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            emarsysSecureSharedPreferences = new EmarsysSecureSharedPreferences(fileName, sharedPreferences, (V6.a) objH2, dVar, null, 16, null);
        }
        this.f16990a = emarsysSecureSharedPreferences;
        Map<String, ?> all = oldSharedPreferences.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        if (all.isEmpty()) {
            return;
        }
        Map<String, ?> all2 = oldSharedPreferences.getAll();
        Intrinsics.checkNotNullExpressionValue(all2, "getAll(...)");
        Intrinsics.checkNotNullParameter(all2, "<this>");
        for (Map.Entry entry : CollectionsKt.A(all2.entrySet()).f31205a) {
            SharedPreferences.Editor editorEdit = this.f16990a.edit();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                String str = (String) entry.getKey();
                Object value2 = entry.getValue();
                Intrinsics.d(value2, "null cannot be cast to non-null type kotlin.Int");
                editorEdit.putInt(str, ((Integer) value2).intValue());
            } else if (value instanceof Boolean) {
                String str2 = (String) entry.getKey();
                Object value3 = entry.getValue();
                Intrinsics.d(value3, "null cannot be cast to non-null type kotlin.Boolean");
                editorEdit.putBoolean(str2, ((Boolean) value3).booleanValue());
            } else if (value instanceof Float) {
                String str3 = (String) entry.getKey();
                Object value4 = entry.getValue();
                Intrinsics.d(value4, "null cannot be cast to non-null type kotlin.Float");
                editorEdit.putFloat(str3, ((Float) value4).floatValue());
            } else if (value instanceof Long) {
                String str4 = (String) entry.getKey();
                Object value5 = entry.getValue();
                Intrinsics.d(value5, "null cannot be cast to non-null type kotlin.Long");
                editorEdit.putLong(str4, ((Long) value5).longValue());
            } else if (value instanceof String) {
                String str5 = (String) entry.getKey();
                Object value6 = entry.getValue();
                Intrinsics.d(value6, "null cannot be cast to non-null type kotlin.String");
                editorEdit.putString(str5, (String) value6);
            } else {
                f3.d.a aVar = p083f3.d.f27256h;
                p098g3.k kVar = new p098g3.k(editorEdit.getClass(), "sharedPreferencesProvider#migrationToSecure", H.d(new Pair(entry.getKey(), entry.getValue())), null, 8, null);
                aVar.getClass();
                f3.d.a.b(kVar);
                Unit unit = Unit.f31176a;
            }
            editorEdit.commit();
        }
        oldSharedPreferences.edit().clear().commit();
    }

    public static MasterKey a(Context context) {
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build();
        Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
        MasterKey.a aVar = new MasterKey.a(context);
        aVar.b(keyGenParameterSpecBuild);
        MasterKey masterKeyA = aVar.a();
        Intrinsics.checkNotNullExpressionValue(masterKeyA, "build(...)");
        return masterKeyA;
    }
}
