package io.flutter.plugins.webviewflutter;

import kotlin.Result;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: io.flutter.plugins.webviewflutter.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2883f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29134b;

    public /* synthetic */ C2883f(Object obj, int i10) {
        this.f29133a = i10;
        this.f29134b = obj;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29133a) {
            case 0:
                return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(this.f29134b, (Result) obj);
            case 1:
                return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(this.f29134b, (Result) obj);
            case 2:
                return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(this.f29134b, (Result) obj);
            case 3:
                return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(this.f29134b, (Result) obj);
            case 4:
                return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(this.f29134b, (Result) obj);
            case 5:
                return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$30(this.f29134b, (Result) obj);
            case 6:
                return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(this.f29134b, (Result) obj);
            case 7:
                return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(this.f29134b, (Result) obj);
            case 8:
                return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(this.f29134b, (Result) obj);
            case 9:
                return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(this.f29134b, (Result) obj);
            case 10:
                return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(this.f29134b, (Result) obj);
            default:
                return ResultCompat.Companion.asCompatCallback$lambda$0((Function1) this.f29134b, (Result) obj);
        }
    }
}
