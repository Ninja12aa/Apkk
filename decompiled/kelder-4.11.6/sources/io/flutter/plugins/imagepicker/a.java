package io.flutter.plugins.imagepicker;

import F4.j;
import F4.p;
import R4.l;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.imagepicker.ImagePickerApi;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10157S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ BasicMessageChannel.Reply f10158T;

    public /* synthetic */ a(BasicMessageChannel.Reply reply, int i5) {
        this.f10157S = i5;
        this.f10158T = reply;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        p up$lambda$3$lambda$2$lambda$1;
        p up$lambda$9$lambda$8$lambda$7;
        p up$lambda$6$lambda$5$lambda$4;
        switch (this.f10157S) {
            case 0:
                up$lambda$3$lambda$2$lambda$1 = ImagePickerApi.Companion.setUp$lambda$3$lambda$2$lambda$1(this.f10158T, (j) obj);
                return up$lambda$3$lambda$2$lambda$1;
            case 1:
                up$lambda$9$lambda$8$lambda$7 = ImagePickerApi.Companion.setUp$lambda$9$lambda$8$lambda$7(this.f10158T, (j) obj);
                return up$lambda$9$lambda$8$lambda$7;
            default:
                up$lambda$6$lambda$5$lambda$4 = ImagePickerApi.Companion.setUp$lambda$6$lambda$5$lambda$4(this.f10158T, (j) obj);
                return up$lambda$6$lambda$5$lambda$4;
        }
    }
}
