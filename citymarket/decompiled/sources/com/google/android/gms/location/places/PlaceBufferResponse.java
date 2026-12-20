package com.google.android.gms.location.places;

import com.google.android.gms.common.api.DataBufferResponse;

@Deprecated
/* loaded from: classes2.dex */
public class PlaceBufferResponse extends DataBufferResponse<Place, PlaceBuffer> {
    PlaceBufferResponse() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CharSequence getAttributions() {
        return ((PlaceBuffer) getResult()).getAttributions();
    }
}
