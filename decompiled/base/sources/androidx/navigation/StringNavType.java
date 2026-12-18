package androidx.navigation;

import android.os.Bundle;
import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateWriter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NavType.kt */
/* loaded from: classes.dex */
public final class StringNavType extends NavType {
    @Override // androidx.navigation.NavType
    public String get(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle m82constructorimpl = SavedStateReader.m82constructorimpl(bundle);
        if (!SavedStateReader.m83containsimpl(m82constructorimpl, key) || SavedStateReader.m104isNullimpl(m82constructorimpl, key)) {
            return null;
        }
        return SavedStateReader.m99getStringimpl(m82constructorimpl, key);
    }

    @Override // androidx.navigation.NavType
    public void put(Bundle bundle, String key, String str) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle m107constructorimpl = SavedStateWriter.m107constructorimpl(bundle);
        if (str != null) {
            SavedStateWriter.m122putStringimpl(m107constructorimpl, key, str);
        } else {
            SavedStateWriter.m117putNullimpl(m107constructorimpl, key);
        }
    }

    public StringNavType() {
        super(true);
    }

    @Override // androidx.navigation.NavType
    public String getName() {
        return "string";
    }

    @Override // androidx.navigation.NavType
    public String parseValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, "null")) {
            return null;
        }
        return value;
    }

    @Override // androidx.navigation.NavType
    public String serializeAsValue(String str) {
        String encode$default;
        return (str == null || (encode$default = NavUriUtils.encode$default(NavUriUtils.INSTANCE, str, null, 2, null)) == null) ? "null" : encode$default;
    }
}
