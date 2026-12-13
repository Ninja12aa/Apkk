package org.apache.tika.mime;

import java.net.URL;
import java.util.function.Consumer;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14715a;

    public /* synthetic */ a(int i9) {
        this.f14715a = i9;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f14715a) {
            case 0:
                MimeTypesFactory.lambda$create$0((URL) obj);
                break;
            case 1:
                ((Process) obj).destroyForcibly();
                break;
            default:
                ((Process) obj).destroyForcibly();
                break;
        }
    }
}
