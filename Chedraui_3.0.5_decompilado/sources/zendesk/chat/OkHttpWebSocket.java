package zendesk.chat;

import com.zendesk.logger.Logger;
import com.zendesk.service.ErrorResponse;
import com.zendesk.service.Header;
import com.zendesk.util.StringUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocketListener;
import okio.ByteString;
import zendesk.chat.WebSocket;

/* loaded from: classes3.dex */
final class OkHttpWebSocket implements WebSocket {
    static boolean DEBUG = false;
    private static final String LOG_TAG = "OkHttpWebSocket";
    private final OkHttpClient client;
    private final WebSocket.WebSocketListener listener;
    private final WebSocketListener okHttpListener = new WebSocketListener() { // from class: zendesk.chat.OkHttpWebSocket.1
        @Override // okhttp3.WebSocketListener
        public void onOpen(okhttp3.WebSocket webSocket, Response response) {
            Logger.d(OkHttpWebSocket.LOG_TAG, "WebSocket Opened", new Object[0]);
            OkHttpWebSocket.this.listener.stateUpdated(WebSocket.WebSocketListener.WebSocketState.CONNECTED);
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(okhttp3.WebSocket webSocket, String str) {
            if (OkHttpWebSocket.DEBUG) {
                Logger.d(OkHttpWebSocket.LOG_TAG, "Message received: '%s'", str.replace(Frames.LINE_SEPARATOR, "|"));
            }
            OkHttpWebSocket.this.listener.frameReceived(str);
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(okhttp3.WebSocket webSocket, ByteString byteString) {
            if (OkHttpWebSocket.DEBUG) {
                Logger.w(OkHttpWebSocket.LOG_TAG, "Binary message received: '%s'", byteString.string(Charset.forName("UTF-8")));
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(okhttp3.WebSocket webSocket, int i, String str) {
            Logger.w(OkHttpWebSocket.LOG_TAG, "WebSocket Closing. Reason: '%s'", str);
            OkHttpWebSocket.this.listener.stateUpdated(WebSocket.WebSocketListener.WebSocketState.CLOSING);
        }

        @Override // okhttp3.WebSocketListener
        public void onClosed(okhttp3.WebSocket webSocket, int i, String str) {
            Logger.w(OkHttpWebSocket.LOG_TAG, "WebSocket Closing. Reason: '%s'", str);
            OkHttpWebSocket.this.listener.stateUpdated(WebSocket.WebSocketListener.WebSocketState.CLOSED);
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(okhttp3.WebSocket webSocket, Throwable th, Response response) {
            Logger.e(OkHttpWebSocket.LOG_TAG, "WebSocket Error.", th, new Object[0]);
            OkHttpWebSocket.this.listener.webSocketException(new WebSocketErrorResponse(th, response));
        }
    };
    private okhttp3.WebSocket socket;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OkHttpWebSocket(OkHttpClient okHttpClient, WebSocket.WebSocketListener webSocketListener) {
        this.client = okHttpClient;
        this.listener = webSocketListener;
    }

    @Override // zendesk.chat.WebSocket
    public void connectTo(String str) {
        if (this.socket != null) {
            Logger.w(LOG_TAG, "Already connected to socket.", new Object[0]);
            return;
        }
        Logger.d(LOG_TAG, "Creating new socket.", new Object[0]);
        this.socket = this.client.newWebSocket(new Request.Builder().url(str).build(), this.okHttpListener);
        this.listener.stateUpdated(WebSocket.WebSocketListener.WebSocketState.CONNECTING);
    }

    @Override // zendesk.chat.WebSocket
    public void disconnect() {
        if (this.socket != null) {
            Logger.d(LOG_TAG, "Disconnect", new Object[0]);
            this.socket.close(1000, null);
        } else {
            Logger.w(LOG_TAG, "Socket not connected.", new Object[0]);
        }
    }

    @Override // zendesk.chat.WebSocket
    public void send(String str) {
        if (this.socket != null) {
            if (DEBUG) {
                Logger.d(LOG_TAG, "Sending: '%s'", str.replace(Frames.LINE_SEPARATOR, "|"));
            }
            this.socket.send(str);
            return;
        }
        Logger.w(LOG_TAG, "Socket not connected.", new Object[0]);
    }

    /* loaded from: classes3.dex */
    static class WebSocketErrorResponse implements ErrorResponse {
        private final Response response;
        private final Throwable throwable;

        WebSocketErrorResponse(Throwable th, Response response) {
            this.throwable = th;
            this.response = response;
        }

        @Override // com.zendesk.service.ErrorResponse
        public boolean isNetworkError() {
            return this.throwable instanceof IOException;
        }

        @Override // com.zendesk.service.ErrorResponse
        public boolean isConversionError() {
            return isNetworkError();
        }

        @Override // com.zendesk.service.ErrorResponse
        public boolean isHTTPError() {
            Response response;
            return (this.throwable != null || (response = this.response) == null || response.isSuccessful()) ? false : true;
        }

        @Override // com.zendesk.service.ErrorResponse
        public String getReason() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.throwable.getMessage());
            if (this.response != null) {
                sb.append(StringUtils.LINE_SEPARATOR);
                if (StringUtils.hasLength(this.response.message())) {
                    sb.append(this.response.message());
                } else {
                    sb.append(this.response.code());
                }
            }
            return sb.toString();
        }

        @Override // com.zendesk.service.ErrorResponse
        public int getStatus() {
            Response response = this.response;
            if (response != null) {
                return response.code();
            }
            return -1;
        }

        @Override // com.zendesk.service.ErrorResponse
        public String getUrl() {
            Response response = this.response;
            return response != null && response.request() != null && this.response.request().url() != null ? this.response.request().url().toString() : "";
        }

        @Override // com.zendesk.service.ErrorResponse
        public String getResponseBody() {
            Response response = this.response;
            if (response != null && response.body() != null) {
                try {
                    return this.response.body().string();
                } catch (IOException unused) {
                }
            }
            return "";
        }

        @Override // com.zendesk.service.ErrorResponse
        public String getResponseBodyType() {
            Response response = this.response;
            return (response == null || response.body() == null || this.response.body().contentType() == null) ? "" : this.response.body().contentType().toString();
        }

        @Override // com.zendesk.service.ErrorResponse
        public List<Header> getResponseHeaders() {
            ArrayList arrayList = new ArrayList();
            Response response = this.response;
            if (response != null && response.headers() != null && this.response.headers().size() > 0) {
                Headers headers = this.response.headers();
                for (String str : headers.names()) {
                    arrayList.add(new Header(str, headers.get(str)));
                }
            }
            return arrayList;
        }
    }
}
