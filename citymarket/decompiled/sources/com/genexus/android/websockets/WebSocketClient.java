package com.genexus.android.websockets;

import com.genexus.android.core.externalapi.h;
import com.genexus.android.core.externalapi.m;
import com.genexus.android.websockets.e;
import java.util.List;

/* loaded from: classes.dex */
public class WebSocketClient extends h {
    public static final String EVENT_CONNECTED = "Connected";
    private static final String EVENT_CONNECTION_CLOSED = "ConnectionClosed";
    public static final String EVENT_CONNECTION_FAILED = "ConnectionFailed";
    public static final String EVENT_MESSAGE_RECEIVED = "MessageReceived";
    private static final String METHOD_CLOSE = "Close";
    private static final String METHOD_OPEN = "Open";
    private static final String METHOD_SEND = "Send";
    public static final String OBJECT_NAME = "GeneXus.Client.Socket";
    private static final String PROPERTY_STATUS = "Status";
    public static final String PROPERTY_STATUS_VALUE_CONNECTED = "1";
    public static final String PROPERTY_STATUS_VALUE_DISCONNECTED = "0";
    public static final e.b WEB_SOCKETS_EVENTS_LISTENER = new e();
    private final h.d mGetPropertyStatus;
    private final h.f mMethodClose;
    private final h.d mMethodOpen;
    private final h.f mMethodSend;
    private final com.genexus.android.websockets.e mWebSocketsService;

    class a implements h.d {
        a() {
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public m invoke(List list) {
            String str;
            int i10 = f.f7794a[WebSocketClient.this.mWebSocketsService.m().ordinal()];
            if (i10 == 1) {
                str = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException("Invalid Connection Status value");
                }
                str = WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED;
            }
            return m.i(str);
        }
    }

    class b implements h.d {
        b() {
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public m invoke(List list) {
            String str = (String) list.get(0);
            WebSocketClient.this.mWebSocketsService.k();
            return WebSocketClient.this.mWebSocketsService.j(str) ? m.f7136f : m.f7138h;
        }
    }

    class c implements h.f {
        c() {
        }

        @Override // com.genexus.android.core.externalapi.h.f
        public Object invoke(List list) {
            WebSocketClient.this.mWebSocketsService.l();
            return null;
        }
    }

    class d implements h.f {
        d() {
        }

        @Override // com.genexus.android.core.externalapi.h.f
        public Object invoke(List list) {
            WebSocketClient.this.mWebSocketsService.p((String) list.get(0));
            return null;
        }
    }

    class e implements e.b {
        e() {
        }

        @Override // com.genexus.android.websockets.e.b
        public void a(String str) {
            com.genexus.android.websockets.c.a(WebSocketClient.OBJECT_NAME, WebSocketClient.EVENT_MESSAGE_RECEIVED, str);
        }

        @Override // com.genexus.android.websockets.e.b
        public void b() {
            com.genexus.android.websockets.c.a(WebSocketClient.OBJECT_NAME, WebSocketClient.EVENT_CONNECTION_CLOSED, new Object[0]);
        }

        @Override // com.genexus.android.websockets.e.b
        public void c() {
            com.genexus.android.websockets.c.a(WebSocketClient.OBJECT_NAME, WebSocketClient.EVENT_CONNECTED, new Object[0]);
        }

        @Override // com.genexus.android.websockets.e.b
        public void d() {
            com.genexus.android.websockets.c.a(WebSocketClient.OBJECT_NAME, WebSocketClient.EVENT_CONNECTION_FAILED, new Object[0]);
        }
    }

    static /* synthetic */ class f {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7794a;

        static {
            int[] iArr = new int[e.a.values().length];
            f7794a = iArr;
            try {
                iArr[e.a.DISCONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7794a[e.a.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public WebSocketClient(x2.m mVar) {
        super(mVar);
        a aVar = new a();
        this.mGetPropertyStatus = aVar;
        b bVar = new b();
        this.mMethodOpen = bVar;
        c cVar = new c();
        this.mMethodClose = cVar;
        d dVar = new d();
        this.mMethodSend = dVar;
        this.mWebSocketsService = com.genexus.android.websockets.f.a();
        addReadonlyPropertyHandler(PROPERTY_STATUS, aVar);
        addMethodHandler("Open", 1, bVar);
        addSimpleMethodHandler("Close", 0, cVar);
        addSimpleMethodHandler(METHOD_SEND, 1, dVar);
    }
}
