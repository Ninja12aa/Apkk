package io.flutter.embedding.engine.loader;

import android.content.Context;
import android.os.Handler;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10036S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ FlutterLoader f10037T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Context f10038U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ String[] f10039V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Handler f10040W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Runnable f10041X;

    public /* synthetic */ a(FlutterLoader flutterLoader, Context context, String[] strArr, Handler handler, Runnable runnable, int i5) {
        this.f10036S = i5;
        this.f10037T = flutterLoader;
        this.f10038U = context;
        this.f10039V = strArr;
        this.f10040W = handler;
        this.f10041X = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10036S) {
            case 0:
                this.f10037T.lambda$ensureInitializationCompleteAsync$1(this.f10038U, this.f10039V, this.f10040W, this.f10041X);
                break;
            default:
                this.f10037T.lambda$ensureInitializationCompleteAsync$0(this.f10038U, this.f10039V, this.f10040W, this.f10041X);
                break;
        }
    }
}
