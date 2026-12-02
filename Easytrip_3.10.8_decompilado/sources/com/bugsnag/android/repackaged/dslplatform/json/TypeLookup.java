package com.bugsnag.android.repackaged.dslplatform.json;

import com.bugsnag.android.repackaged.dslplatform.json.JsonReader;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public interface TypeLookup {
    <T> JsonReader.BindObject<T> tryFindBinder(Class<T> cls);

    <T> JsonReader.ReadObject<T> tryFindReader(Class<T> cls);
}
