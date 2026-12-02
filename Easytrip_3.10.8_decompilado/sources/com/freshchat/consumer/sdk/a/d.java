package com.freshchat.consumer.sdk.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.freshchat.consumer.sdk.FreshchatImageLoader;
import com.freshchat.consumer.sdk.FreshchatImageLoaderRequest;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.beans.Participant;
import com.freshchat.consumer.sdk.beans.fragment.CalendarEventFragment;
import com.freshchat.consumer.sdk.beans.fragment.CarouselCardDefaultFragment;
import com.freshchat.consumer.sdk.beans.fragment.FragmentType;
import com.freshchat.consumer.sdk.beans.fragment.MessageFragment;
import com.freshchat.consumer.sdk.beans.fragment.UnknownFragment;
import com.freshchat.consumer.sdk.j.af;
import com.freshchat.consumer.sdk.j.ak;
import com.freshchat.consumer.sdk.j.aq;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.cf;
import com.freshchat.consumer.sdk.j.cj;
import com.freshchat.consumer.sdk.j.cm;
import com.freshchat.consumer.sdk.j.cv;
import com.freshchat.consumer.sdk.ui.CalendarEventCardView;
import com.freshchat.consumer.sdk.ui.CarouselCardView;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class d extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String TAG = "com.freshchat.consumer.sdk.a.d";
    private final List<Message> aM;
    private final Map<String, Participant> aN;
    private CarouselCardView.a bn;
    private f bo;
    private final Drawable cA;
    private final Drawable cB;
    private final int cC;
    private final String cD;
    private final String cE;
    private final String cF;
    private final int cK;
    private final com.freshchat.consumer.sdk.b.e cL;
    private final int cM;
    private final int cN;
    private final boolean cO;
    private final cj.a cX;
    private final Context context;
    private final LayoutInflater cr;
    private final ak cy;
    private final Drawable cz;
    private Boolean fM;
    private final c lZ;
    private boolean ma;
    private final g oq;
    private int pV;
    private final float qy;
    private final float qz;
    private final HashMap<String, com.freshchat.consumer.sdk.i.c> cP = new HashMap<>();
    private final int mb = cf.a.CAROUSEL.asInt();
    private final int mc = cf.a.CAROUSEL_CARD.asInt();
    private final int or = cf.a.CALENDAR_EVENT.asInt();
    private Set<Long> pU = new HashSet();

    /* loaded from: classes3.dex */
    static class a extends RecyclerView.ViewHolder {
        private final ImageView nF;
        private final CalendarEventCardView ou;
        private final TextView ov;

        public a(View view) {
            super(view);
            this.ou = (CalendarEventCardView) view.findViewById(R.id.freshchat_calendar_event);
            this.ov = (TextView) view.findViewById(R.id.freshchat_message_time);
            this.nF = (ImageView) view.findViewById(R.id.freshchat_message_upload_status);
        }

        public void a(com.freshchat.consumer.sdk.k.l lVar) {
            this.ou.setCalendarTimeSlotMessageViewModel(lVar);
        }

        public ImageView hk() {
            return this.nF;
        }

        public TextView hv() {
            return this.ov;
        }
    }

    /* loaded from: classes3.dex */
    static class b extends RecyclerView.ViewHolder {
        private final CarouselCardView mW;
        private final TextView no;

        public b(View view) {
            super(view);
            this.mW = (CarouselCardView) view.findViewById(R.id.freshchat_carousel_card);
            this.no = (TextView) view.findViewById(R.id.freshchat_message_time);
        }

        public CarouselCardView aZ() {
            return this.mW;
        }

        public TextView ba() {
            return this.no;
        }
    }

    /* loaded from: classes3.dex */
    private static class c extends RecyclerView.ItemDecoration {
        private final int np;

        public c(int i) {
            this.np = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            if (rect != null) {
                rect.right = this.np;
            }
        }
    }

    /* renamed from: com.freshchat.consumer.sdk.a.d$d, reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    static class C0055d extends e {
        private final RecyclerView cG;

        public C0055d(View view) {
            super(view);
            this.cG = (RecyclerView) view.findViewById(R.id.freshchat_message_carousel_recycler_view);
        }

        public RecyclerView ay() {
            return this.cG;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class e extends RecyclerView.ViewHolder {
        private final RelativeLayout nA;
        private final LinearLayout nB;
        private final ImageView nC;
        private final TextView nD;
        private final TextView nE;
        private final ImageView nF;
        private final RelativeLayout nz;
        private final LinearLayout qB;
        private final View qC;
        private final View qD;

        e(View view) {
            super(view);
            this.nz = (RelativeLayout) view.findViewById(R.id.freshchat_message_root);
            this.nA = (RelativeLayout) view.findViewById(R.id.freshchat_message_content_wrapper);
            this.nB = (LinearLayout) view.findViewById(R.id.freshchat_message_fragment_wrapper);
            this.nC = (ImageView) view.findViewById(R.id.freshchat_message_avatar);
            this.nD = (TextView) view.findViewById(R.id.freshchat_message_user_name);
            this.nE = (TextView) view.findViewById(R.id.freshchat_message_time);
            this.nF = (ImageView) view.findViewById(R.id.freshchat_message_upload_status);
            this.qC = view.findViewById(R.id.freshchat_show_original_content_btn);
            View findViewById = view.findViewById(R.id.freshchat_original_message_container);
            this.qD = findViewById;
            this.qB = (LinearLayout) findViewById.findViewById(R.id.freshchat_message_fragment_wrapper);
        }

        public RelativeLayout bc() {
            return this.nz;
        }

        public RelativeLayout bd() {
            return this.nA;
        }

        public LinearLayout hg() {
            return this.nB;
        }

        public ImageView hh() {
            return this.nC;
        }

        public TextView hi() {
            return this.nD;
        }

        public TextView hj() {
            return this.nE;
        }

        public ImageView hk() {
            return this.nF;
        }

        public LinearLayout ip() {
            return this.qB;
        }

        public View iq() {
            return this.qC;
        }

        public View ir() {
            return this.qD;
        }
    }

    /* loaded from: classes3.dex */
    public interface f {
        void f(Message message);
    }

    /* loaded from: classes3.dex */
    public interface g {
        void a(Message message, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class h implements View.OnLongClickListener {
        private final Message gz;
        private final g oq;
        private final boolean qE;

        public h(Message message, g gVar, boolean z) {
            this.qE = z;
            this.gz = message;
            this.oq = gVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            g gVar = this.oq;
            if (gVar == null) {
                return false;
            }
            gVar.a(this.gz, this.qE);
            return true;
        }
    }

    public d(Context context, List<Message> list, Map<String, Participant> map, g gVar, cj.a aVar) {
        this.context = context;
        this.aM = list;
        this.cr = LayoutInflater.from(context);
        com.freshchat.consumer.sdk.b.e i = com.freshchat.consumer.sdk.b.e.i(context.getApplicationContext());
        this.cL = i;
        this.cy = new ak(context);
        this.aN = map;
        this.cO = i.isTeamMemberInfoVisible();
        this.cC = aq.a(context, R.attr.freshchatTeamMemberAvatarIcon, false);
        this.cB = com.freshchat.consumer.sdk.j.g.Q(context);
        this.lZ = new c(context.getResources().getDimensionPixelSize(R.dimen.freshchat_category_icon_padding));
        this.pV = context.getResources().getDimensionPixelSize(R.dimen.freshchat_translation_toggle_btn_dimension);
        this.cM = aq.j(context, R.attr.freshchatChatBubbleLeft);
        this.cN = aq.j(context, R.attr.freshchatChatBubbleRight);
        this.cK = (int) (com.freshchat.consumer.sdk.j.p.ar(context) * 0.2f);
        Resources resources = context.getResources();
        this.cA = resources.getDrawable(R.drawable.freshchat_ic_message_status_sent);
        this.cz = resources.getDrawable(R.drawable.freshchat_ic_message_status_pending);
        this.cD = e(context);
        this.cF = resources.getString(R.string.freshchat_chat_deeplink);
        this.cE = resources.getString(R.string.freshchat_chat_deeplink_faq);
        this.oq = gVar;
        this.cX = aVar;
        this.qy = aq.o(context, R.dimen.freshchat_message_view_line_spacing_extra);
        this.qz = aq.a(resources, R.dimen.freshchat_message_view_line_spacing_multiplier).getFloat();
    }

    private String a(Message message, boolean z, String str) {
        String str2 = null;
        if (message == null) {
            return null;
        }
        Participant n = n(message.getMessageUserAlias());
        if (n != null && as.a(n.getFirstName())) {
            str2 = n.getFirstName();
        }
        return (message.getMessageType() == Message.MessageType.FREDDY_BOT.getIntValue() || message.getMessageType() == Message.MessageType.BOT.getIntValue()) ? !as.a(str) ? str : as.a(message.getMessageUserName()) ? message.getMessageUserName() : as.a(str2) ? str2 : str : (z && as.a(str2)) ? str2 : str;
    }

    private void a(Context context, TextView textView, long j) {
        int i;
        if (context == null || textView == null) {
            return;
        }
        if (j > 100) {
            textView.setText(com.freshchat.consumer.sdk.j.n.i(context, j));
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, boolean z) {
        Context context;
        int i;
        if (z) {
            context = this.context;
            i = R.string.freshchat_content_description_hide_original_content;
        } else {
            context = this.context;
            i = R.string.freshchat_content_description_show_original_content;
        }
        view.setContentDescription(context.getString(i));
    }

    private void a(LinearLayout linearLayout, Message message, boolean z, boolean z2, boolean z3) {
        linearLayout.removeAllViews();
        if (com.freshchat.consumer.sdk.j.k.isEmpty(message.getMessageFragments())) {
            return;
        }
        for (MessageFragment messageFragment : message.getMessageFragments()) {
            View a2 = this.cy.a(linearLayout, messageFragment, z, z3, z2, message.getAlias());
            if (a2 != null) {
                a(z2, messageFragment, a2);
                linearLayout.addView(a2);
            }
        }
    }

    private void a(e eVar) {
        if (this.fM == null) {
            this.fM = Boolean.valueOf(eVar.hh().getVisibility() == 0);
        }
    }

    private void a(e eVar, Message message) {
        boolean z;
        boolean isUserMessage = message.isUserMessage();
        if (isUserMessage) {
            eVar.bc().setHorizontalGravity(GravityCompat.END);
            Drawable drawable = aq.getDrawable(this.context, this.cN);
            if (drawable != null) {
                eVar.bd().setBackground(drawable);
            }
            eVar.hh().setVisibility(8);
            eVar.hi().setVisibility(8);
            eVar.hk().setVisibility(0);
            eVar.hk().setImageDrawable(g(message.getUploadState()));
            com.freshchat.consumer.sdk.b.i.c(eVar.iq());
            com.freshchat.consumer.sdk.b.i.a(this.context, eVar.bc(), this.cK, 0);
            com.freshchat.consumer.sdk.b.i.a(this.context, eVar.hj(), R.attr.freshchatUserMessageTimeTextStyle);
            z = false;
        } else {
            boolean h2 = cv.h(this.context, message);
            eVar.bc().setHorizontalGravity(GravityCompat.START);
            Drawable drawable2 = aq.getDrawable(this.context, this.cM);
            if (drawable2 != null) {
                eVar.bd().setBackground(drawable2);
            }
            c(eVar, message);
            String a2 = a(message, this.cO, this.cD);
            if (as.a(a2)) {
                eVar.hi().setVisibility(0);
                eVar.hi().setText(a2);
            } else {
                eVar.hi().setVisibility(8);
            }
            eVar.hk().setVisibility(8);
            com.freshchat.consumer.sdk.b.i.a(this.context, eVar.bc(), 0, this.cK);
            com.freshchat.consumer.sdk.b.i.a(this.context, eVar.hj(), R.attr.freshchatTeamMemberMessageTimeTextStyle);
            a(eVar, message, h2);
            a(eVar.iq(), eVar.ir().getVisibility() == 0);
            z = h2;
        }
        com.freshchat.consumer.sdk.b.i.c(eVar.ir());
        eVar.hj().setVisibility(0);
        a(eVar.hg(), message, z, isUserMessage, true);
        if (this.pU.contains(Long.valueOf(message.getId()))) {
            b(eVar, message, z);
        }
        a(eVar.iq(), eVar.ir().getVisibility() == 0);
        a(message, eVar.hg());
        a(this.context, eVar.hj(), message.getCreatedMillis());
        b(eVar, message);
    }

    private void a(e eVar, Message message, boolean z) {
        View iq = eVar.iq();
        if (!z) {
            com.freshchat.consumer.sdk.b.i.c(iq);
            return;
        }
        com.freshchat.consumer.sdk.b.i.b(iq);
        if (this.pV == 0) {
            iq.post(new com.freshchat.consumer.sdk.a.h(this, iq, eVar));
        } else {
            com.freshchat.consumer.sdk.b.i.a(this.context, eVar.bc(), 0, this.cK - this.pV);
        }
        iq.setOnClickListener(new p(this, eVar, message, z, iq));
    }

    private void a(Message message, LinearLayout linearLayout) {
        Message.MessageType messageTypeFromIntValue = Message.MessageType.getMessageTypeFromIntValue(message.getMessageType());
        if (!message.isResponded() && cm.u(message)) {
            linearLayout.addView(cj.a(this.context, linearLayout, message, this.cX));
        } else if (messageTypeFromIntValue == Message.MessageType.MESSAGE_TYPE_CALENDER_INVITE_CANCELLED_BY_USER) {
            TextView textView = (TextView) linearLayout.findViewById(R.id.freshchat_text);
            textView.setCompoundDrawablesWithIntrinsicBounds(this.context.getResources().getDrawable(aq.j(this.context, R.attr.freshchatCalendarCancelInviteIcon)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(aq.o(this.context, R.dimen.freshchat_calendar_cancel_invite_icon_padding));
        }
    }

    private void a(boolean z, MessageFragment messageFragment, View view) {
        TextView textView;
        int i;
        if (messageFragment.getFragmentType() == FragmentType.TEXT.asInt() || messageFragment.getFragmentType() == FragmentType.QUICK_REPLY_BUTTON.asInt()) {
            textView = (TextView) view.findViewById(R.id.freshchat_text);
            i = z ? R.attr.freshchatUserMessageTextStyle : R.attr.freshchatTeamMemberMessageTextStyle;
        } else if (messageFragment instanceof UnknownFragment) {
            textView = (TextView) view.findViewById(R.id.freshchat_unknown_fragment_text);
            i = z ? R.attr.freshchatUnsupportedUserMessageTextStyle : R.attr.freshchatUnsupportedTeamMemberMessageTextStyle;
        } else {
            textView = null;
            i = 0;
        }
        if (textView != null) {
            com.freshchat.consumer.sdk.b.i.a(this.context, textView, i);
        }
    }

    private void b(e eVar, Message message) {
        h hVar = new h(message, this.oq, true);
        eVar.bc().setOnLongClickListener(hVar);
        eVar.hg().setOnLongClickListener(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(e eVar, Message message, boolean z) {
        a(eVar.ip(), message, z, false, false);
        com.freshchat.consumer.sdk.b.i.b(eVar.ir());
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (r4.cO != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void c(e eVar, Message message) {
        try {
            ImageView hh = eVar.hh();
            Boolean bool = this.fM;
            if (bool == null || !bool.booleanValue()) {
                hh.setVisibility(8);
                return;
            }
            hh.setVisibility(0);
            String str = null;
            if (message != null) {
                Participant n = n(message.getMessageUserAlias());
                String profilePicUrl = n != null ? n.getProfilePicUrl() : null;
                if (message.getMessageType() == Message.MessageType.FREDDY_BOT.getIntValue()) {
                    if (as.a(message.getMessageUserProfilePic())) {
                        str = message.getMessageUserProfilePic();
                    }
                    str = profilePicUrl;
                }
            }
            if (as.a(str)) {
                FreshchatImageLoaderRequest dM = new FreshchatImageLoaderRequest.a(str).a(hh.getWidth(), hh.getHeight()).a(FreshchatImageLoaderRequest.TransformType.CIRCULAR).dM();
                FreshchatImageLoader eK = af.eK();
                if (eK != null) {
                    eK.load(dM, hh);
                    return;
                }
                return;
            }
            int i = this.cC;
            if (i > 0) {
                hh.setImageResource(i);
                return;
            }
            Drawable drawable = this.cB;
            if (drawable != null) {
                hh.setImageDrawable(drawable);
            }
        } catch (Exception e2) {
            com.freshchat.consumer.sdk.j.q.a(e2);
        }
    }

    private String e(Context context) {
        return context.getString(R.string.freshchat_default_agent_name);
    }

    private Message f(int i) {
        List<Message> list = this.aM;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.aM.get(i);
    }

    private Drawable g(int i) {
        return i == 1 ? this.cA : this.cz;
    }

    private Participant n(String str) {
        if (as.a(str) && com.freshchat.consumer.sdk.j.k.d(this.aN)) {
            return this.aN.get(str);
        }
        return null;
    }

    public void a(f fVar) {
        this.bo = fVar;
    }

    public void a(CarouselCardView.a aVar) {
        this.bn = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.freshchat.consumer.sdk.j.k.b(this.aM);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return cf.a(f(i), i == getItemCount() - 1, this.ma).asInt();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Context context;
        TextView hv;
        long createdMillis;
        e eVar;
        try {
            Message message = this.aM.get(i);
            if (viewHolder instanceof C0055d) {
                C0055d c0055d = (C0055d) viewHolder;
                List<MessageFragment> k = cf.k(message);
                if (com.freshchat.consumer.sdk.j.k.a(k)) {
                    c0055d.ay().setAdapter(new com.freshchat.consumer.sdk.a.g(this.context, k, this.bn));
                }
                f fVar = this.bo;
                if (fVar != null) {
                    fVar.f(message);
                }
                eVar = (e) viewHolder;
            } else {
                if (!(viewHolder instanceof e)) {
                    if (viewHolder instanceof b) {
                        b bVar = (b) viewHolder;
                        CarouselCardDefaultFragment m = cf.m(message);
                        if (m != null) {
                            m.setSelected(true);
                            bVar.aZ().setData(m);
                            bVar.aZ().setUploadedStateDrawable(g(message.getUploadState()));
                        }
                        context = this.context;
                        hv = bVar.ba();
                        createdMillis = message.getCreatedMillis();
                    } else {
                        if (!(viewHolder instanceof a)) {
                            return;
                        }
                        a aVar = (a) viewHolder;
                        CalendarEventFragment s = cm.s(message);
                        if (s != null) {
                            com.freshchat.consumer.sdk.k.l lVar = new com.freshchat.consumer.sdk.k.l(this.context);
                            lVar.b(s);
                            lVar.y(message.isUploaded());
                            lVar.br(cm.a(this.aN, message));
                            aVar.a(lVar);
                        }
                        aVar.hk().setImageDrawable(g(message.getUploadState()));
                        context = this.context;
                        hv = aVar.hv();
                        createdMillis = message.getCreatedMillis();
                    }
                    a(context, hv, createdMillis);
                    return;
                }
                eVar = (e) viewHolder;
            }
            a(eVar, message);
        } catch (Exception e2) {
            com.freshchat.consumer.sdk.j.q.a(e2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == this.mb) {
            C0055d c0055d = new C0055d(LayoutInflater.from(this.context).inflate(R.layout.freshchat_listitem_carousel, viewGroup, false));
            c0055d.ay().setLayoutManager(new LinearLayoutManager(this.context, 0, false));
            c0055d.ay().addItemDecoration(this.lZ);
            a(c0055d);
            return c0055d;
        }
        if (i == this.mc) {
            return new b(this.cr.inflate(R.layout.freshchat_listitem_carousel_card, viewGroup, false));
        }
        if (i == this.or) {
            return new a(this.cr.inflate(R.layout.freshchat_list_item_calendar_event, viewGroup, false));
        }
        e eVar = new e(LayoutInflater.from(this.context).inflate(R.layout.freshchat_listitem_message, viewGroup, false));
        a(eVar);
        return eVar;
    }

    public void x(boolean z) {
        this.ma = z;
    }
}
