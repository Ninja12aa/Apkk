package com.emarsys.core.storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;
import p174kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.emarsys.core.storage.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: EmarsysEncryptedSharedPreferencesV3.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001&B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\r\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u000eH\u0016J\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013H\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u001cH\u0016J\u0013\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0096\u0002J\b\u0010\u001e\u001a\u00020\fH\u0016J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010#\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/emarsys/core/storage/EmarsysEncryptedSharedPreferencesV3;", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "fileName", "", "sharedPreferenceCrypto", "Lcom/emarsys/core/crypto/SharedPreferenceCrypto;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/emarsys/core/crypto/SharedPreferenceCrypto;)V", "realPreferences", "editor", "Landroid/content/SharedPreferences$Editor;", "getAll", "", "getString", Constants.KEY, "defValue", "getStringSet", "", "defValues", "getInt", "", "getLong", "", "getFloat", "", "getBoolean", "", "contains", "edit", "registerOnSharedPreferenceChangeListener", "", "listener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "unregisterOnSharedPreferenceChangeListener", "decryptString", "value", "Editor", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EmarsysEncryptedSharedPreferencesV3 implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p399z2.c f16985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f16986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f16987c;

    /* JADX INFO: renamed from: com.emarsys.core.storage.d$a */
    /* JADX INFO: compiled from: EmarsysEncryptedSharedPreferencesV3.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\u0018\u0010\u0014\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0017H\u0016J \u0010\u0018\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/emarsys/core/storage/EmarsysEncryptedSharedPreferencesV3$Editor;", "Landroid/content/SharedPreferences$Editor;", "realPreferences", "Landroid/content/SharedPreferences;", "sharedPreferenceCrypto", "Lcom/emarsys/core/crypto/SharedPreferenceCrypto;", "<init>", "(Landroid/content/SharedPreferences;Lcom/emarsys/core/crypto/SharedPreferenceCrypto;)V", "editor", "putString", Constants.KEY, "", "value", "putInt", "", "putBoolean", "", "remove", "clear", "commit", "putFloat", "", "putLong", "", "putStringSet", "values", "", "apply", "", "encryptString", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final p399z2.c f16988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final SharedPreferences.Editor f16989b;

        public a(@NotNull SharedPreferences realPreferences, @NotNull p399z2.c sharedPreferenceCrypto) {
            Intrinsics.checkNotNullParameter(realPreferences, "realPreferences");
            Intrinsics.checkNotNullParameter(sharedPreferenceCrypto, "sharedPreferenceCrypto");
            this.f16988a = sharedPreferenceCrypto;
            SharedPreferences.Editor editorEdit = realPreferences.edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
            this.f16989b = editorEdit;
        }

        public final String a(String value) {
            if (value == null) {
                return null;
            }
            p399z2.c cVar = this.f16988a;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return cVar.c(value);
            } catch (GeneralSecurityException e10) {
                p399z2.c.b(value, "encrypt", e10);
                cVar.f38220a = p399z2.c.a();
                try {
                    return cVar.c(value);
                } catch (Exception e11) {
                    p399z2.c.b(value, "encrypt", e11);
                    return value;
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            this.f16989b.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor clear() {
            this.f16989b.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            return this.f16989b.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putBoolean(@NotNull String key, boolean value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f16989b.putBoolean(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putFloat(@NotNull String key, float value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f16989b.putFloat(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putInt(@NotNull String key, int value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f16989b.putInt(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putLong(@NotNull String key, long value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f16989b.putLong(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putString(@NotNull String key, @Nullable String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f16989b.putString(key, a(value));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor putStringSet(@NotNull String key, @Nullable Set<String> values) {
            LinkedHashSet linkedHashSetK0;
            Intrinsics.checkNotNullParameter(key, "key");
            if (values != null) {
                ArrayList arrayList = new ArrayList(q.m(values, 10));
                Iterator<T> it = values.iterator();
                while (it.hasNext()) {
                    arrayList.add(a((String) it.next()));
                }
                linkedHashSetK0 = CollectionsKt.k0(arrayList);
            } else {
                linkedHashSetK0 = null;
            }
            this.f16989b.putStringSet(key, linkedHashSetK0);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public final SharedPreferences.Editor remove(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f16989b.remove(key);
            return this;
        }
    }

    public EmarsysEncryptedSharedPreferencesV3(@NotNull Context context, @NotNull String fileName, @NotNull p399z2.c sharedPreferenceCrypto) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(sharedPreferenceCrypto, "sharedPreferenceCrypto");
        this.f16985a = sharedPreferenceCrypto;
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.f16986b = sharedPreferences;
        this.f16987c = new a(sharedPreferences, sharedPreferenceCrypto);
    }

    public final String a(String value) {
        p399z2.c cVar = this.f16985a;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            String strSubstring = value.substring(0, 16);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            String strSubstring2 = value.substring(16);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            byte[] bArrDecode2 = Base64.decode(strSubstring2, 0);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, cVar.f38220a, new GCMParameterSpec(128, bArrDecode));
            byte[] bArrDoFinal = cipher.doFinal(bArrDecode2);
            Intrinsics.c(bArrDoFinal);
            return new String(bArrDoFinal, Charsets.UTF_8);
        } catch (IllegalArgumentException e10) {
            p399z2.c.b(value, "decrypt", e10);
            String message = e10.getMessage();
            if (message == null || !StringsKt.B(message, "bad base-64", false)) {
                value = null;
            }
            return value;
        } catch (GeneralSecurityException e11) {
            p399z2.c.b(value, "decrypt", e11);
            cVar.f38220a = p399z2.c.a();
            return null;
        } catch (Exception e12) {
            p399z2.c.b(value, "decrypt", e12);
            return null;
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(@Nullable String key) {
        return this.f16986b.contains(key);
    }

    @Override // android.content.SharedPreferences
    @NotNull
    public final SharedPreferences.Editor edit() {
        return this.f16987c;
    }

    @Override // android.content.SharedPreferences
    @NotNull
    public final Map<String, ?> getAll() {
        Map<String, ?> all = this.f16986b.getAll();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.c(all);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                linkedHashMap.put(key, a((String) value));
            } else if (value instanceof Integer) {
                linkedHashMap.put(key, value);
            } else if (value instanceof Boolean) {
                linkedHashMap.put(key, value);
            } else if (value instanceof Float) {
                linkedHashMap.put(key, value);
            } else if (value instanceof Long) {
                linkedHashMap.put(key, value);
            } else if (value instanceof Set) {
                Intrinsics.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                Set set = (Set) value;
                ArrayList arrayList = new ArrayList(q.m(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(a((String) it.next()));
                }
                linkedHashMap.put(key, CollectionsKt.l0(arrayList));
            }
        }
        return linkedHashMap;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(@Nullable String key, boolean defValue) {
        return this.f16986b.getBoolean(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(@Nullable String key, float defValue) {
        return this.f16986b.getFloat(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public final int getInt(@Nullable String key, int defValue) {
        return this.f16986b.getInt(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public final long getLong(@Nullable String key, long defValue) {
        return this.f16986b.getLong(key, defValue);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public final String getString(@NotNull String key, @Nullable String defValue) {
        String strA;
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.f16986b.getString(key, null);
        return (string == null || (strA = a(string)) == null) ? defValue : strA;
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public final Set<String> getStringSet(@Nullable String key, @Nullable Set<String> defValues) {
        Set<String> stringSet = this.f16986b.getStringSet(key, null);
        if (stringSet == null) {
            return defValues;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : stringSet) {
            Intrinsics.c(str);
            String strA = a(str);
            if (strA != null) {
                arrayList.add(strA);
            }
        }
        return CollectionsKt.k0(arrayList);
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(@Nullable SharedPreferences.OnSharedPreferenceChangeListener listener) {
        this.f16986b.registerOnSharedPreferenceChangeListener(listener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(@Nullable SharedPreferences.OnSharedPreferenceChangeListener listener) {
        this.f16986b.unregisterOnSharedPreferenceChangeListener(listener);
    }
}
