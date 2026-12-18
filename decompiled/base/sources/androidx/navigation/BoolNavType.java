package androidx.navigation;

import android.os.Bundle;
import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateWriter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NavType.kt */
/* loaded from: classes.dex */
public final class BoolNavType extends NavType {
    @Override // androidx.navigation.NavType
    public Boolean get(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle m82constructorimpl = SavedStateReader.m82constructorimpl(bundle);
        if (!SavedStateReader.m83containsimpl(m82constructorimpl, key) || SavedStateReader.m104isNullimpl(m82constructorimpl, key)) {
            return null;
        }
        return Boolean.valueOf(SavedStateReader.m86getBooleanimpl(m82constructorimpl, key));
    }

    public void put(Bundle bundle, String key, boolean z) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        SavedStateWriter.m109putBooleanimpl(SavedStateWriter.m107constructorimpl(bundle), key, z);
    }

    public BoolNavType() {
        super(false);
    }

    @Override // androidx.navigation.NavType
    public /* bridge */ /* synthetic */ void put(Bundle bundle, String str, Object obj) {
        put(bundle, str, ((Boolean) obj).booleanValue());
    }

    @Override // androidx.navigation.NavType
    public String getName() {
        return "boolean";
    }

    @Override // androidx.navigation.NavType
    public Boolean parseValue(String value) {
        boolean z;
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, "true")) {
            z = true;
        } else {
            if (!Intrinsics.areEqual(value, "false")) {
                throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
