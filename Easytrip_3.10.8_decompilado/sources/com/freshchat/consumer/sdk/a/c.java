package com.freshchat.consumer.sdk.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.freshchat.consumer.sdk.FreshchatImageLoader;
import com.freshchat.consumer.sdk.FreshchatImageLoaderRequest;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.beans.Channel;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.j.af;
import com.freshchat.consumer.sdk.j.ah;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.at;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class c extends BaseAdapter {
    private final List<Channel> ao;
    private final Map<Long, Integer> ap;
    private final Context context;
    private final LayoutInflater cr;

    /* loaded from: classes3.dex */
    static class a {
        private final TextView cs;
        private final ImageView ct;
        private final TextView cu;
        private final TextView cv;
        private final TextView cw;
        private final TextView cx;

        public a(View view) {
            this.cs = (TextView) view.findViewById(R.id.freshchat_channel_name);
            this.ct = (ImageView) view.findViewById(R.id.freshchat_channel_icon);
            this.cu = (TextView) view.findViewById(R.id.freshchat_channel_icon_alt_text);
            this.cw = (TextView) view.findViewById(R.id.freshchat_channel_desc);
            this.cv = (TextView) view.findViewById(R.id.freshchat_channel_unread_count);
            this.cx = (TextView) view.findViewById(R.id.freshchat_channel_last_updated);
        }

        public TextView aR() {
            return this.cs;
        }

        public ImageView aS() {
            return this.ct;
        }

        public TextView aT() {
            return this.cu;
        }

        public TextView aU() {
            return this.cw;
        }

        public TextView aV() {
            return this.cv;
        }

        public TextView aW() {
            return this.cx;
        }
    }

    public c(Context context, List<Channel> list, Map<Long, Integer> map) {
        this.context = context;
        this.ao = list;
        this.ap = map;
        this.cr = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Channel getItem(int i) {
        List<Channel> list = this.ao;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return com.freshchat.consumer.sdk.j.k.b(this.ao);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        TextView aU;
        Map<Long, Integer> map;
        if (view == null) {
            view = this.cr.inflate(R.layout.freshchat_listitem_channel, viewGroup, false);
            aVar = new a(view);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        Channel item = getItem(i);
        aVar.aR().setText(item.getName());
        aVar.aT().setVisibility(8);
        aVar.aS().setVisibility(8);
        if (as.a(item.getIconUrl())) {
            aVar.aS().setVisibility(0);
            FreshchatImageLoaderRequest dM = new FreshchatImageLoaderRequest.a(item.getIconUrl()).dM();
            FreshchatImageLoader eK = af.eK();
            if (eK != null) {
                eK.load(dM, aVar.aS());
            }
        } else if (as.a(item.getName())) {
            aVar.aT().setVisibility(0);
            aVar.aT().setText(item.getName().substring(0, 1).toUpperCase(ah.bb(this.context)));
        } else {
            aVar.aT().setVisibility(4);
        }
        Message latestOrWelcomeMessage = item.getLatestOrWelcomeMessage();
        if (latestOrWelcomeMessage != null) {
            aVar.aU().setText(as.fromHtml(com.freshchat.consumer.sdk.service.d.c.f(this.context, latestOrWelcomeMessage)).toString());
            aVar.aW().setVisibility(0);
            if (!com.freshchat.consumer.sdk.service.d.c.i(latestOrWelcomeMessage) && latestOrWelcomeMessage.getCreatedMillis() != 0 && as.isEmpty(latestOrWelcomeMessage.getFlowStepId())) {
                aVar.aW().setText(com.freshchat.consumer.sdk.j.n.a(this.context, latestOrWelcomeMessage.getCreatedMillis(), false));
                map = this.ap;
                if (map == null && map.containsKey(Long.valueOf(item.getId()))) {
                    int intValue = this.ap.get(Long.valueOf(item.getId())).intValue();
                    aVar.aV().setVisibility(0);
                    aVar.aV().setText(at.n(this.context, intValue));
                } else {
                    aVar.aV().setVisibility(8);
                }
                return view;
            }
            aU = aVar.aW();
        } else {
            aVar.aW().setVisibility(8);
            aU = aVar.aU();
        }
        aU.setText("");
        map = this.ap;
        if (map == null) {
        }
        aVar.aV().setVisibility(8);
        return view;
    }
}
