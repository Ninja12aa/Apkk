package com.freshchat.consumer.sdk.e;

import android.content.Context;
import android.util.Base64;
import com.freshchat.consumer.sdk.JwtTokenStatus;
import com.freshchat.consumer.sdk.beans.BotFAQ;
import com.freshchat.consumer.sdk.beans.ConversationReadStatus;
import com.freshchat.consumer.sdk.beans.FAQ;
import com.freshchat.consumer.sdk.beans.FAQCategoryFetchResponse;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.beans.User;
import com.freshchat.consumer.sdk.beans.config.RemoteConfig;
import com.freshchat.consumer.sdk.beans.fragment.CallbackButtonFragment;
import com.freshchat.consumer.sdk.beans.fragment.MessageFragment;
import com.freshchat.consumer.sdk.beans.reqres.AgentAvailabilityResponse;
import com.freshchat.consumer.sdk.beans.reqres.BotFAQFetchResponse;
import com.freshchat.consumer.sdk.beans.reqres.ChannelsResponseTimeResponse;
import com.freshchat.consumer.sdk.beans.reqres.ConversationsResponse;
import com.freshchat.consumer.sdk.beans.reqres.CsatResponseRequest;
import com.freshchat.consumer.sdk.beans.reqres.ErrorResponse;
import com.freshchat.consumer.sdk.beans.reqres.FAQFetchResponse;
import com.freshchat.consumer.sdk.beans.reqres.UploadImageResponse;
import com.freshchat.consumer.sdk.beans.reqres.UploadInboundEventsResponse;
import com.freshchat.consumer.sdk.beans.reqres.UserRequest;
import com.freshchat.consumer.sdk.beans.reqres.UserResponse;
import com.freshchat.consumer.sdk.beans.reqres.ValidateJwtIdTokenResponse;
import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.aa;
import com.freshchat.consumer.sdk.j.ab;
import com.freshchat.consumer.sdk.j.ad;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.o;
import com.freshchat.consumer.sdk.j.q;
import com.freshchat.consumer.sdk.service.Status;
import com.freshchat.consumer.sdk.service.e.ai;
import com.freshchat.consumer.sdk.service.e.an;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {
    private final Context context;

    public a(Context context) {
        this.context = context;
        aa.fF();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r0.getErrorCode() == com.freshchat.consumer.sdk.beans.reqres.ErrorResponse.ServerErrorCodes.ERROR_CODE_JWT_CLAIMS_TOO_LARGE) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r0.getErrorCode() == com.freshchat.consumer.sdk.beans.reqres.ErrorResponse.ServerErrorCodes.ERROR_CODE_INVALID_JWT_TOKEN) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(int i, String str) throws DeletedException {
        ErrorResponse errorResponse;
        try {
            errorResponse = (ErrorResponse) new ab().fromJson(str, ErrorResponse.class);
        } catch (Exception e) {
            q.a(e);
            errorResponse = new ErrorResponse();
        }
        if (i == 410) {
            f.o(getContext(), str);
            return true;
        }
        if (i != 428) {
            if (i != 413) {
                if (i == 412) {
                    if (errorResponse.getErrorCode() == ErrorResponse.ServerErrorCodes.ERROR_CODE_JWT_TOKEN_EXPIRED) {
                        o.a(getContext(), JwtTokenStatus.TOKEN_EXPIRED);
                        return true;
                    }
                }
                return false;
            }
        }
        o.bA(getContext());
        return true;
    }

    private Context getContext() {
        return this.context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x004a, code lost:
    
        if (r4 == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FAQCategoryFetchResponse a(int i, List<String> list) {
        boolean z;
        FAQCategoryFetchResponse fAQCategoryFetchResponse = new FAQCategoryFetchResponse();
        try {
            try {
                d ae = new c(this.context).ae(com.freshchat.consumer.sdk.j.a.a(getContext(), i, list));
                int statusCode = ae.getStatusCode();
                String a = c.a(ae);
                if (!a(statusCode, a) && ae.getStatusCode() == 200) {
                    FAQCategoryFetchResponse fAQCategoryFetchResponse2 = (FAQCategoryFetchResponse) ab.in().fromJson(a, FAQCategoryFetchResponse.class);
                    try {
                        fAQCategoryFetchResponse2.setStatus(Status.SUCCESS);
                        z = false;
                        fAQCategoryFetchResponse = fAQCategoryFetchResponse2;
                    } catch (Exception e) {
                        e = e;
                        fAQCategoryFetchResponse = fAQCategoryFetchResponse2;
                        q.a(e);
                        fAQCategoryFetchResponse.setStatus(Status.ERROR);
                        return fAQCategoryFetchResponse;
                    } catch (Throwable th) {
                        th = th;
                        fAQCategoryFetchResponse = fAQCategoryFetchResponse2;
                        fAQCategoryFetchResponse.setStatus(Status.ERROR);
                        throw th;
                    }
                }
                z = true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public ConversationsResponse a(String str, int i) throws DeletedException {
        try {
            d ae = new c(this.context).ae(com.freshchat.consumer.sdk.j.a.a(this.context, str, i));
            int statusCode = ae.getStatusCode();
            String a = c.a(ae);
            if (!a(statusCode, a) && statusCode != 200) {
                throw new b("sc: " + statusCode + " m: " + a);
            }
            ConversationsResponse conversationsResponse = (ConversationsResponse) new ab().fromJson(a, ConversationsResponse.class);
            conversationsResponse.setStatusCode(statusCode);
            return conversationsResponse;
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public UploadImageResponse a(MessageFragment messageFragment, int i) throws DeletedException {
        d dc;
        String a;
        try {
            e eVar = new e(this.context, com.freshchat.consumer.sdk.j.a.J(this.context));
            String content = messageFragment.getContent();
            InputStream aE = as.a(content) ? ad.aE(content) : null;
            if (aE != null) {
                eVar.a("pic", "picFile", aE, messageFragment.getContentType());
            }
            eVar.f("name", "pic_" + i);
            dc = eVar.dc();
            a = c.a(dc);
        } catch (DeletedException e) {
            throw e;
        } catch (Exception e2) {
            q.a(e2);
        }
        if (a(dc.getStatusCode(), a)) {
            return null;
        }
        return (UploadImageResponse) new ab().fromJson(a, UploadImageResponse.class);
    }

    public UserResponse a(UserRequest userRequest) throws DeletedException {
        try {
            String G = com.freshchat.consumer.sdk.j.a.G(this.context);
            User user = userRequest.getUser();
            c cVar = new c(this.context);
            ab abVar = new ab();
            d c = cVar.c(G, abVar.toJson(userRequest));
            int statusCode = c.getStatusCode();
            String a = c.a(c);
            if (!a(statusCode, a) && statusCode != 201) {
                if (statusCode == 304) {
                    return new UserResponse(statusCode, user);
                }
                if (statusCode == 409) {
                    return new UserResponse(statusCode, null);
                }
                throw new b("sc: " + statusCode + " m: " + a);
            }
            return new UserResponse(statusCode, (User) abVar.fromJson(a, User.class));
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x004a, code lost:
    
        if (r4 == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ai a(int i, String str, List<String> list) {
        boolean z;
        ai aiVar = new ai();
        try {
            try {
                d ae = new c(this.context).ae(com.freshchat.consumer.sdk.j.a.a(getContext(), i, str, list));
                int statusCode = ae.getStatusCode();
                String a = c.a(ae);
                if (!a(statusCode, a) && ae.getStatusCode() == 200) {
                    ai aiVar2 = (ai) ab.in().fromJson(a, ai.class);
                    try {
                        aiVar2.setStatus(Status.SUCCESS);
                        z = false;
                        aiVar = aiVar2;
                    } catch (Exception e) {
                        e = e;
                        aiVar = aiVar2;
                        q.a(e);
                        aiVar.setStatus(Status.ERROR);
                        return aiVar;
                    } catch (Throwable th) {
                        th = th;
                        aiVar = aiVar2;
                        aiVar.setStatus(Status.ERROR);
                        throw th;
                    }
                }
                z = true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void a(ConversationReadStatus conversationReadStatus) throws DeletedException {
        try {
            d c = new c(this.context).c(com.freshchat.consumer.sdk.j.a.B(this.context), new ab().toJson(conversationReadStatus));
            String a = c.a(c);
            if (a(c.getStatusCode(), a) || c.getStatusCode() == 200) {
                return;
            }
            throw new b("sc: " + c.getStatusCode() + " m: " + a);
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public void a(String str, String str2, String str3, String str4) throws DeletedException {
        try {
            d af = new c(this.context).af(com.freshchat.consumer.sdk.j.a.a(this.context, str, str2, str3, str4));
            int statusCode = af.getStatusCode();
            String a = c.a(af);
            if (a(statusCode, a) || statusCode == 200) {
                return;
            }
            throw new b("sc: " + statusCode + " m: " + a);
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public boolean a(CsatResponseRequest csatResponseRequest, String str, String str2) throws DeletedException {
        try {
            d c = new c(this.context).c(com.freshchat.consumer.sdk.j.a.b(this.context, str, str2), new ab().toJson(csatResponseRequest));
            int statusCode = c.getStatusCode();
            return !a(statusCode, c.a(c)) && statusCode == 201;
        } catch (DeletedException e) {
            throw e;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public boolean a(String str, CallbackButtonFragment callbackButtonFragment, String str2) throws DeletedException {
        try {
            d c = new c(this.context).c(com.freshchat.consumer.sdk.j.a.j(this.context, str, str2), ab.in().toJson(callbackButtonFragment));
            int statusCode = c.getStatusCode();
            return !a(statusCode, c.a(c)) && statusCode == 200;
        } catch (DeletedException e) {
            throw e;
        } catch (Exception e2) {
            q.a(e2);
            return false;
        }
    }

    public boolean a(String str, String str2, JSONObject jSONObject) throws DeletedException {
        try {
            d d = new c(this.context).d(com.freshchat.consumer.sdk.j.a.a(this.context, str, str2), jSONObject.toString());
            if (!a(d.getStatusCode(), c.a(d))) {
                if (d.getStatusCode() == 200) {
                    return true;
                }
            }
            return false;
        } catch (DeletedException e) {
            throw e;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public ValidateJwtIdTokenResponse aZ(String str) {
        try {
            String bv = com.freshchat.consumer.sdk.j.a.bv(this.context);
            c cVar = new c(this.context);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("jwtAuthToken", str);
            d c = cVar.c(bv, jSONObject.toString());
            int statusCode = c.getStatusCode();
            String a = c.a(c);
            if (!a(statusCode, a) && statusCode != 200) {
                throw new b("sc: " + statusCode + " m: " + a);
            }
            return (ValidateJwtIdTokenResponse) new ab().fromJson(a, ValidateJwtIdTokenResponse.class);
        } catch (b e) {
            throw e;
        } catch (DeletedException unused) {
            return null;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public boolean ad(String str) throws DeletedException {
        try {
            d af = new c(this.context).af(com.freshchat.consumer.sdk.j.a.g(this.context, str));
            int statusCode = af.getStatusCode();
            return !a(statusCode, c.a(af)) && statusCode == 200;
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public boolean ap(String str) {
        try {
            d af = new c(this.context).af(com.freshchat.consumer.sdk.j.a.h(this.context, str));
            if (!a(af.getStatusCode(), c.a(af))) {
                if (af.getStatusCode() == 202) {
                    return true;
                }
            }
            return false;
        } catch (DeletedException unused) {
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public UserResponse b(UserRequest userRequest) throws DeletedException {
        try {
            String H = com.freshchat.consumer.sdk.j.a.H(this.context);
            c cVar = new c(this.context);
            ab abVar = new ab();
            d d = cVar.d(H, abVar.toJson(userRequest));
            int statusCode = d.getStatusCode();
            String a = c.a(d);
            if (!a(statusCode, a)) {
                if (statusCode == 409) {
                    return new UserResponse(statusCode, null);
                }
                if (statusCode != 200) {
                    throw new b("sc: " + statusCode + " m: " + a);
                }
            }
            return new UserResponse(statusCode, (User) abVar.fromJson(a, User.class));
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x004a, code lost:
    
        if (r4 == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ai b(int i, String str, List<String> list) {
        boolean z;
        ai aiVar = new ai();
        try {
            try {
                d ae = new c(this.context).ae(com.freshchat.consumer.sdk.j.a.b(getContext(), i, str, list));
                int statusCode = ae.getStatusCode();
                String a = c.a(ae);
                if (!a(statusCode, a) && ae.getStatusCode() == 200) {
                    ai aiVar2 = (ai) ab.in().fromJson(a, ai.class);
                    try {
                        aiVar2.setStatus(Status.SUCCESS);
                        z = false;
                        aiVar = aiVar2;
                    } catch (Exception e) {
                        e = e;
                        aiVar = aiVar2;
                        q.a(e);
                        aiVar.setStatus(Status.ERROR);
                        return aiVar;
                    } catch (Throwable th) {
                        th = th;
                        aiVar = aiVar2;
                        aiVar.setStatus(Status.ERROR);
                        throw th;
                    }
                }
                z = true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public AgentAvailabilityResponse bp(String str) throws DeletedException {
        try {
            d ae = new c(this.context).ae(com.freshchat.consumer.sdk.j.a.H(this.context, str));
            int statusCode = ae.getStatusCode();
            String a = c.a(ae);
            if (!a(statusCode, a) && statusCode != 200) {
                throw new b("sc: " + statusCode + " m: " + a);
            }
            return (AgentAvailabilityResponse) new ab().fromJson(a, AgentAvailabilityResponse.class);
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public UserResponse c(UserRequest userRequest) throws DeletedException {
        User user;
        try {
            String bw = com.freshchat.consumer.sdk.j.a.bw(this.context);
            c cVar = new c(this.context);
            ab abVar = new ab();
            d c = cVar.c(bw, abVar.toJson(userRequest));
            int statusCode = c.getStatusCode();
            String a = c.a(c);
            if (!a(statusCode, a) && statusCode == 200) {
                user = (User) abVar.fromJson(a, User.class);
                return new UserResponse(statusCode, user);
            }
            user = null;
            return new UserResponse(statusCode, user);
        } catch (DeletedException e) {
            throw e;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public boolean cV() throws DeletedException {
        try {
            d ag = new c(this.context).ag(com.freshchat.consumer.sdk.j.a.D(this.context));
            int statusCode = ag.getStatusCode();
            return !a(statusCode, c.a(ag)) && statusCode == 200;
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public boolean cW() throws DeletedException {
        try {
            d ag = new c(this.context).ag(com.freshchat.consumer.sdk.j.a.E(this.context));
            int statusCode = ag.getStatusCode();
            return !a(statusCode, c.a(ag)) && statusCode == 200;
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public boolean cX() throws DeletedException {
        try {
            d af = new c(this.context).af(com.freshchat.consumer.sdk.j.a.F(this.context));
            int statusCode = af.getStatusCode();
            return !a(statusCode, c.a(af)) && statusCode == 200;
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public ChannelsResponseTimeResponse cZ() throws DeletedException {
        try {
            d ae = new c(this.context).ae(com.freshchat.consumer.sdk.j.a.K(this.context));
            int statusCode = ae.getStatusCode();
            String a = c.a(ae);
            if (!a(statusCode, a) && statusCode != 200) {
                throw new b("sc: " + statusCode + " m: " + a);
            }
            return (ChannelsResponseTimeResponse) new ab().fromJson(a, ChannelsResponseTimeResponse.class);
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public Message d(Message message) throws DeletedException {
        try {
            String I = com.freshchat.consumer.sdk.j.a.I(this.context);
            ab abVar = new ab(new ab.d());
            d c = new c(this.context).c(I, abVar.toJson(message));
            String a = c.a(c);
            int statusCode = c.getStatusCode();
            com.freshchat.consumer.sdk.b.a.a aVar = new com.freshchat.consumer.sdk.b.a.a(a);
            if (!a(statusCode, a) && statusCode != 201) {
                String str = "sc: " + statusCode + " m: " + a;
                com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", str);
                if (aVar.isValid() && aVar.cm() != null) {
                    JSONObject cm = aVar.cm();
                    if (cm.has("errorCode") && cm.getInt("errorCode") == -1) {
                        com.freshchat.consumer.sdk.b.e.i(this.context).c(false);
                        if (!com.freshchat.consumer.sdk.service.a.c.t(this.context)) {
                            com.freshchat.consumer.sdk.j.b.a(this.context, (User) null, true);
                        }
                        com.freshchat.consumer.sdk.j.b.M(this.context);
                    }
                }
                throw new b(str);
            }
            return (Message) abVar.fromJson(a, Message.class);
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003d, code lost:
    
        if (r4 == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public an d(String str, String str2, String str3, String str4) {
        boolean z;
        an anVar = new an();
        try {
            try {
                d af = new c(this.context).af(com.freshchat.consumer.sdk.j.a.b(this.context, str, str2, str3, str4));
                int statusCode = af.getStatusCode();
                String a = c.a(af);
                if (!a(statusCode, a) && af.getStatusCode() == 200) {
                    z = false;
                    anVar = (an) ab.in().fromJson(a, an.class);
                }
                z = true;
            } catch (Exception e) {
                q.a(e);
            }
            return anVar;
        } finally {
            anVar.setStatus(Status.ERROR);
        }
    }

    public RemoteConfig gg() throws DeletedException {
        try {
            d ae = new c(this.context).ae(com.freshchat.consumer.sdk.j.a.y(this.context));
            int statusCode = ae.getStatusCode();
            String a = c.a(ae);
            if (!a(statusCode, a) && statusCode == 200) {
                return (RemoteConfig) new ab().fromJson(a, RemoteConfig.class);
            }
            return null;
        } catch (DeletedException e) {
            throw e;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public UploadInboundEventsResponse h(String str, String str2) throws DeletedException {
        try {
            d c = new c(this.context).c(com.freshchat.consumer.sdk.j.a.G(this.context, str2), str);
            int statusCode = c.getStatusCode();
            String a = c.a(c);
            if (!a(statusCode, a) && statusCode != 202) {
                throw new b("sc: " + statusCode + " m: " + a);
            }
            return (UploadInboundEventsResponse) new ab().fromJson(a, UploadInboundEventsResponse.class);
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public FAQFetchResponse l(String str, String str2) {
        d ae;
        int statusCode;
        String a;
        FAQFetchResponse fAQFetchResponse = new FAQFetchResponse();
        try {
            try {
                ae = new c(this.context).ae(com.freshchat.consumer.sdk.j.a.g(getContext(), str, str2));
                statusCode = ae.getStatusCode();
                a = c.a(ae);
            } catch (Exception e) {
                q.a(e);
            }
            if (!a(statusCode, a) && ae.getStatusCode() == 200) {
                fAQFetchResponse.setFaq((FAQ) ab.in().fromJson(a, FAQ.class));
                fAQFetchResponse.setStatus(Status.SUCCESS);
                return fAQFetchResponse;
            }
            return fAQFetchResponse;
        } finally {
            fAQFetchResponse.setStatus(Status.ERROR);
        }
    }

    public UserResponse n(String str, String str2) throws DeletedException {
        User user;
        try {
            d ae = new c(getContext()).ae(com.freshchat.consumer.sdk.j.a.e(getContext(), Base64.encodeToString(str.getBytes(), 11), str2));
            int statusCode = ae.getStatusCode();
            String a = c.a(ae);
            if (!a(statusCode, a) && statusCode == 200) {
                user = (User) new ab().fromJson(a, User.class);
                return new UserResponse(statusCode, user);
            }
            user = null;
            return new UserResponse(statusCode, user);
        } catch (b e) {
            throw e;
        } catch (DeletedException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public boolean q(long j) throws DeletedException {
        try {
            Context context = this.context;
            e eVar = new e(context, com.freshchat.consumer.sdk.j.a.b(context, j), "PUT");
            eVar.a(LogWriteConstants.LOG_TYPE, com.freshchat.consumer.sdk.j.ai.aR(this.context));
            d dc = eVar.dc();
            int statusCode = dc.getStatusCode();
            if (statusCode != 410) {
                return statusCode == 200;
            }
            f.o(this.context, c.a(dc));
            return false;
        } catch (DeletedException e) {
            throw e;
        } catch (IOException unused) {
            com.freshchat.consumer.sdk.j.ai.e("FRESHCHAT", "Failed to upload log");
            return false;
        }
    }

    public BotFAQFetchResponse z(String str, String str2) {
        int statusCode;
        String a;
        BotFAQFetchResponse botFAQFetchResponse = new BotFAQFetchResponse();
        try {
            try {
                d ae = new c(this.context).ae(com.freshchat.consumer.sdk.j.a.i(getContext(), str, str2));
                statusCode = ae.getStatusCode();
                a = c.a(ae);
            } catch (Exception e) {
                q.a(e);
            }
            if (!a(statusCode, a) && statusCode == 200) {
                botFAQFetchResponse.setBotFAQ((BotFAQ) ab.in().fromJson(a, BotFAQ.class));
                botFAQFetchResponse.setStatus(Status.SUCCESS);
                return botFAQFetchResponse;
            }
            return botFAQFetchResponse;
        } finally {
            botFAQFetchResponse.setStatus(Status.ERROR);
        }
    }
}
