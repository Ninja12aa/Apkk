package io.flutter.plugins.googlemaps;

import F4.p;
import io.flutter.plugins.googlemaps.ResultCompat;
import io.flutter.plugins.googlemaps.TileProviderController;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10153S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f10154T;

    public /* synthetic */ k(int i5, Object obj) {
        this.f10153S = i5;
        this.f10154T = obj;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        p lambda$getTile$0;
        p asCompatCallback$lambda$0;
        switch (this.f10153S) {
            case 0:
                lambda$getTile$0 = ((TileProviderController.Worker) this.f10154T).lambda$getTile$0((ResultCompat) obj);
                return lambda$getTile$0;
            default:
                asCompatCallback$lambda$0 = ResultCompat.Companion.asCompatCallback$lambda$0((R4.l) this.f10154T, (F4.j) obj);
                return asCompatCallback$lambda$0;
        }
    }
}
