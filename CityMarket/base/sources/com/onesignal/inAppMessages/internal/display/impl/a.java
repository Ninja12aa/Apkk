package com.onesignal.inAppMessages.internal.display.impl;

import E0.L;
import E0.V;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p041c9.p;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DraggableRelativeLayout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0003\u000f\u0010\u0011B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/a;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/onesignal/inAppMessages/internal/display/impl/a$b;", "listener", "", "setListener", "(Lcom/onesignal/inAppMessages/internal/display/impl/a$b;)V", "Lcom/onesignal/inAppMessages/internal/display/impl/a$c;", "params", "setParams", "(Lcom/onesignal/inAppMessages/internal/display/impl/a$c;)V", "a", "b", "c", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a extends RelativeLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f25843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f25844f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public b f25845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final N0.c f25846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public c f25848d;

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.display.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DraggableRelativeLayout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/a$a;", "", "<init>", "()V", "", "EXTRA_PX_DISMISS", "I", "MARGIN_PX_SIZE", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0299a {
        private C0299a() {
        }

        public /* synthetic */ C0299a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DraggableRelativeLayout.kt */
    public interface b {
        void a();

        void b();

        void onDismiss();
    }

    /* JADX INFO: compiled from: DraggableRelativeLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/a$c;", "", "<init>", "()V", "a", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f25851c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f25852d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f25853e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25854f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f25855g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f25856h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f25857i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f25858j;

        /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.display.impl.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DraggableRelativeLayout.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/a$c$a;", "", "<init>", "()V", "", "DRAGGABLE_DIRECTION_DOWN", "I", "DRAGGABLE_DIRECTION_UP", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class C0300a {
            private C0300a() {
            }

            public /* synthetic */ C0300a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new C0300a(null);
        }
    }

    static {
        new C0299a(null);
        p.f16556a.getClass();
        f25843e = p.a(28);
        f25844f = p.a(64);
    }

    public a(@Nullable Context context) {
        super(context);
        setClipChildren(false);
        this.f25846b = N0.c.h(this, new com.onesignal.inAppMessages.internal.display.impl.b(this));
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        N0.c cVar = this.f25846b;
        Intrinsics.c(cVar);
        if (cVar.f()) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(@NotNull MotionEvent event) {
        b bVar;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f25847c) {
            return true;
        }
        int action = event.getAction();
        if ((action == 0 || action == 5) && (bVar = this.f25845a) != null) {
            bVar.b();
        }
        N0.c cVar = this.f25846b;
        Intrinsics.c(cVar);
        cVar.l(event);
        return false;
    }

    public final void setListener(@Nullable b listener) {
        this.f25845a = listener;
    }

    public final void setParams(@NotNull c params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f25848d = params;
        params.f25857i = ((Resources.getSystem().getDisplayMetrics().heightPixels - params.f25853e) - params.f25849a) + params.f25853e + params.f25849a + f25844f;
        p.f16556a.getClass();
        int iA = p.a(3000);
        params.f25856h = iA;
        if (params.f25854f != 0) {
            params.f25858j = (params.f25850b * 2) + (params.f25853e / 3);
        } else {
            int i10 = (-params.f25853e) - f25843e;
            params.f25857i = i10;
            params.f25856h = -iA;
            params.f25858j = i10 / 3;
        }
    }
}
