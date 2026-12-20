package com.medallia.digital.medallia_digital;

import com.medallia.digital.mobilesdk.MDTouchListener;
import com.medallia.digital.mobilesdk.MDTouchListenerData;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.H;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedalliaTouchEventAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012$\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/medallia/digital/medallia_digital/MedalliaTouchEventAdapter;", "Lcom/medallia/digital/mobilesdk/MDTouchListener;", "touchEventCallback", "Lcom/medallia/digital/medallia_digital/MedalliaTouchEventCallback;", "createLoggedCallback", "Lkotlin/Function1;", "", "Lkotlin/Result;", "", "<init>", "(Lcom/medallia/digital/medallia_digital/MedalliaTouchEventCallback;Lkotlin/jvm/functions/Function1;)V", "onMDTouchEvent", "mdTouchListenerData", "Lcom/medallia/digital/mobilesdk/MDTouchListenerData;", "createTouchEventMap", "", "", "data", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MedalliaTouchEventAdapter extends MDTouchListener {

    @NotNull
    private final Function1<String, Function1<Result<Unit>, Unit>> createLoggedCallback;

    @NotNull
    private final MedalliaTouchEventCallback touchEventCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public MedalliaTouchEventAdapter(@NotNull MedalliaTouchEventCallback touchEventCallback, @NotNull Function1<? super String, ? extends Function1<? super Result<Unit>, Unit>> createLoggedCallback) {
        Intrinsics.checkNotNullParameter(touchEventCallback, "touchEventCallback");
        Intrinsics.checkNotNullParameter(createLoggedCallback, "createLoggedCallback");
        this.touchEventCallback = touchEventCallback;
        this.createLoggedCallback = createLoggedCallback;
    }

    private final Map<String, Object> createTouchEventMap(MDTouchListenerData data) {
        return H.d(new Pair("action", data != null ? Integer.valueOf(data.getAction()) : null));
    }

    @Override // com.medallia.digital.mobilesdk.MDTouchListener
    public void onMDTouchEvent(@NotNull MDTouchListenerData mdTouchListenerData) {
        Intrinsics.checkNotNullParameter(mdTouchListenerData, "mdTouchListenerData");
        this.touchEventCallback.touchEvent(createTouchEventMap(mdTouchListenerData), this.createLoggedCallback.invoke("touchEvent"));
    }
}
