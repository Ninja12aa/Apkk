package com.freshchat.consumer.sdk.g;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.Channel;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.beans.Participant;
import com.freshchat.consumer.sdk.j.ab;
import com.freshchat.consumer.sdk.j.ap;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.cy;
import com.freshchat.consumer.sdk.j.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class i extends c<Message> {
    private boolean aO;
    private final com.freshchat.consumer.sdk.c.g av;
    private final long channelId;
    private final com.freshchat.consumer.sdk.c.e eT;
    private final com.freshchat.consumer.sdk.c.c eU;
    private final com.freshchat.consumer.sdk.c.h eW;
    private final long eX;
    private final com.freshchat.consumer.sdk.service.d.g jL;
    private final boolean jM;
    private final List<Message> jN;
    private final HashMap<String, Message> jO;
    private List<Participant> participants;

    public i(Context context, long j, List<Message> list, boolean z) {
        super(context);
        this.aO = false;
        this.jO = new HashMap<>();
        this.channelId = j;
        com.freshchat.consumer.sdk.c.g gVar = new com.freshchat.consumer.sdk.c.g(context);
        this.av = gVar;
        this.eW = new com.freshchat.consumer.sdk.c.h(context);
        this.eU = new com.freshchat.consumer.sdk.c.c(context);
        com.freshchat.consumer.sdk.c.e eVar = new com.freshchat.consumer.sdk.c.e(context);
        this.eT = eVar;
        this.eX = ap.bD(context).getConversationConfig().getActiveConvWindow();
        this.jN = list;
        this.jL = new com.freshchat.consumer.sdk.service.d.g(eVar, gVar);
        this.jM = z;
        fn();
    }

    private void a(Channel channel, List<Message> list, List<Message> list2) {
        int b;
        if (com.freshchat.consumer.sdk.j.k.isEmpty(list) || channel == null || (b = com.freshchat.consumer.sdk.j.k.b(list)) <= 0) {
            return;
        }
        if (as.o(list.get(0).getAlias(), channel.getId() + "_welcome_message")) {
            if (!(b == 1 && com.freshchat.consumer.sdk.j.k.a(list2)) && (b <= 1 || list.get(1).getMessageType() != Message.MessageType.FREDDY_BOT.getIntValue())) {
                return;
            }
            list.remove(0);
        }
    }

    private boolean d(Channel channel) {
        if (this.jM || channel == null || channel.getFlowBusinessHourType() == null) {
            return false;
        }
        return this.jL.a(getContext(), channel);
    }

    private List<Message> e(Channel channel) {
        if (channel == null) {
            return null;
        }
        String flowMessagesJson = channel.getFlowMessagesJson();
        if (as.isEmpty(flowMessagesJson)) {
            return null;
        }
        ArrayList arrayList = (ArrayList) ab.in().fromJson(flowMessagesJson, new l(this).getType());
        ArrayList arrayList2 = new ArrayList();
        if (com.freshchat.consumer.sdk.j.k.a(arrayList)) {
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Message message = (Message) it.next();
                Message r = r(message);
                if (r != null) {
                    arrayList2.add(r);
                } else {
                    message.setMessageType(Message.MessageType.FREDDY_BOT.getIntValue());
                    message.setMessageUserType(4);
                    message.setMessageUserAlias(String.valueOf(channel.getServiceAccountId()));
                    message.setCreatedMillis(n.fP() + i);
                    message.setAlias(cy.aS(message.getFlowStepId()));
                    message.setChannelId(this.channelId);
                    arrayList2.add(message);
                    i++;
                }
            }
        }
        return arrayList2;
    }

    private void fn() {
        this.jO.clear();
        for (Message message : this.jN) {
            this.jO.put(message.getAlias(), message);
        }
    }

    private Message r(Message message) {
        if (com.freshchat.consumer.sdk.j.k.c(this.jO) || message == null || as.isEmpty(message.getFlowStepId())) {
            return null;
        }
        return this.jO.get(cy.aS(message.getFlowStepId()));
    }

    @Override // com.freshchat.consumer.sdk.g.c
    protected List<Message> dd() {
        Channel e = this.eU.e(this.channelId);
        List<Message> k = this.av.k(this.channelId);
        this.participants = this.eW.cH();
        this.aO = this.av.a(this.channelId, this.eX);
        List<Message> e2 = d(e) ? e(e) : null;
        a(e, k, e2);
        if (com.freshchat.consumer.sdk.j.k.a(e2)) {
            k.addAll(e2);
        }
        return k;
    }

    public boolean di() {
        return this.aO;
    }

    public List<Participant> getParticipants() {
        return this.participants;
    }
}
