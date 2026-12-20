package com.emarsys.core.storage;

import android.content.SharedPreferences;
import io.flutter.plugins.firebase.crashlytics.Constants;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.emarsys.core.storage.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: BooleanStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0015\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/emarsys/core/storage/BooleanStorage;", "Lcom/emarsys/core/storage/AbstractStorage;", "", "Landroid/content/SharedPreferences;", Constants.KEY, "Lcom/emarsys/core/storage/StorageKey;", "store", "<init>", "(Lcom/emarsys/core/storage/StorageKey;Landroid/content/SharedPreferences;)V", "", "getKey", "()Ljava/lang/String;", "persistValue", "", "value", "readPersistedValue", "(Landroid/content/SharedPreferences;)Ljava/lang/Boolean;", "removePersistedValue", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BooleanStorage extends a<Boolean, SharedPreferences> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f16983c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BooleanStorage(@NotNull j key, @NotNull SharedPreferences store) {
        super(store);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(store, "store");
        String key2 = key.getKey();
        Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
        this.f16983c = key2;
    }

    @Override // com.emarsys.core.storage.a
    public final void a(Object obj, Object obj2) {
        SharedPreferences store = (SharedPreferences) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(store, "store");
        store.edit().putBoolean(this.f16983c, zBooleanValue).apply();
    }

    @Override // com.emarsys.core.storage.a
    public final Object b(Object obj) {
        SharedPreferences store = (SharedPreferences) obj;
        Intrinsics.checkNotNullParameter(store, "store");
        return Boolean.valueOf(store.getBoolean(this.f16983c, false));
    }

    @Override // com.emarsys.core.storage.a
    public final void c(Object obj) {
        SharedPreferences store = (SharedPreferences) obj;
        Intrinsics.checkNotNullParameter(store, "store");
        store.edit().remove(this.f16983c).apply();
    }
}
