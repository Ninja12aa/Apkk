package io.appflate.droidmvp;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class ParcelableAndSerializablePresentationModelSerializer<M> implements PresentationModelSerializer<M> {
    @Override // io.appflate.droidmvp.PresentationModelSerializer
    public M restorePresentationModel(Bundle bundle, String str) {
        if (bundle != null) {
            return (M) bundle.get(str);
        }
        return null;
    }

    @Override // io.appflate.droidmvp.PresentationModelSerializer
    public void savePresentationModel(Bundle bundle, String str, M m6) {
        if (m6 instanceof Parcelable) {
            bundle.putParcelable(str, (Parcelable) m6);
        } else {
            if (m6 instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) m6);
                return;
            }
            throw new IllegalArgumentException("Your presentation model must either implement Parcelable or Serializable interface: " + m6.getClass().getCanonicalName());
        }
    }
}
